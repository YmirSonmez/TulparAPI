package com.tulparmc.api.envoys.event;

import com.tulparmc.api.envoys.EnvoyEndReason;
import org.bukkit.Bukkit;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

/**
 * An envoy event wave ended. Every crate still standing has already been removed when this fires, and the next
 * automatic wave is already scheduled.
 *
 * <p>Fired on the server thread, or on a region thread when the last crate is opened.
 */
public final class EnvoyEventEndEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    private final EnvoyEndReason reason;

    public EnvoyEventEndEvent(EnvoyEndReason reason) {
        super(!Bukkit.isPrimaryThread());
        this.reason = reason;
    }

    /** Why the wave ended. */
    public EnvoyEndReason reason() {
        return reason;
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
