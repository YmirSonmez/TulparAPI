# Delivery API

TulparDelivery's delivery seasons: the running season and its categories, the points and tiers of online players,
the rankings of each category and the items delivered event. Available while TulparDelivery is enabled.

## Dependency

```groovy
compileOnly 'com.github.YmirSonmez.TulparAPI:tulpar-delivery-api:1.0.0'
```

```yaml
depend: [TulparBootstrap]
softdepend: [TulparDelivery]
```

## Getting the API

```java
DeliveryApi.find().ifPresent(delivery -> ...);   // optional
DeliveryApi delivery = DeliveryApi.get();        // required: throws ApiUnavailableException
```

Package `com.tulparmc.api.delivery`, events in `com.tulparmc.api.delivery.event`. The id of the overall ranking is
`DeliveryApi.OVERALL` (`"overall"`).

## Methods

Every method reads TulparDelivery's memory: cheap, callable from any thread. Points and tiers are known for online
players only.

| Method | Returns | Notes |
|---|---|---|
| `phase()` | `DeliveryPhase` | `IDLE`, `RUNNING` or `BREAK` |
| `currentSeason()` | `Optional<DeliverySeason>` | The running season; empty during a break and before the first one |
| `nextSeasonStart()` | `Optional<Instant>` | When the next season starts, during a break |
| `categories()` | `List<DeliveryCategory>` | The running season's categories; empty when none runs |
| `points(UUID playerId, String categoryId)` | `OptionalDouble` | Empty when the player is offline, the category is unknown or no season runs; `OVERALL` adds the categories up |
| `tier(UUID playerId, String categoryId)` | `OptionalInt` | The highest tier reached (`0` for none); empty as for `points`, and for `OVERALL` (no tiers) |
| `leaderboard(String categoryId)` | `List<DeliveryStanding>` | The top of the ranking, best first, refreshed about every few seconds |
| `rank(UUID playerId, String categoryId)` | `OptionalInt` | The player's place from the last refresh; works offline too |

## Values

### `DeliveryPhase`

`IDLE` (no season has run, or the rotation is stopped), `RUNNING`, `BREAK` (waiting for the next season).

### `DeliverySeason`

| Component | Type | Meaning |
|---|---|---|
| `number` | `int` | The season's number |
| `profileId` | `String` | The profile it runs (its file name under `profiles/`) |
| `name` | `String` | The profile's name in the server's language |
| `startedAt` | `Instant` | When it started |
| `endsAt` | `Instant` | When it ends |

### `DeliveryCategory`

| Component | Type | Meaning |
|---|---|---|
| `id` | `String` | The category's id |
| `name` | `String` | The name players read, in the server's language |
| `tierPoints` | `List<Double>` | The points needed for each tier, the first tier first |

### `DeliveryStanding`

| Component | Type | Meaning |
|---|---|---|
| `rank` | `int` | The place, from 1 |
| `playerId` | `UUID` | The player |
| `playerName` | `String` | The player's name as the ranking knows it |
| `points` | `double` | The player's points in the category |

### `CategoryDelivery`

| Component | Type | Meaning |
|---|---|---|
| `categoryId` | `String` | The category |
| `items` | `int` | How many of its items were delivered |
| `points` | `double` | The points they gave |

## Events

| Event | When | Thread | Cancellable |
|---|---|---|---|
| `ItemsDeliveredEvent` | A player delivered items and the points are on their account; `playerId()`, `items()`, `points()`, `categories()` | the delivering player's thread (main or region thread) | no |

A delivery that gave nothing (no item of the running season) fires no event.

## Examples

**Show a player's standing in the running season**

```java
DeliveryApi.find().ifPresent(delivery -> {
    double points = delivery.points(player.getUniqueId(), DeliveryApi.OVERALL).orElse(0);
    int rank = delivery.rank(player.getUniqueId(), DeliveryApi.OVERALL).orElse(0);
    player.sendMessage("Points: " + points + (rank > 0 ? ", place " + rank : ""));
});
```

**The top three of a category**

```java
List<DeliveryStanding> top = DeliveryApi.find()
        .map(delivery -> delivery.leaderboard("ores"))
        .orElse(List.of())
        .stream().limit(3).toList();
```

**Run a task after a large delivery**

```java
@EventHandler
public void onDelivered(ItemsDeliveredEvent event) {
    if (event.points() >= 100) {
        // Fired on the delivering player's thread: anything that touches the world goes through the scheduler.
        Bukkit.getScheduler().runTask(plugin, () -> announce(event.playerId()));
    }
}
```
