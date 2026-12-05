package com.tulparmc.api.sky.event;

import org.bukkit.Bukkit;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;
import java.util.UUID;

/**
 * A player started flying with the timed island fly: their flight is recorded and {@link com.tulparmc.api.sky.SkyApi#isFlying}
 * answers true for them.
 *
 * <p>Fired on the server thread, except on Folia, where it is fired from the thread of the player's region.
 */
public final class FlyStartEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    private final UUID playerId;

    public FlyStartEvent(UUID playerId) {
        super(!Bukkit.isPrimaryThread());
        this.playerId = Objects.requireNonNull(playerId, "playerId");
    }

    /** The player who started flying. */
    public UUID playerId() {
        return playerId;
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
