package com.tulparmc.api.koth.event;

import com.tulparmc.api.koth.KothEndReason;
import com.tulparmc.api.koth.KothMode;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * A koth ended: its prizes (if it had any for this ending) are paid, the players are back where they were and the arena
 * is taken down. {@link com.tulparmc.api.koth.KothApi#active()} no longer reports it.
 *
 * <p>Fired on the server thread.
 */
public final class KothEndEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    private final String kothId;
    private final String name;
    private final KothMode mode;
    private final KothEndReason reason;
    private final UUID winner;

    /**
     * @param winner the player who won and was paid, null when nobody was (or the koth ended without prizes)
     */
    public KothEndEvent(String kothId, String name, KothMode mode, KothEndReason reason, @Nullable UUID winner) {
        super(false);
        this.kothId = Objects.requireNonNull(kothId, "kothId");
        this.name = Objects.requireNonNull(name, "name");
        this.mode = Objects.requireNonNull(mode, "mode");
        this.reason = Objects.requireNonNull(reason, "reason");
        this.winner = winner;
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

    /** Why it ended. */
    public KothEndReason reason() {
        return reason;
    }

    /** The winner, who was paid the first prize; empty when nobody was (or the koth ended without prizes). */
    public Optional<UUID> winner() {
        return Optional.ofNullable(winner);
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
