package com.tulparmc.api.pvpseason;

import java.util.Objects;

/**
 * One row of the leaderboard.
 *
 * @param place the row's place, 1 being the first
 * @param stats the player's totals
 */
public record LeaderboardEntry(int place, PlayerStats stats) {

    public LeaderboardEntry {
        Objects.requireNonNull(stats, "stats");
    }
}
