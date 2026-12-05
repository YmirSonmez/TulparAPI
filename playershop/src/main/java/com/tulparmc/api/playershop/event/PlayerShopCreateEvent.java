package com.tulparmc.api.playershop.event;

import com.tulparmc.api.playershop.PlayerShop;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

/**
 * A physical shop was opened. It is saved and {@link com.tulparmc.api.playershop.PlayerShopApi} already returns it.
 *
 * <p>Fired on the server thread (synchronous).
 */
public final class PlayerShopCreateEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    private final PlayerShop shop;

    public PlayerShopCreateEvent(PlayerShop shop) {
        super(false);
        this.shop = shop;
    }

    /** The new shop. */
    public PlayerShop shop() {
        return shop;
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
