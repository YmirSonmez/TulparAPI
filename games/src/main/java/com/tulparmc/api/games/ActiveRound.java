package com.tulparmc.api.games;

import java.util.Objects;

/**
 * The round game running right now, as it was when you asked for it.
 *
 * @param gameId           the game's id, such as {@code trivia} or {@code hunt} ({@link GamesApi} lists them)
 * @param secondsRemaining how many seconds are left before the round times out; 0 once it is about to end
 */
public record ActiveRound(String gameId, long secondsRemaining) {

    public ActiveRound {
        Objects.requireNonNull(gameId, "gameId");
    }
}
