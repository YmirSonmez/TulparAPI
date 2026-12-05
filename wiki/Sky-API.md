# Sky API

TulparSky's island tools: the timed island fly (each player's balance, who is flying right now, the server-wide
free-fly window) and the island ad slots players rent to advertise their warp. Available while TulparSky is enabled;
the fly methods give 0 or `false` while the `fly` module is off, and the ad slot methods give an empty list while the
`ad` module is off.

## Dependency

```groovy
compileOnly 'com.github.YmirSonmez.TulparAPI:tulpar-sky-api:1.0.0'
```

```yaml
depend: [TulparBootstrap]
softdepend: [TulparSky]
```

## Getting the API

```java
SkyApi.find().ifPresent(sky -> ...);   // optional
SkyApi sky = SkyApi.get();             // required: throws ApiUnavailableException
```

Package `com.tulparmc.api.sky`, events in `com.tulparmc.api.sky.event`.

## Methods

Every method reads TulparSky's memory: cheap, callable from any thread.

| Method | Returns | Notes |
|---|---|---|
| `flyTimeRemaining(UUID playerId)` | `long` | Seconds of timed fly left. `0` when none, and for a player whose balance is not loaded (offline). A player with the unlimited-fly permission is never charged, so `0` can show for them while they fly |
| `isFlying(UUID playerId)` | `boolean` | Flying with the timed fly right now |
| `isGlobalFlyActive()` | `boolean` | The server-wide free-fly window is open: everyone flies free while it lasts |
| `globalFlyRemainingSeconds()` | `long` | Seconds left in that window; `0` when it is not open |
| `activeAdSlots()` | `List<AdSlot>` | Every rented ad slot, across all ad packages |
| `activeAdSlots(String packageId)` | `List<AdSlot>` | The rented slots of one package; empty when there are none or no such package |

## Values

### `AdSlot`

| Component | Type | Meaning |
|---|---|---|
| `packageId` | `String` | The ad package the slot belongs to |
| `slotIndex` | `int` | The slot's number inside its package, from 0 |
| `ownerId` | `UUID` | The player who rented the slot |
| `ownerName` | `String` | The owner's name when they rented it |
| `warpName` | `String` | The island warp the advertisement sends visitors to |
| `message` | `String` | The advertisement's own text; `""` when the owner wrote none |
| `price` | `double` | What the owner paid for this rental |
| `currency` | `String` | The id of the currency the price is in, as the server's economy names it |
| `startedAt` | `Instant` | When the rental started |
| `expiresAt` | `Instant` | When the rental ends |

## Events

| Event | When | Thread | Cancellable |
|---|---|---|---|
| `FlyStartEvent` | A player started flying with the timed fly; `playerId()` | server thread (on Folia, the player's region thread) | no |
| `FlyStopEvent` | A player stopped flying: landed, ran out of time, left the island, a staff command or quit; `playerId()` | server thread (on Folia, the player's region thread) | no |
| `AdSlotRentedEvent` | An ad slot was rented at its fixed price and saved; `slot()` | async | no |

`FlyStopEvent` is not fired when the fly module is turned off or the server stops.

## Examples

**Show the time left on a scoreboard**

```java
String left = SkyApi.find()
        .map(sky -> formatSeconds(sky.flyTimeRemaining(player.getUniqueId())))   // formatSeconds: your own text
        .orElse("-");
```

**Tell a player when their flight ends**

```java
@EventHandler
public void onFlyStop(FlyStopEvent event) {
    Player player = Bukkit.getPlayer(event.playerId());
    if (player != null) {
        player.sendMessage("Your flight has ended.");
    }
}
```

**Announce new ad rentals on Discord**

```java
@EventHandler
public void onRented(AdSlotRentedEvent event) {
    AdSlot slot = event.slot();
    discord.send(slot.ownerName() + " rented " + slot.packageId() + " #" + slot.slotIndex()
            + " for " + slot.price() + " " + slot.currency());   // async: no Bukkit calls here
}
```
