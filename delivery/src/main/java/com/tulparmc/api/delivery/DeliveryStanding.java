package com.tulparmc.api.delivery;

import java.util.Objects;
import java.util.UUID;

/**
 * A place in a category's ranking, as it was at the last refresh.
 *
 * @param rank       the place, from 1
 * @param playerId   the player
 * @param playerName the player's name as the ranking knows it
 * @param points     the player's points in the category
 */
public record DeliveryStanding(int rank, UUID playerId, String playerName, double points) {

    public DeliveryStanding {
        Objects.requireNonNull(playerId, "playerId");
        Objects.requireNonNull(playerName, "playerName");
    }
}
