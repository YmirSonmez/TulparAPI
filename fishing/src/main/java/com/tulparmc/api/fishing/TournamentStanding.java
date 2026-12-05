package com.tulparmc.api.fishing;

import java.util.Objects;
import java.util.UUID;

/**
 * A place in the running tournament, as it was when you asked for it.
 *
 * @param rank       the place, from 1
 * @param playerId   the player
 * @param playerName the player's name when they last scored
 * @param score      the score, in the unit of the tournament's {@link TournamentKind}
 * @param catches    how many fish the player has caught in this tournament
 */
public record TournamentStanding(int rank, UUID playerId, String playerName, double score, int catches) {

    public TournamentStanding {
        Objects.requireNonNull(playerId, "playerId");
        Objects.requireNonNull(playerName, "playerName");
    }
}
