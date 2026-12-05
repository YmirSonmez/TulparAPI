package com.tulparmc.api.playerwarps.event;

import com.tulparmc.api.playerwarps.Warp;
import org.bukkit.Bukkit;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

import java.math.BigDecimal;
import java.util.UUID;

/**
 * A visitor arrived at a player warp. Fired once the visitor has arrived and paid the entry fee, so it is never fired
 * for a visit that failed. The owner's own visits are not fired.
 *
 * <p>Fired on the thread that runs the visitor: the server thread, or the region thread of the visitor's location on
 * Folia.
 */
public final class PlayerWarpVisitEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    private final Warp warp;
    private final UUID visitorId;
    private final BigDecimal paid;

    /**
     * @param paid what the visitor paid for the visit (the warp's entry fee); zero when it was free
     */
    public PlayerWarpVisitEvent(Warp warp, UUID visitorId, BigDecimal paid) {
        super(!Bukkit.isPrimaryThread());
        this.warp = warp;
        this.visitorId = visitorId;
        this.paid = paid;
    }

    /** The warp as it was when the visit started. */
    public Warp warp() {
        return warp;
    }

    /** The visitor. */
    public UUID visitorId() {
        return visitorId;
    }

    /** What the visitor paid for the visit; zero when the warp is free to visit. */
    public BigDecimal paid() {
        return paid;
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
