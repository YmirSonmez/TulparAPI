# PlayerShop API

TulparPlayerShop's physical player shops: a block with a sign that sells one item to visitors (SELL), or buys one item
from them out of a budget its owner set aside (BUY). Each shop has an owner, a place, a product, a unit price in an
economy, and stock. Available while TulparPlayerShop's `shops` module is enabled. The API only reads shops and fires
events; creating, trading and deleting shops stay with the commands and menus.

## Dependency

```groovy
compileOnly 'com.github.YmirSonmez.TulparAPI:tulpar-playershop-api:1.0.0'
```

```yaml
depend: [TulparBootstrap]
softdepend: [TulparPlayerShop]
```

## Getting the API

```java
PlayerShopApi.find().ifPresent(shops -> ...);   // optional
PlayerShopApi shops = PlayerShopApi.get();      // required: throws ApiUnavailableException
```

Package `com.tulparmc.api.playershop`, events in `com.tulparmc.api.playershop.event`.

## Methods

Every method reads TulparPlayerShop's memory: cheap, callable from any thread. Shops whose product data cannot be
read are not listed, since they cannot trade either.

| Method | Returns | Notes |
|---|---|---|
| `shop(String shopId)` | `Optional<PlayerShop>` | By id |
| `shops()` | `List<PlayerShop>` | Every physical shop, open and closed |
| `shopsOf(UUID owner)` | `List<PlayerShop>` | The shops the player owns |
| `shopsIn(String world)` | `List<PlayerShop>` | The shops in a world, by world name |

## Values

### `PlayerShop`

| Component | Type | Meaning |
|---|---|---|
| `id` | `String` | Stable id for the shop's whole life |
| `owner` | `UUID` | The owner |
| `name` | `String` | The owner's name for the shop; `""` when none |
| `world`, `x`, `y`, `z` | `String`, `double` | The shop's block |
| `product` | `ItemStack` | One item of what the shop trades (a copy) |
| `mode` | `ShopMode` | `SELL` or `BUY` |
| `unitPrice` | `BigDecimal` | Price of one item, in the shop's economy |
| `economy` | `String` | The economy the shop trades in |
| `stock` | `int` | SELL: items for sale. BUY: items delivered and not collected yet |
| `capacity` | `int` | The most items the stock can hold |
| `wanted` | `int` | BUY: how many more the owner wants; `0` for SELL |
| `open` | `boolean` | Switched on; a closed shop is shown but trades nothing |

`shop.location()` returns the block as a Bukkit `Location`, or empty while the world is not loaded.

### `ShopMode`

`SELL` (visitors buy from the shop), `BUY` (visitors sell to the shop).

## Events

| Event | When | Thread | Cancellable |
|---|---|---|---|
| `PlayerShopCreateEvent` | A shop was opened; `shop()` | server | no |
| `PlayerShopDeleteEvent` | A shop was closed for good; `shop()` (as it was), `actorId()` (the owner or staff) | server | no |
| `PlayerShopPurchaseEvent` | A visitor bought from a SELL shop; `shop()` (as the purchase started), `buyerId()`, `quantity()`, `paid()`, `ownerReceives()` | server | no |

Sales into BUY shops fire no event in this version.

## Examples

**Price check for a shop**

```java
PlayerShopApi.find()
        .flatMap(shops -> shops.shop(shopId))
        .filter(shop -> shop.open() && shop.mode() == ShopMode.SELL)
        .ifPresent(shop -> player.sendMessage(shop.unitPrice().toPlainString() + " " + shop.economy() + " each, "
                + shop.stock() + " left"));
```

**Count the shops of a player in a world**

```java
int count = PlayerShopApi.find()
        .map(shops -> (int) shops.shopsOf(player.getUniqueId()).stream()
                .filter(shop -> shop.world().equals(player.getWorld().getName()))
                .count())
        .orElse(0);
```

**Log every purchase**

```java
@EventHandler
public void onPurchase(PlayerShopPurchaseEvent event) {
    log.info(event.buyerId() + " bought " + event.quantity() + "x from " + event.shop().id()
            + " for " + event.paid().toPlainString() + " " + event.shop().economy());
}
```
