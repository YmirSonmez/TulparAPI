package com.tulparmc.api.moderation.event;

import com.tulparmc.api.moderation.Vanish;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;

/**
 * A player started vanishing: the effects are applied and {@code ModerationApi.vanish} already returns the session. The
 * session is saved to the database afterwards.
 *
 * <p>Fired on the server thread. Vanish sessions on other servers of the network are not announced here.
 */
public final class VanishStartEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    private final Vanish vanish;

    public VanishStartEvent(Vanish vanish) {
        super(false);
        this.vanish = Objects.requireNonNull(vanish, "vanish");
    }

    /** The new vanish session. */
    public Vanish vanish() {
        return vanish;
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
