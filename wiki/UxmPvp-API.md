# uxmPVPCore API

uxmPVPCore's PvP side: a place to plug in **your own team plugin** (team providers), each player's PvP statistics, the
combat tag state, and events when combat starts, ends and a kill is counted.

uxmPVPCore is not part of the Tulpar bundle (TulparBootstrap): its jar carries these API classes itself, so the server
only needs uxmPVPCore. Never shade the API into your own jar.

## Dependency

```groovy
compileOnly 'com.github.YmirSonmez.TulparAPI:tulpar-uxmpvp-api:1.2.0'
```

```yaml
depend: [uxmPVPCore]        # or softdepend, when your plugin also works without it
```

## Getting the API

```java
UxmPvpApi.find().ifPresent(pvp -> ...);   // optional
UxmPvpApi pvp = UxmPvpApi.get();          // required: throws ApiUnavailableException
```

Package `com.tulparmc.api.uxmpvp`, events in `com.tulparmc.api.uxmpvp.event`. Look the API up when you use it; do not
keep it in a field.

## Methods

Reads come from uxmPVPCore's memory: cheap, callable from any thread. A player's statistics are loaded while they are
online and dropped some time after they leave, so an offline player may get an empty answer.

| Method | Returns | Notes |
|---|---|---|
| `registerTeamProvider(Plugin owner, TeamProvider provider, int priority)` | `void` | Plug in a team plugin; removed when `owner` disables. Throws `IllegalStateException` if the id is taken |
| `unregisterTeamProvider(TeamProvider provider)` | `void` | Removes it early; no-op when not registered |
| `teamProviders()` | `List<TeamProvider>` | Available providers, best first |
| `activeTeamProvider()` | `Optional<TeamProvider>` | The one answering now (see below) |
| `relation(UUID first, UUID second)` / `relation(Player, Player)` | `TeamRelation` | `NO_TEAM` when no provider is active |
| `stats(UUID playerId)` | `Optional<PvpStats>` | Empty when not in memory |
| `inCombat(UUID playerId)` | `boolean` | Whether the player has a running combat tag |
| `combat(UUID playerId)` | `Optional<CombatState>` | The running tag |

## Team providers

A `TeamProvider` tells uxmPVPCore who is on whose team. uxmPVPCore uses it so teammates (and optionally allies) are
not counted as kills, do not drop heads, and do not glow as enemies while in combat. uxmPVPCore already ships providers
for **TulparClan** (id `tulparclan`, priority `0`) and **BetterTeams** (id `betterteams`, priority `-1`); yours sits
next to them.

| Method | Returns | Notes |
|---|---|---|
| `id()` | `String` | Lower case, unique and stable: server owners write it in the `provider` setting |
| `name()` | `String` | For logs; the id by default |
| `available()` | `boolean` | Whether the provider can answer now; `true` by default |
| `relation(UUID first, UUID second)` | `TeamRelation` | Both can be offline; `NO_TEAM` when either has no team |
| `teamOf(UUID playerId)` | `Optional<TeamInfo>` | The player's team |
| `hasTeam(UUID playerId)` | `boolean` | `teamOf(...).isPresent()` by default |

uxmPVPCore calls a provider on every hit, so answer from memory and never block on a database or the network.

### Which provider answers

Only one provider answers at a time; they are never combined. The `provider` setting in uxmPVPCore's
`configs/TeamIntegration.yml` decides:

| Setting | Result |
|---|---|
| `auto` (default) | The **available provider with the highest priority**; on equal priority, the one registered first. A priority above `0` beats the built-in TulparClan and BetterTeams providers |
| a provider id (`mycoolteams`, `tulparclan`, `betterteams`) | Exactly that provider, whatever its priority; no team integration while it is missing or unavailable |
| `none` | Team integration is off |

Providers can be registered before or after uxmPVPCore finishes starting, and they survive `/pvpcore reload`. The
other settings in that file (`blockSameTeamStatistics`, `blockAllyStatistics`, `blockSameTeamHeadDrop`, ...) apply to
whichever provider answers.

## Values

### `TeamRelation`

`SAME_TEAM`, `ALLY`, `ENEMY` (both in teams that are different and not allied), `NO_TEAM` (at least one has no team).

### `TeamInfo`

| Component | Type | Meaning |
|---|---|---|
| `id` | `String` | The team's stable id in its plugin |
| `name` | `String` | Display name, plain text |
| `members` | `Set<UUID>` | Every member, online or not; empty when the provider cannot list them |

### `PvpStats`

| Component | Type | Meaning |
|---|---|---|
| `kills`, `deaths` | `int` | PvP kills and deaths |
| `kdr` | `double` | Kills divided by deaths |
| `wins`, `losses` | `int` | Fights won and lost |
| `rating`, `peakRating` | `double` | Current and highest rating |
| `killStreak`, `bestKillStreak` | `int` | Kills in a row now, and the longest run |
| `dailyKills`, `dailyDeaths` | `int` | Today's kills and deaths |
| `damageGiven`, `damageReceived` | `double` | Total damage in tagged fights |
| `combatLogouts` | `int` | Times they left the server in combat |

### `CombatState`

| Component | Type | Meaning |
|---|---|---|
| `playerId` | `UUID` | The tagged player |
| `lastAttacker()` | `Optional<UUID>` | Who hit them last |
| `remainingMillis` | `long` | Time until the tag ends if nobody hits again |
| `durationSeconds` | `int` | The tag's length |
| `damageGiven`, `damageTaken` | `double` | Damage during this tag |

### `CombatEndReason`

`EXPIRED`, `DEATH`, `LOGOUT`, `MANUAL_REMOVE`, `ADMIN`.

## Events

| Event | When | Thread | Cancellable |
|---|---|---|---|
| `PvpCombatStartEvent` | A player got a combat tag; `playerId()`, `opponent()`, `durationSeconds()` | server | no |
| `PvpCombatEndEvent` | A combat tag ended; `playerId()`, `reason()` | server | no |
| `PvpKillEvent` | A kill was counted in the statistics; `killerId()`, `victimId()`, `reason()` | server | no |

`PvpKillEvent` is not fired for kills that did not count (teammates or allies when the settings block them, a
self-kill, statistics cancelled by another plugin). The statistics already include the kill when it fires.

## Examples

**A complete team plugin integration**

```java
public final class MyTeamsPlugin extends JavaPlugin {

    private final MyTeamsApi teams = MyTeamsApi.instance();   // your own plugin's data

    @Override
    public void onEnable() {
        UxmPvpApi.find().ifPresent(pvp ->
                // priority 10: beats the built-in TulparClan (0) and BetterTeams (-1) providers in "auto" mode
                pvp.registerTeamProvider(this, new MyTeamProvider(teams), 10));
    }
    // no onDisable work: uxmPVPCore removes the provider when this plugin disables
}

final class MyTeamProvider implements TeamProvider {

    private final MyTeamsApi teams;

    MyTeamProvider(MyTeamsApi teams) {
        this.teams = teams;
    }

    @Override
    public String id() {
        return "myteams";
    }

    @Override
    public TeamRelation relation(UUID first, UUID second) {
        MyTeam a = teams.teamOf(first);
        MyTeam b = teams.teamOf(second);
        if (a == null || b == null) {
            return TeamRelation.NO_TEAM;
        }
        if (a.id().equals(b.id())) {
            return TeamRelation.SAME_TEAM;
        }
        return a.isAlliedWith(b) ? TeamRelation.ALLY : TeamRelation.ENEMY;
    }

    @Override
    public Optional<TeamInfo> teamOf(UUID playerId) {
        MyTeam team = teams.teamOf(playerId);
        return team == null ? Optional.empty() : Optional.of(new TeamInfo(team.id(), team.name(), team.memberIds()));
    }
}
```

With `provider: auto` (the default) nothing else is needed. To force it, set `provider: myteams`.

**Read statistics**

```java
String kdr = UxmPvpApi.find()
        .flatMap(pvp -> pvp.stats(player.getUniqueId()))
        .map(stats -> String.format("%.2f", stats.kdr()))
        .orElse("-");
```

**Is the player in combat?**

```java
UxmPvpApi.find().flatMap(pvp -> pvp.combat(player.getUniqueId())).ifPresent(combat ->
        player.sendMessage("In combat for " + combat.remainingMillis() / 1000 + " more seconds"));
```

**Reward kills**

```java
@EventHandler
public void onKill(PvpKillEvent event) {
    rewards.give(event.killerId());   // the event is on the server thread: Bukkit calls are fine here
}
```
