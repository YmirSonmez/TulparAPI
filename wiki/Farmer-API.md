# Farmer API

TulparFarmer's claim farmers: who owns and may use each one, what each one stores and at which level, its statistics,
and the events of placing, taking back, selling and upgrading. Available while TulparFarmer's `Farmer` module is
enabled.

## Dependency

```groovy
compileOnly 'com.github.YmirSonmez.TulparAPI:tulpar-farmer-api:1.0.0'
```

```yaml
depend: [TulparBootstrap]
softdepend: [TulparFarmer]
```

## Getting the API

```java
FarmerApi.find().ifPresent(farmers -> ...);   // optional
FarmerApi farmers = FarmerApi.get();          // required: throws ApiUnavailableException
```

Package `com.tulparmc.api.farmer`, events in `com.tulparmc.api.farmer.event`.

## Methods

Every method reads TulparFarmer's memory: cheap, callable from any thread. `ownedBy` and `usableBy` look at every
farmer on the server, so call them from a menu or a command, not from an event that fires often.

| Method | Returns | Notes |
|---|---|---|
| `get(UUID farmerId)` | `Optional<FarmerInfo>` | By id |
| `at(Location)` | `Optional<FarmerInfo>` | The farmer whose claim covers the block; not found once its claim was deleted |
| `ownedBy(UUID owner)` | `List<FarmerInfo>` | Scans every farmer |
| `usableBy(UUID playerId)` | `List<FarmerInfo>` | Owned or a member; scans every farmer |
| `stock(UUID farmerId)` | `List<FarmerStock>` | Every product it collects, with amount, level and capacity |
| `totals(UUID farmerId)` | `Optional<FarmerTotals>` | Collected, sold and earned, lifetime |
| `can(UUID, UUID, FarmerPermission)` | `boolean` | The owner may do everything; a member what they were given |

## Values

### `FarmerInfo`

| Component | Type | Meaning |
|---|---|---|
| `id` | `UUID` | Stable id |
| `owner` | `UUID` | The owner |
| `world`, `minX`, `minY`, `minZ`, `maxX`, `maxY`, `maxZ` | `String`, `int` | The claim the farmer covers |
| `enabled` | `boolean` | Whether it collects; false once its claim was deleted |

### `FarmerStock`

| Component | Type | Meaning |
|---|---|---|
| `material` | `Material` | The product |
| `amount` | `long` | How many are stored |
| `level` | `int` | Its level in this farmer |
| `capacity` | `int` | The most the level lets it store |

### `FarmerTotals`

`collected` (long), `sold` (long), `earned` (double, after tax).

### `FarmerPermission`

`VIEW`, `SELL`, `SETTINGS`, `TAKE`.

## Events

| Event | When | Thread | Cancellable |
|---|---|---|---|
| `FarmerPlaceEvent` | A farmer was placed; `farmer()` | server thread | no |
| `FarmerRemoveEvent` | A farmer was taken back or deleted; `farmer()` (before), `recipientId()` | server thread | no |
| `FarmerSellEvent` | A product was sold; `farmerId()`, `sellerId()` (empty when automatic), `material()`, `amount()`, `earned()`, `tax()` | server thread | no |
| `FarmerUpgradeEvent` | A player raised a product's level; `farmerId()`, `playerId()`, `product()`, `level()`, `cost()` | server thread | no |

Staff level changes do not fire `FarmerUpgradeEvent`.

## Examples

**The farmer's stock as a line of text**

```java
String stock = FarmerApi.find()
        .map(farmers -> farmers.stock(farmerId).stream()
                .map(entry -> entry.material() + " " + entry.amount() + "/" + entry.capacity())
                .collect(Collectors.joining(", ")))
        .orElse("");
```

**Tell the owner when a farmer is placed in their name**

```java
@EventHandler
public void onPlace(FarmerPlaceEvent event) {
    Player owner = Bukkit.getPlayer(event.farmer().owner());
    if (owner != null) {
        owner.sendMessage("Your farmer is working in " + event.farmer().world() + ".");
    }
}
```

**Reward the first upgrade of a product to level 5**

```java
@EventHandler
public void onUpgrade(FarmerUpgradeEvent event) {
    if (event.level() == 5) {
        rewards.give(event.playerId(), "farmer-level-5");   // on the server thread: fine here
    }
}
```
