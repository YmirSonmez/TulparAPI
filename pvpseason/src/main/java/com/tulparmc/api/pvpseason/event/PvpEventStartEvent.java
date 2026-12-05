package com.tulparmc.api.pvpseason.event;

import com.tulparmc.api.pvpseason.PvpEventType;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

/**
 * An automatic season event began, started by the timer or by staff. It is already running when this fires.
 *
 * <p>Fired on the server thread.
 */
public final class PvpEventStartEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    private final PvpEventType type;

    public PvpEventStartEvent(PvpEventType type) {
        super(false);
        this.type = type;
    }

    /** The kind of event that started. */
    public PvpEventType type() {
        return type;
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
