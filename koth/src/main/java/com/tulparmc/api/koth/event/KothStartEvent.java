package com.tulparmc.api.koth.event;

import com.tulparmc.api.koth.KothMode;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;

/**
 * A koth opened: its arena is built, the players can join and {@link com.tulparmc.api.koth.KothApi#active()} already
 * reports it.
 *
 * <p>Fired on the server thread.
 */
public final class KothStartEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    private final String kothId;
    private final String name;
    private final KothMode mode;
    private final int timeLimitSeconds;

    /**
     * @param timeLimitSeconds the time limit in seconds; -1 when the koth has none
     */
    public KothStartEvent(String kothId, String name, KothMode mode, int timeLimitSeconds) {
        super(false);
        this.kothId = Objects.requireNonNull(kothId, "kothId");
        this.name = Objects.requireNonNull(name, "name");
        this.mode = Objects.requireNonNull(mode, "mode");
        this.timeLimitSeconds = timeLimitSeconds;
    }

    /** The koth's id, as configured. */
    public String kothId() {
        return kothId;
    }

    /** The koth's display name. */
    public String name() {
        return name;
    }

    /** How the koth is won. */
    public KothMode mode() {
        return mode;
    }

    /** The time limit in seconds; -1 when the koth has none. */
    public int timeLimitSeconds() {
        return timeLimitSeconds;
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
