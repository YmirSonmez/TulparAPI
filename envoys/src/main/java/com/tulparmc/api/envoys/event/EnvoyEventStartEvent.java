package com.tulparmc.api.envoys.event;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * An envoy event wave started. The crates are not placed yet when this fires: they drop over the next ticks, so
 * {@link #crateCount()} is the planned number of drop spots, not the number of crates in the world.
 *
 * <p>Fired on the server thread, or on a region thread when a player starts the wave with a flare.
 */
public final class EnvoyEventStartEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    @Nullable
    private final Player starter;
    private final int crateCount;

    /**
     * @param starter    the player who started the wave with a flare, or {@code null} on the automatic schedule and for
     *                   {@code /envoy admin start}
     * @param crateCount the planned number of drop spots
     */
    public EnvoyEventStartEvent(@Nullable Player starter, int crateCount) {
        super(!Bukkit.isPrimaryThread());
        this.starter = starter;
        this.crateCount = crateCount;
    }

    /** The player who started the wave, or {@code null} when it started on the automatic schedule or by an admin. */
    @Nullable
    public Player starter() {
        return starter;
    }

    /** The planned number of drop spots. */
    public int crateCount() {
        return crateCount;
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
