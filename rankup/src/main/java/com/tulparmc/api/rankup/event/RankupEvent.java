package com.tulparmc.api.rankup.event;

import com.tulparmc.api.rankup.Rank;
import org.bukkit.Bukkit;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * A player was promoted to a new rank: the promotion is applied and the rank's rewards are granted. Fired by a rankup
 * from the rank menu, a command or {@link com.tulparmc.api.rankup.RankupApi#rankup}.
 *
 * <p>Fired on the thread that ran the rankup (the server thread in practice), so it is not asynchronous.
 */
public final class RankupEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    private final UUID playerId;
    private final Rank from;
    private final Rank to;

    /**
     * @param playerId the player who was promoted
     * @param from     the rank before the promotion, or {@code null} when the player held none
     * @param to       the rank they have now
     */
    public RankupEvent(UUID playerId, Rank from, Rank to) {
        super(!Bukkit.isPrimaryThread());
        this.playerId = Objects.requireNonNull(playerId, "playerId");
        this.from = from;
        this.to = Objects.requireNonNull(to, "to");
    }

    /** The player who was promoted. */
    public UUID playerId() {
        return playerId;
    }

    /** The rank before the promotion; empty when the player held none (their first rankup). */
    public Optional<Rank> from() {
        return Optional.ofNullable(from);
    }

    /** The rank the player has now. */
    public Rank to() {
        return to;
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
