package com.tulparmc.api.moderation.event;

import com.tulparmc.api.moderation.StaffDuty;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;

/**
 * A staff member went off duty on this server: they left, lost the staff permission, or were reconciled out of their
 * session. The session is saved when this fires.
 *
 * <p>Fired on the server thread.
 */
public final class StaffDutyEndEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    private final StaffDuty duty;

    public StaffDutyEndEvent(StaffDuty duty) {
        super(false);
        this.duty = Objects.requireNonNull(duty, "duty");
    }

    /** The staff session that ended. */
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
