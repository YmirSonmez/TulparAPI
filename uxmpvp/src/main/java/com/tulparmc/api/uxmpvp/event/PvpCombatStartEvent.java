package com.tulparmc.api.uxmpvp.event;

import org.bukkit.Bukkit;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * A player got a combat tag: they were hit (or hit someone) and are now in combat. {@code UxmPvpApi.inCombat} already
 * reports it.
 *
 * <p>Fired on the server thread (the region thread of the tagged player on Folia).
 */
public final class PvpCombatStartEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    private final UUID playerId;
    private final UUID opponentId;
    private final int durationSeconds;

    /**
     * @param opponentId who tagged them; null when unknown
     */
    public PvpCombatStartEvent(UUID playerId, UUID opponentId, int durationSeconds) {
        super(!Bukkit.isPrimaryThread());
        this.playerId = Objects.requireNonNull(playerId, "playerId");
        this.opponentId = opponentId;
        this.durationSeconds = durationSeconds;
    }

    /** The tagged player. */
    public UUID playerId() {
        return playerId;
    }

    /** The player on the other side of the fight; empty when unknown. */
    public Optional<UUID> opponent() {
        return Optional.ofNullable(opponentId);
    }

    /** The tag's length in seconds. */
    public int durationSeconds() {
        return durationSeconds;
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
