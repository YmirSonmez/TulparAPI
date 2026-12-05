package com.tulparmc.api.games.event;

import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * A game started: a round game was announced to everyone, or a wagered duel was accepted. A round has no players (anyone
 * may answer it); a duel lists the two duellists.
 *
 * <p>Fired on the server thread.
 */
public final class GameStartEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    private final String gameId;
    private final List<UUID> players;

    /**
     * @param gameId  the game's id
     * @param players the duellists, or an empty list for a round
     */
    public GameStartEvent(String gameId, List<UUID> players) {
        super(false);
        this.gameId = Objects.requireNonNull(gameId, "gameId");
        this.players = List.copyOf(players);
    }

    /** The game's id, such as {@code trivia} or {@code coinflip}. */
    public String gameId() {
        return gameId;
    }

    /** The duellists of a wagered duel; empty for a round, which anyone may join. */
    public List<UUID> players() {
        return players;
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
