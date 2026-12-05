package com.tulparmc.api.moderation.event;

import com.tulparmc.api.moderation.Freeze;
import org.bukkit.Bukkit;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * A freeze ended: a staff member lifted it, its time ran out, or the server ended it. The player is no longer frozen
 * when this fires.
 *
 * <p>Fired on the thread that ended the freeze: the server thread for a command, an asynchronous thread when the expiry
 * check runs. Freezes ended on other servers of the network are not announced here.
 */
public final class FreezeEndEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    private final Freeze freeze;
    private final UUID endedBy;
    private final String endReason;

    public FreezeEndEvent(Freeze freeze, UUID endedBy, String endReason) {
        super(!Bukkit.isPrimaryThread());
        this.freeze = Objects.requireNonNull(freeze, "freeze");
        this.endedBy = endedBy;
        this.endReason = Objects.requireNonNull(endReason, "endReason");
    }

    /** The freeze that ended. */
    public Freeze freeze() {
        return freeze;
    }

    /** The staff member who lifted the freeze; empty when it ran out or the server ended it. */
    public Optional<UUID> endedBy() {
        return Optional.ofNullable(endedBy);
    }

    /** Why it ended, as the staff member gave it; {@code ""} when none. */
    public String endReason() {
        return endReason;
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
