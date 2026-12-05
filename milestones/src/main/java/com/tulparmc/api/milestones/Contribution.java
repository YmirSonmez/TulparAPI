package com.tulparmc.api.milestones;

import java.util.Objects;
import java.util.UUID;

/**
 * A player's place in a goal's contribution ranking, as it was when you asked for it.
 *
 * @param rank       the place, from 1
 * @param playerId   the player
 * @param playerName the player's name as the ranking knows it
 * @param points     the player's points in the ranking's scope; a higher number is a bigger contribution. The scale is the
 *                   goal's own, so compare points within one ranking only
 */
public record Contribution(int rank, UUID playerId, String playerName, double points) {

    public Contribution {
        Objects.requireNonNull(playerId, "playerId");
        Objects.requireNonNull(playerName, "playerName");
    }
}
