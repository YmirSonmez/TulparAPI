package com.tulparmc.api.moderation.event;

import com.tulparmc.api.moderation.Vanish;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;

/**
 * A player stopped vanishing, either by turning it off or by leaving the server. The player is visible again when this
 * fires, unless they left.
 *
 * <p>Fired on the server thread. Vanish sessions that end on other servers of the network are not announced here.
 */
public final class VanishEndEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    private final Vanish vanish;
    private final boolean disconnected;

    public VanishEndEvent(Vanish vanish, boolean disconnected) {
        super(false);
        this.vanish = Objects.requireNonNull(vanish, "vanish");
        this.disconnected = disconnected;
    }

    /** The vanish session that ended. */
    public Vanish vanish() {
        return vanish;
    }

    /** Whether it ended because the player left the server. */
    public boolean disconnected() {
        return disconnected;
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
