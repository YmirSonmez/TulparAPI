package com.tulparmc.api.playerwarps.event;

import com.tulparmc.api.playerwarps.Warp;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

/**
 * A player warp was created. It is saved and {@link com.tulparmc.api.playerwarps.PlayerWarpsApi} already returns it.
 * Moving an existing warp to a new spot fires no event.
 *
 * <p>Fired on the server thread (synchronous).
 */
public final class PlayerWarpCreateEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    private final Warp warp;

    public PlayerWarpCreateEvent(Warp warp) {
        super(false);
        this.warp = warp;
    }

    /** The new warp. */
    public Warp warp() {
        return warp;
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
