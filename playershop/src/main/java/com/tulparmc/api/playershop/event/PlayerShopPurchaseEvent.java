package com.tulparmc.api.playershop.event;

import com.tulparmc.api.playershop.PlayerShop;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

import java.math.BigDecimal;
import java.util.UUID;

/**
 * A visitor bought items from a SELL shop. The items are already in the buyer's inventory (or their deliveries, when
 * the inventory was full) and the owner is already credited. {@link #shop()} is the shop as it was when the purchase
 * started, so its stock is the stock before the purchase.
 *
 * <p>Fired on the server thread (synchronous). Not cancellable: the purchase is done.
 */
public final class PlayerShopPurchaseEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    private final PlayerShop shop;
    private final UUID buyerId;
    private final int quantity;
    private final BigDecimal paid;
    private final BigDecimal ownerReceives;

    /**
     * @param paid          what the buyer paid in total, the shop's economy's fees included
     * @param ownerReceives what the owner was credited, after the fee
     */
    public PlayerShopPurchaseEvent(PlayerShop shop, UUID buyerId, int quantity, BigDecimal paid, BigDecimal ownerReceives) {
        super(false);
        this.shop = shop;
        this.buyerId = buyerId;
        this.quantity = quantity;
        this.paid = paid;
        this.ownerReceives = ownerReceives;
    }

    /** The shop as it was when the purchase started. */
    public PlayerShop shop() {
        return shop;
    }

    /** The buyer. */
    public UUID buyerId() {
        return buyerId;
    }

    /** How many items were bought. */
    public int quantity() {
        return quantity;
    }

    /** What the buyer paid in total, in the shop's economy. */
    public BigDecimal paid() {
        return paid;
    }

    /** What the owner was credited for the purchase, in the shop's economy. */
    public BigDecimal ownerReceives() {
        return ownerReceives;
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
