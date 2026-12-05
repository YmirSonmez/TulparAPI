package com.tulparmc.api.pvpseason;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

/**
 * A player who finished on the podium of a past season.
 *
 * @param season     the season's number
 * @param seasonName the season's name
 * @param place      1, 2 or 3
 * @param playerId   the player
 * @param name       the name they played under
 * @param points     their points in that season
 * @param kills      their kills in that season
 * @param endedAt    when the season ended
 */
public record Champion(int season, String seasonName, int place, UUID playerId, String name, long points, long kills,
                       Instant endedAt) {

    public Champion {
        Objects.requireNonNull(seasonName, "seasonName");
        Objects.requireNonNull(playerId, "playerId");
        Objects.requireNonNull(name, "name");
        Objects.requireNonNull(endedAt, "endedAt");
    }
}
