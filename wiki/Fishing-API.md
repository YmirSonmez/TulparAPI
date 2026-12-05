# Fishing API

TulparFishing's fish and their rarities, the rod levels players hold, the running fishing tournament with its
standings, and the fish caught event. Available while TulparFishing is enabled.

## Dependency

```groovy
compileOnly 'com.github.YmirSonmez.TulparAPI:tulpar-fishing-api:1.0.0'
```

```yaml
depend: [TulparBootstrap]
softdepend: [TulparFishing]
```

## Getting the API

```java
FishingApi.find().ifPresent(fishing -> ...);   // optional
FishingApi fishing = FishingApi.get();         // required: throws ApiUnavailableException
```

Package `com.tulparmc.api.fishing`, events in `com.tulparmc.api.fishing.event`.

## Methods

Fish, rarity and tournament reads come from memory: cheap, callable from any thread. `rodLevel` reads the player's
inventory, so call it from the thread that owns the player.

| Method | Returns | Notes |
|---|---|---|
| `fish()` | `List<FishType>` | Every fish, in the order of `fish.yml` |
| `fish(String id)` | `Optional<FishType>` | By the fish's id in `fish.yml` (such as `levrek`) |
| `rarities()` | `List<FishRarity>` | Most common first |
| `rarity(String id)` | `Optional<FishRarity>` | By id (such as `legendary`) |
| `rodLevel(UUID playerId)` | `OptionalInt` | The rod in the main hand, else the off hand; `0` for no rod or a plain one; empty when the player is offline |
| `maxRodLevel()` | `int` | The highest rod level |
| `tournament()` | `Optional<Tournament>` | The running tournament; empty when none runs |
| `tournamentStandings()` | `List<TournamentStanding>` | Best first, refreshed about once a second; empty when none runs |
| `tournamentStanding(UUID playerId)` | `Optional<TournamentStanding>` | The player's place in the running tournament |
| `nextTournament()` | `Optional<Instant>` | The next scheduled start; empty when no slot is scheduled |

## Values

### `FishType`

| Component | Type | Meaning |
|---|---|---|
| `id` | `String` | The fish's id in `fish.yml` |
| `name` | `String` | The name players read, without colour tags |
| `rarityId` | `String` | Its rarity's id; may name a rarity the server does not define |
| `material` | `Material` | The item it is caught as |
| `area` | `FishingArea` | The liquid it is caught in |
| `minLength` | `double` | The shortest length, in centimetres |
| `maxLength` | `double` | The longest length, in centimetres |

### `FishRarity`

| Component | Type | Meaning |
|---|---|---|
| `id` | `String` | The rarity's id in `rarities.yml` |
| `name` | `String` | The name players read, in the server's language |
| `weight` | `double` | Its share in the draw, relative to the other rarities |
| `luckBonus` | `double` | How much each luck level of the rod raises its weight |
| `announce` | `boolean` | Whether a catch of it is announced to everyone |

### `FishingArea`

`WATER`, `LAVA`.

### `Tournament`

| Component | Type | Meaning |
|---|---|---|
| `number` | `int` | The tournament's number, counted from the first one |
| `slotId` | `String` | The schedule slot that started it |
| `name` | `String` | Its name |
| `kind` | `TournamentKind` | What it counts |
| `targetFishId` | `String` | For `RANDOM_CATCH`, the fish that counts; `""` otherwise |
| `startedAt` | `Instant` | When it started |
| `endsAt` | `Instant` | When it ends |

### `TournamentKind`

`MOST_CATCH`, `LONGEST_LENGTH`, `SHORTEST_LENGTH` (the only kind where the smaller score wins), `TOTAL_LENGTH`,
`RANDOM_CATCH`, `LONGEST_CAST`, `MOST_BIOMES`.

### `TournamentStanding`

| Component | Type | Meaning |
|---|---|---|
| `rank` | `int` | The place, from 1 |
| `playerId` | `UUID` | The player |
| `playerName` | `String` | The player's name when they last scored |
| `score` | `double` | The score, in the unit of the tournament's kind (a count, centimetres or blocks) |
| `catches` | `int` | How many fish they caught in this tournament |

## Events

| Event | When | Thread | Cancellable |
|---|---|---|---|
| `FishCaughtEvent` | A player caught fish and it is given to them; `playerId()`, `fish()`, `length()` (cm), `amount()` (2 with the rod's double chance) | the player's thread (main or region thread) | no |

## Examples

**Announce a rare catch on Discord**

```java
@EventHandler
public void onCaught(FishCaughtEvent event) {
    if (event.fish().rarityId().equals("legendary")) {
        discord.send(event.fish().name() + " was caught, " + event.length() + " cm long");   // may run off the server thread: Bukkit calls go through the scheduler
    }
}
```

**Show the tournament on a scoreboard line**

```java
String line = FishingApi.find()
        .flatMap(FishingApi::tournament)
        .map(tournament -> tournament.name() + " ends " + tournament.endsAt())
        .orElse("No tournament");
```

**Tell players who hold a fully upgraded rod**

```java
FishingApi.find().ifPresent(fishing -> {
    int level = fishing.rodLevel(player.getUniqueId()).orElse(0);
    if (level >= fishing.maxRodLevel()) {
        player.sendMessage("Your rod is at its highest level.");
    }
});
```
