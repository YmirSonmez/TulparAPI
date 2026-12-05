# Essentials API

TulparEssentials' everyday features, grouped: AFK state, players' homes, server warps, kits, currency balances and
shop prices. One entry point, `EssentialsApi`, with a small interface per group. Available while TulparEssentials is
enabled. A group whose module is turned off answers as if nothing exists: `false`, an empty `Optional`, or an empty
list. Nothing is ever answered with a made-up placeholder value.

## Dependency

```groovy
compileOnly 'com.github.YmirSonmez.TulparAPI:tulpar-essentials-api:1.0.0'
```

```yaml
depend: [TulparBootstrap]
softdepend: [TulparEssentials]
```

## Getting the API

```java
EssentialsApi.find().ifPresent(essentials -> ...);   // optional
EssentialsApi essentials = EssentialsApi.get();      // required: throws ApiUnavailableException
```

Package `com.tulparmc.api.essentials`, events in `com.tulparmc.api.essentials.event`.

## Groups

| Method | Interface | Module |
|---|---|---|
| `afk()` | `AfkApi` | `afk` |
| `homes()` | `HomeApi` | `homes` |
| `warps()` | `WarpApi` | `warps` |
| `kits()` | `KitApi` | `kits` |
| `economy()` | `EconomyApi` | `economy` |
| `shop()` | `ShopApi` | `shop` |

## Methods

Reads come from memory: cheap, callable from any thread unless noted.

### `AfkApi`

| Method | Returns | Notes |
|---|---|---|
| `isAfk(UUID playerId)` | `boolean` | `false` for a player that is not tracked |
| `afkDuration(UUID playerId)` | `Duration` | Time since they became AFK; `Duration.ZERO` when not AFK |

### `HomeApi`

| Method | Returns | Notes |
|---|---|---|
| `homes(UUID owner)` | `List<Home>` | Sorted by name; only players in memory (online or loaded since joining), otherwise empty |
| `home(UUID owner, String name)` | `Optional<Home>` | Name in any letter case; same memory rule |

### `WarpApi`

| Method | Returns | Notes |
|---|---|---|
| `warps()` | `List<Warp>` | Every warp, hidden ones included, sorted by id |
| `warp(String id)` | `Optional<Warp>` | By id, as in `/warp <id>` |

### `KitApi`

| Method | Returns | Notes |
|---|---|---|
| `kits()` | `List<KitInfo>` | Every kit, in the configured order |
| `state(Player player, String kitId)` | `Optional<KitState>` | Empty for an unknown kit, or while the player's claims are loading |
| `give(Player player, String kitId)` | `boolean` | Server thread. Gives the kit like `/kitadmin give`: no cost, cooldown or claim counted |

### `EconomyApi`

| Method | Returns | Notes |
|---|---|---|
| `balance(UUID playerId, String currencyId)` | `Optional<BigDecimal>` | Main unit (`12.50`); empty for an unknown currency or a balance not in memory. Never waits for the database |

### `ShopApi`

| Method | Returns | Notes |
|---|---|---|
| `buyPrice(Player player, ItemStack item)` | `OptionalDouble` | Price of one item for this player (discounts apply); empty when the shop does not sell it |
| `sellPrice(Player player, ItemStack item)` | `OptionalDouble` | Price the shop pays for one item; empty when it does not buy it |

## Values

### `Home`

| Component | Type | Meaning |
|---|---|---|
| `name` | `String` | Lower-case name |
| `location` | `Location` | Where it is; a new copy each call |
| `icon` | `Material` | The item the homes menu shows |

### `Warp`

| Component | Type | Meaning |
|---|---|---|
| `id` | `String` | The name used in `/warp <id>` |
| `displayName` | `String` | Configured name: MiniMessage, server's default language |
| `category` | `String` | Menu category; `""` when none |
| `location` | `Location` | Where the warp takes players |
| `hidden` | `boolean` | Left out of the warp menu and tab completion (still works by name) |

### `KitInfo`

| Component | Type | Meaning |
|---|---|---|
| `id` | `String` | The name used in `/kit <id>` |
| `displayName` | `String` | Configured name: MiniMessage, default language; `""` when none |
| `category` | `String` | Menu category; `""` when none |

### `KitState`

`LOADING` (claims not loaded yet), `READY`, `COOLDOWN`, `LOCKED` (requirements not met), `USED_UP` (claim limit reached).

## Events

| Event | When | Thread | Cancellable |
|---|---|---|---|
| `AfkChangeEvent` | A player became AFK (`afk()`) or active again; `playerId()`, `playerName()`, `afk()` | server (global) thread | no |
| `KitClaimEvent` | A player received a kit; `playerId()`, `kitId()`, `how()` (`CLAIM`, `BOX`, `BOX_OPENED`, `GIVEN`) | the thread that gave it: the player's thread, or the thread opening a box | no |

## Examples

**Shout when a player goes AFK**

```java
@EventHandler
public void onAfk(AfkChangeEvent event) {
    if (event.afk()) {
        Bukkit.broadcast(Component.text(event.playerName() + " is AFK"));   // server thread: Bukkit calls are fine
    }
}
```

**Teleport to a home, or to a warp when the home is missing**

```java
EssentialsApi essentials = EssentialsApi.get();
Location target = essentials.homes().home(player.getUniqueId(), "base")
        .map(Home::location)
        .or(() -> essentials.warps().warp("spawn").map(Warp::location))
        .orElse(null);
if (target != null) {
    player.teleport(target);
}
```

**Show a shop price in a tooltip**

```java
OptionalDouble price = EssentialsApi.get().shop().buyPrice(player, item);
if (price.isPresent()) {
    lore.add(Component.text(String.format(Locale.ROOT, "Price: %.2f", price.getAsDouble())));
}
```
