# PlayerWarps API

TulparPlayerWarps' player warps: the places players open inside their own claim for others to visit, with their owner,
location, category, entry fee, lock state, visits and stars. Available while TulparPlayerWarps' `PlayerWarps` module is
enabled. The API only reads warps and fires events; creating, moving, deleting and visiting warps stay with the
commands and menus.

## Dependency

```groovy
compileOnly 'com.github.YmirSonmez.TulparAPI:tulpar-playerwarps-api:1.0.0'
```

```yaml
depend: [TulparBootstrap]
softdepend: [TulparPlayerWarps]
```

## Getting the API

```java
PlayerWarpsApi.find().ifPresent(warps -> ...);   // optional
PlayerWarpsApi warps = PlayerWarpsApi.get();     // required: throws ApiUnavailableException
```

Package `com.tulparmc.api.playerwarps`, events in `com.tulparmc.api.playerwarps.event`.

## Methods

Every method reads TulparPlayerWarps' memory: cheap, callable from any thread. Names are matched case-insensitively.

| Method | Returns | Notes |
|---|---|---|
| `warp(String name)` | `Optional<Warp>` | By name |
| `warps()` | `List<Warp>` | Every warp, open and closed, locked and unlocked |
| `warpsOf(UUID owner)` | `List<Warp>` | The warps the player owns |
| `warpsIn(String category)` | `List<Warp>` | Warps in a category, by the category id the server defines |
| `stats(String name)` | `Optional<WarpStats>` | Visits and stars; empty when there is no such warp |

## Values

### `Warp`

| Component | Type | Meaning |
|---|---|---|
| `name` | `String` | Lowercase, unique on the server |
| `owner` | `UUID` | The owner |
| `world` | `String` | The world's name |
| `x`, `y`, `z` | `double` | The spot visitors arrive at |
| `yaw`, `pitch` | `float` | The direction visitors face on arrival |
| `entryFee` | `BigDecimal` | What one visit costs a visitor; zero when free |
| `locked` | `boolean` | Only the owner and staff may visit |
| `closed` | `boolean` | Closed because its claim changed; visits are refused until the owner reopens it |
| `category` | `String` | The category id; `""` when the server defines none |
| `description` | `String` | The owner's short description; `""` when none |

`warp.location()` returns the spot as a Bukkit `Location`, or empty while the world is not loaded.

### `WarpStats`

| Component | Type | Meaning |
|---|---|---|
| `totalVisits` | `long` | Visits so far (everyone but the owner, every time) |
| `uniqueVisitors` | `int` | Different players who visited |
| `averageStars` | `double` | Average of the stars, 1 to 5; `0` when nobody rated it |
| `votes` | `int` | How many players rated it |

## Events

| Event | When | Thread | Cancellable |
|---|---|---|---|
| `PlayerWarpCreateEvent` | A warp was created; `warp()`. Moving an existing warp fires nothing | server | no |
| `PlayerWarpDeleteEvent` | A warp was deleted; `warp()` (as it was), `actor()` (empty when the server did it, for a claim that went away) | server | no |
| `PlayerWarpVisitEvent` | A visitor arrived (and paid); `warp()` (as the visit started), `visitorId()`, `paid()` (zero when free). The owner's own visits are not fired | the visitor's thread | no |

## Examples

**Announce new warps on Discord**

```java
@EventHandler
public void onCreate(PlayerWarpCreateEvent event) {
    Warp warp = event.warp();
    discord.send("New warp " + warp.name() + " in " + warp.world());   // the event is on the server thread: send it async
}
```

**Show a warp's visits and stars**

```java
PlayerWarpsApi.find()
        .flatMap(warps -> warps.stats("spawn-market"))
        .ifPresent(stats -> player.sendMessage(stats.totalVisits() + " visits, "
                + (stats.votes() == 0 ? "not rated" : String.format("%.1f stars", stats.averageStars()))));
```

**Log paid visits**

```java
@EventHandler
public void onVisit(PlayerWarpVisitEvent event) {
    if (event.paid().signum() > 0) {
        getLogger().info(event.visitorId() + " paid " + event.paid().toPlainString() + " to visit " + event.warp().name());
    }
}
```
