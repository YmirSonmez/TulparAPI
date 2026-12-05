package com.tulparmc.api.pvpseason.event;

import com.tulparmc.api.pvpseason.PvpEventType;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

/**
 * An automatic season event ended. It is no longer running when this fires.
 *
 * <p>Fired on the server thread.
 */
public final class PvpEventEndEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    private final PvpEventType type;
    private final boolean announced;

    /**
     * @param type      the kind of event that ended
     * @param announced whether it ended on its own and its result was announced; false when staff stopped it or the
     *                  plugin shut down
     */
    public PvpEventEndEvent(PvpEventType type, boolean announced) {
        super(false);
        this.type = type;
        this.announced = announced;
    }

    /** The kind of event that ended. */
    public PvpEventType type() {
        return type;
    }

    /** Whether it ended on its own with its result announced; false when staff stopped it or the plugin shut down. */
    public boolean announced() {
        return announced;
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
