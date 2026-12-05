package com.tulparmc.api.playershop;

import com.tulparmc.api.TulparApi;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * TulparPlayerShop: physical player shops, a block with a sign that sells (or buys) one item at a price, with its
 * owner, stock and economy.
 *
 * <p>Every method here reads TulparPlayerShop's memory, never the database, so it is cheap and can be called from any
 * thread. Creating, deleting and trading at a shop is announced by the events in
 * {@link com.tulparmc.api.playershop.event}. Shops whose product data cannot be read are not listed: they cannot trade
 * either.
 *
 * <pre>{@code
 * PlayerShopApi.find()
 *         .flatMap(shops -> shops.shop(shopId))
 *         .filter(shop -> shop.open() && shop.mode() == ShopMode.SELL)
 *         .ifPresent(shop -> player.sendMessage(shop.unitPrice() + " " + shop.economy() + " each"));
 * }</pre>
 *
 * Available while TulparPlayerShop's {@code shops} module is enabled.
 */
public interface PlayerShopApi {

    /** The API, or empty when TulparPlayerShop (or its shops module) is not enabled. */
    static Optional<PlayerShopApi> find() {
        return TulparApi.find(PlayerShopApi.class);
    }

    /**
     * The API.
     *
     * @throws com.tulparmc.api.ApiUnavailableException when TulparPlayerShop (or its shops module) is not enabled
     */
    static PlayerShopApi get() {
        return TulparApi.get(PlayerShopApi.class);
    }

    /** The shop with this id; empty when there is no such shop. */
    Optional<PlayerShop> shop(String shopId);

    /** Every physical shop on the server, open and closed. */
    List<PlayerShop> shops();

    /** Every shop {@code owner} owns. */
    List<PlayerShop> shopsOf(UUID owner);

    /** Every shop in the world {@code world}, by world name (matched exactly). */
    List<PlayerShop> shopsIn(String world);
}
