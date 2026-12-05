package com.tulparmc.api.playershop.event;

import com.tulparmc.api.playershop.PlayerShop;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * A physical shop was closed for good by its owner or by staff. Its unsold stock and delivered items go to the owner's
 * deliveries. It is already gone from {@link com.tulparmc.api.playershop.PlayerShopApi}; {@link #shop()} is how it was
 * just before.
 *
 * <p>Fired on the server thread (synchronous).
 */
public final class PlayerShopDeleteEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    private final PlayerShop shop;
    private final UUID actorId;

    /**
     * @param actorId the player who asked for it: the owner, or staff
     */
    public PlayerShopDeleteEvent(PlayerShop shop, UUID actorId) {
        super(false);
        this.shop = shop;
        this.actorId = actorId;
    }

    /** The shop as it was before it was closed. */
    public PlayerShop shop() {
        return shop;
    }

    /** The player who asked for it (the owner or staff). */
    public UUID actorId() {
        return actorId;
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
