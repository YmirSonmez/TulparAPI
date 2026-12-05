# Cosmetic API

TulparCosmetic's cosmetic slots (categories), the cosmetics of the catalog, and what each player owns and has equipped.
Available while TulparCosmetic is enabled. The player methods answer for players who are online on the server; for a
player who is not online they answer as if nothing were owned or equipped.

## Dependency

```groovy
compileOnly 'com.github.YmirSonmez.TulparAPI:tulpar-cosmetic-api:1.0.0'
```

```yaml
depend: [TulparBootstrap]
softdepend: [TulparCosmetic]
```

## Getting the API

```java
CosmeticApi.find().ifPresent(cosmetics -> ...);   // optional
CosmeticApi cosmetics = CosmeticApi.get();        // required: throws ApiUnavailableException
```

Package `com.tulparmc.api.cosmetic`, events in `com.tulparmc.api.cosmetic.event`.

## Methods

Catalog methods read the loaded catalog. Player methods read the state of online players. Both are memory reads: cheap,
callable from any thread.

| Method | Returns | Notes |
|---|---|---|
| `slots()` | `List<CosmeticSlot>` | Enabled slots (categories), in menu order |
| `slot(String key)` | `Optional<CosmeticSlot>` | One enabled slot |
| `cosmetics(String slotKey)` | `List<Cosmetic>` | Enabled cosmetics of a slot available in the active season; not filtered by access |
| `cosmetic(String cosmeticId)` | `Optional<Cosmetic>` | A cosmetic of the catalog |
| `owns(UUID, String cosmeticId)` | `boolean` | Granted and not expired; online players only |
| `owned(UUID)` | `List<Cosmetic>` | Every owned cosmetic, by slot then id; online players only |
| `equipped(UUID)` | `List<Cosmetic>` | Equipped in every slot, as shown now; online players only |
| `equipped(UUID, String slotKey)` | `List<Cosmetic>` | Equipped in one slot; up to the slot's `maxSelections` |

## Values

### `Cosmetic`

| Component | Type | Meaning |
|---|---|---|
| `id` | `String` | The cosmetic's id in the catalog |
| `slotKey` | `String` | The slot it belongs to |
| `displayName` | `String` | The name as the catalog writes it; not translated per viewer |

### `CosmeticSlot`

| Component | Type | Meaning |
|---|---|---|
| `key` | `String` | The slot's key |
| `displayName` | `String` | The name as the config writes it |
| `multiSelect` | `boolean` | Whether several cosmetics of the slot can be equipped at once |
| `maxSelections` | `int` | How many may be equipped at once (1 for a single-choice slot) |

### `CosmeticGrantSource`

`COMMAND` (given by staff or a command), `PURCHASE` (bought from the menu).

## Events

| Event | When | Thread | Cancellable |
|---|---|---|---|
| `CosmeticEquipEvent` | A player's selection in a slot changed: equipped, unequipped, or the slot cleared; `playerId()`, `slotKey()`, `cosmeticId()` (empty when cleared), `equipped()` | server thread | no |
| `CosmeticGrantEvent` | A player was granted a cosmetic they did not own: `playerId()`, `cosmetic()`, `source()`, `grantedBy()` | server thread | no |
| `CosmeticRevokeEvent` | Staff revoked a cosmetic: `playerId()`, `cosmetic()` | server thread | no |

Expired grants and season changes do not fire `CosmeticRevokeEvent`.

## Examples

**Only players who own the trail may see it**

```java
CosmeticApi.find().ifPresent(cosmetics -> {
    boolean flame = cosmetics.equipped(player.getUniqueId(), "trail").stream()
            .anyMatch(cosmetic -> cosmetic.id().equals("trail_flame"));
    if (flame) {
        spawnFlameTrail(player);
    }
});
```

**A line in the player's scoreboard with the hat they wear**

```java
String hat = CosmeticApi.find()
        .flatMap(cosmetics -> cosmetics.equipped(player.getUniqueId(), "hat").stream().findFirst())
        .map(Cosmetic::displayName)
        .orElse("none");
```

**Thank a player for a purchase**

```java
@EventHandler
public void onGrant(CosmeticGrantEvent event) {
    if (event.source() == CosmeticGrantSource.PURCHASE) {
        Bukkit.getPlayer(event.playerId()).sendMessage("Thanks for buying " + event.cosmetic().id() + "!");
    }
}
```
