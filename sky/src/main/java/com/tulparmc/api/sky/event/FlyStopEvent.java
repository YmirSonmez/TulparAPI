package com.tulparmc.api.sky.event;

import org.bukkit.Bukkit;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;
import java.util.UUID;

/**
 * A player stopped flying with the timed island fly, by landing, running out of time, leaving the island, a staff
 * command or quitting. {@link com.tulparmc.api.sky.SkyApi#isFlying} answers false for them from now on.
 *
 * <p>Fired on the server thread, except on Folia, where it is fired from the thread of the player's region. It is not
 * fired when the fly module is turned off or the server stops.
 */
public final class FlyStopEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    private final UUID playerId;

    public FlyStopEvent(UUID playerId) {
        super(!Bukkit.isPrimaryThread());
        this.playerId = Objects.requireNonNull(playerId, "playerId");
    }

    /** The player who stopped flying. */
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
