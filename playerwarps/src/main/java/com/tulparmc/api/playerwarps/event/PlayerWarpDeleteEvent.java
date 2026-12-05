package com.tulparmc.api.playerwarps.event;

import com.tulparmc.api.playerwarps.Warp;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;
import java.util.UUID;

/**
 * A player warp was deleted: by its owner, by staff, or by the server when its claim went away. It is already gone
 * from {@link com.tulparmc.api.playerwarps.PlayerWarpsApi}; {@link #warp()} is how it was just before.
 *
 * <p>Fired on the server thread (synchronous).
 */
public final class PlayerWarpDeleteEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    private final Warp warp;
    private final UUID actorId;

    /**
     * @param actorId the player who deleted it (its owner or staff), or null when the server did
     */
    public PlayerWarpDeleteEvent(Warp warp, @Nullable UUID actorId) {
        super(false);
        this.warp = warp;
        this.actorId = actorId;
    }

    /** The warp as it was before it was deleted. */
    public Warp warp() {
        return warp;
    }

    /** The player who deleted it; empty when the server did (its claim went away). */
    public Optional<UUID> actor() {
        return Optional.ofNullable(actorId);
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
