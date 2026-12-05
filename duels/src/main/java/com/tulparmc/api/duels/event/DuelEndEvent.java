package com.tulparmc.api.duels.event;

import com.tulparmc.api.duels.DuelOutcome;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * A match that had begun is over and its players are home again. {@link #outcome()} says how it ended; {@link #winners()}
 * and {@link #losers()} are empty for a draw, a voided match or one called off. The statistics of a ranked match may
 * still be updating when this fires.
 *
 * <p>Fired on the server thread.
 */
public final class DuelEndEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    private final UUID matchId;
    private final String mode;
    private final String kitId;
    private final boolean ranked;
    private final List<UUID> players;
    private final List<UUID> winners;
    private final List<UUID> losers;
    private final DuelOutcome outcome;

    /**
     * @param kitId the server kit's id, null when the players fought with their own inventory
     */
    public DuelEndEvent(UUID matchId, String mode, String kitId, boolean ranked, List<UUID> players, List<UUID> winners,
                        List<UUID> losers, DuelOutcome outcome) {
        super(false);
        this.matchId = Objects.requireNonNull(matchId, "matchId");
        this.mode = Objects.requireNonNull(mode, "mode");
        this.kitId = kitId;
        this.ranked = ranked;
        this.players = List.copyOf(players);
        this.winners = List.copyOf(winners);
        this.losers = List.copyOf(losers);
        this.outcome = Objects.requireNonNull(outcome, "outcome");
    }

    /** The match's id. */
    public UUID matchId() {
        return matchId;
    }

    /** The mode id. */
    public String mode() {
        return mode;
    }

    /** The server kit's id; empty when the players fought with their own inventory. */
    public Optional<String> kit() {
        return Optional.ofNullable(kitId);
    }

    /** Whether the players asked for a ranked match. */
    public boolean ranked() {
        return ranked;
    }

    /** Every player in the match. */
    public List<UUID> players() {
        return players;
    }

    /** The players of the winning team; empty for a draw, a void or an aborted match. */
    public List<UUID> winners() {
        return winners;
    }

    /** The players on the other side of the winners; empty when nobody won. */
    public List<UUID> losers() {
        return losers;
    }

    /** How the match ended. */
    public DuelOutcome outcome() {
        return outcome;
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
