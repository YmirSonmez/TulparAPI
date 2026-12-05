# PvpSeason API

TulparPvpSeason's points season: the current season, players' season stats and their prestige, the leaderboard, past
champions, and the automatic season events (king of the hill, supply drops, juggernaut, kill rush, item rain,
mutators). Available while TulparPvpSeason's season module is enabled.

## Dependency

```groovy
compileOnly 'com.github.YmirSonmez.TulparAPI:tulpar-pvpseason-api:1.0.0'
```

```yaml
depend: [TulparBootstrap]
softdepend: [TulparPvpSeason]
```

## Getting the API

```java
PvpSeasonApi.find().ifPresent(pvp -> ...);   // optional
PvpSeasonApi pvp = PvpSeasonApi.get();      // required: throws ApiUnavailableException
```

Package `com.tulparmc.api.pvpseason`, events in `com.tulparmc.api.pvpseason.event`.

## Methods

Most methods read TulparPvpSeason's memory. Two are exceptions, marked below.

| Method | Returns | Notes |
|---|---|---|
| `season()` | `Season` | The current season; number 0 and inactive before the first season. Any thread |
| `stats(UUID playerId)` | `Optional<PlayerStats>` | This season's totals of an online player. **Server thread only.** Empty while the player's stats are still loading |
| `storedStats(UUID playerId)` | `CompletableFuture<Optional<PlayerStats>>` | This season's stored totals of any player, from the database. Completes on a database thread |
| `leaderboard(LeaderboardSort sort)` | `List<LeaderboardEntry>` | The top of the list by points, kills or best streak, as of the last refresh. Any thread |
| `pointsRank(UUID playerId)` | `OptionalInt` | The player's points place, 1 being first, as of the last refresh. Any thread |
| `prestige(UUID playerId)` | `OptionalInt` | The player's pit prestige, kept across seasons. Empty while their pit profile is not loaded. Any thread |
| `champions()` | `List<Champion>` | The podiums of past seasons, newest season first, then by place. Any thread |
| `runningEvent()` | `Optional<PvpEventType>` | The automatic event running now. **Server thread only** |

`stats` and `runningEvent` are the only methods that must run on the server thread. `storedStats` completes on a
database thread: switch back to the server thread before you use Bukkit objects in its result.

## Values

### `Season`

| Component | Type | Meaning |
|---|---|---|
| `number` | `int` | Counted from 1; 0 before the first season |
| `name` | `String` | Display name; `""` before the first season |
| `active` | `boolean` | Points count right now |
| `startedAt` | `Instant` | When it started; `Instant.EPOCH` before the first season |
| `endsAt` | `Instant` | When it ends; `Instant.EPOCH` when it has no end date |

### `PlayerStats`

| Component | Type | Meaning |
|---|---|---|
| `playerId` | `UUID` | The player |
| `name` | `String` | The name they played under |
| `points` | `long` | Points this season |
| `kills` | `long` | Kills this season |
| `deaths` | `long` | Deaths this season |
| `bestStreak` | `int` | Longest kill streak this season |

### `LeaderboardEntry`

| Component | Type | Meaning |
|---|---|---|
| `place` | `int` | 1 being the first |
| `stats` | `PlayerStats` | The player's totals |

### `LeaderboardSort`

`POINTS`, `KILLS`, `BEST_STREAK`.

### `Champion`

| Component | Type | Meaning |
|---|---|---|
| `season` | `int` | The season's number |
| `seasonName` | `String` | The season's name |
| `place` | `int` | 1, 2 or 3 |
| `playerId` | `UUID` | The player |
| `name` | `String` | The name they played under |
| `points` | `long` | Their points in that season |
| `kills` | `long` | Their kills in that season |
| `endedAt` | `Instant` | When the season ended |

### `PvpEventType`

`KOTH`, `SUPPLY`, `JUGGERNAUT`, `KILLRUSH`, `ITEMRAIN`, `MUTATOR`.

## Events

| Event | When | Thread | Cancellable |
|---|---|---|---|
| `SeasonStartEvent` | A season started; `season()` (already active) | server thread | no |
| `SeasonEndEvent` | A season ended, after its podium is saved; `season()` (inactive), `podium()` | server thread | no |
| `PvpEventStartEvent` | An automatic event began; `type()` | server thread | no |
| `PvpEventEndEvent` | An automatic event ended; `type()`, `announced()` (false when staff stopped it or the plugin shut down) | server thread | no |

## Examples

**Points and rank in a placeholder or scoreboard**

```java
String line = PvpSeasonApi.find()
        .flatMap(pvp -> pvp.stats(player.getUniqueId()).map(stats ->
                stats.points() + " pts, #" + pvp.pointsRank(player.getUniqueId()).orElse(-1)))
        .orElse("-");
```

**Reward the podium when a season ends**

```java
@EventHandler
public void onSeasonEnd(SeasonEndEvent event) {
    for (Champion champion : event.podium()) {
        if (champion.place() == 1) {
            rewards.give(champion.playerId(), "pvp-season-winner");   // on the server thread
        }
    }
}
```

**Show a player's stored totals without blocking the server**

```java
PvpSeasonApi.find().ifPresent(pvp -> pvp.storedStats(targetId).thenAccept(found -> {
    Bukkit.getScheduler().runTask(plugin, () -> sender.sendMessage(
            found.map(stats -> "Points this season: " + stats.points()).orElse("No points yet")));
}));
```
