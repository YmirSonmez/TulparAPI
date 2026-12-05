package com.tulparmc.api.moderation.event;

import com.tulparmc.api.moderation.Freeze;
import org.bukkit.Bukkit;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;

/**
 * A player was frozen: the freeze is saved and {@code ModerationApi.freeze} already returns it.
 *
 * <p>Fired on the thread that made the freeze: the server thread for a command, a database thread when the save
 * completes. Freezes made on other servers of the network are not announced here.
 */
public final class FreezeStartEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    private final Freeze freeze;

    public FreezeStartEvent(Freeze freeze) {
        super(!Bukkit.isPrimaryThread());
        this.freeze = Objects.requireNonNull(freeze, "freeze");
    }

    /** The new freeze. */
    public Freeze freeze() {
        return freeze;
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
