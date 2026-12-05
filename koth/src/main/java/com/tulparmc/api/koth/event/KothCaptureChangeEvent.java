package com.tulparmc.api.koth.event;

import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * The zone of a capture-mode koth changed hands: a player started capturing it, or the capture was lost (the zone is
 * empty or contested). Fired when the leader changes, not every second.
 *
 * <p>Fired on the server thread.
 */
public final class KothCaptureChangeEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    private final String kothId;
    private final UUID previousCapturer;
    private final UUID capturer;

    /**
     * @param previousCapturer the player who held the zone until now, null when nobody did
     * @param capturer         the player holding the zone now, null when nobody does
     */
    public KothCaptureChangeEvent(String kothId, @Nullable UUID previousCapturer, @Nullable UUID capturer) {
        super(false);
        this.kothId = Objects.requireNonNull(kothId, "kothId");
        this.previousCapturer = previousCapturer;
        this.capturer = capturer;
    }

    /** The koth's id, as configured. */
    public String kothId() {
        return kothId;
    }

    /** The player who held the zone until now; empty when nobody did. */
    public Optional<UUID> previousCapturer() {
        return Optional.ofNullable(previousCapturer);
    }

    /** The player holding the zone now; empty when the capture was lost. */
    public Optional<UUID> capturer() {
        return Optional.ofNullable(capturer);
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
