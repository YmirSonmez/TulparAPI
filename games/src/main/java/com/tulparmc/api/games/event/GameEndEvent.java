package com.tulparmc.api.games.event;

import org.bukkit.Bukkit;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * A game ended. A round ends when someone wins it, when its time runs out, or when staff stop it; a duel ends with its
 * result, which is a tie when there is no winner. The game is already gone from {@link com.tulparmc.api.games.GamesApi}
 * when this is fired, and its duellists are free again.
 *
 * <p>Fired on the server thread, except for a round answered in chat, which is fired on the chat thread: check
 * {@link #isAsynchronous()}.
 */
public final class GameEndEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    private final String gameId;
    private final List<UUID> players;
    private final UUID winnerId;

    /**
     * @param gameId   the game's id
     * @param players  the duellists, or an empty list for a round
     * @param winnerId the winner, or null when there is none (a tie, a timed-out or stopped round)
     */
    public GameEndEvent(String gameId, List<UUID> players, @Nullable UUID winnerId) {
        super(!Bukkit.isPrimaryThread());
        this.gameId = Objects.requireNonNull(gameId, "gameId");
        this.players = List.copyOf(players);
        this.winnerId = winnerId;
    }

    /** The game's id, such as {@code trivia} or {@code coinflip}. */
    public String gameId() {
        return gameId;
    }

    /** The duellists of a wagered duel; empty for a round. */
    public List<UUID> players() {
        return players;
    }

    /** The winner; empty when nobody won (a tie, a round that timed out or was stopped). */
    public Optional<UUID> winner() {
        return Optional.ofNullable(winnerId);
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
