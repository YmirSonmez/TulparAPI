package com.tulparmc.api.pvpseason;

import java.util.Objects;
import java.util.UUID;

/**
 * A player's totals in one season.
 *
 * @param playerId   the player
 * @param name       the name they last played under
 * @param points     the points they earned
 * @param kills      their kills
 * @param deaths     their deaths
 * @param bestStreak the longest kill streak
 */
public record PlayerStats(UUID playerId, String name, long points, long kills, long deaths, int bestStreak) {

    public PlayerStats {
        Objects.requireNonNull(playerId, "playerId");
        Objects.requireNonNull(name, "name");
    }
}
