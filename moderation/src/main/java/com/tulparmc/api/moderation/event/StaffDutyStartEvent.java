package com.tulparmc.api.moderation.event;

import com.tulparmc.api.moderation.StaffDuty;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;

/**
 * A staff member went on duty on this server (joined with the staff permission, or the staff module started).
 *
 * <p>Fired on the server thread.
 */
public final class StaffDutyStartEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    private final StaffDuty duty;

    public StaffDutyStartEvent(StaffDuty duty) {
        super(false);
        this.duty = Objects.requireNonNull(duty, "duty");
    }

    /** The new staff session. */
    public StaffDuty duty() {
        return duty;
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
