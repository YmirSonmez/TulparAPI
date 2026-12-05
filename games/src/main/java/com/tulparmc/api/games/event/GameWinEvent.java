package com.tulparmc.api.games.event;

import org.bukkit.Bukkit;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;
import java.util.UUID;

/**
 * A player won a game and was paid its reward (money, and the game's reward commands have run). A round won by a
 * competition (the most mined, placed, ...) is a win too. Fired just before the {@link GameEndEvent} of the same game.
 *
 * <p>Fired on the server thread, except for a round answered in chat, which is fired on the chat thread: check
 * {@link #isAsynchronous()}.
 */
public final class GameWinEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    private final String gameId;
    private final UUID playerId;
    private final double reward;
    private final String currency;

    /**
     * @param gameId   the game's id
     * @param playerId the winner
     * @param reward   the money paid out
     * @param currency the currency it was paid in, the server's default when empty
     */
    public GameWinEvent(String gameId, UUID playerId, double reward, String currency) {
        super(!Bukkit.isPrimaryThread());
        this.gameId = Objects.requireNonNull(gameId, "gameId");
        this.playerId = Objects.requireNonNull(playerId, "playerId");
        this.reward = reward;
        this.currency = Objects.requireNonNull(currency, "currency");
    }

    /** The game's id. */
    public String gameId() {
        return gameId;
    }

    /** The winner. */
    public UUID playerId() {
        return playerId;
    }

    /** The money paid out (for a duel, the winnings after the house edge). */
    public double reward() {
        return reward;
    }

    /** The currency the reward was paid in; {@code ""} for the server's default currency. */
    public String currency() {
        return currency;
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
