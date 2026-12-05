package com.tulparmc.api.moderation;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

/**
 * A vanished player's session, as it was when you asked for it.
 *
 * @param playerId   the vanished player
 * @param playerName the player's name
 * @param level      the vanish level they chose, as named in the vanish configuration
 * @param since      when they vanished
 */
public record Vanish(UUID playerId, String playerName, String level, Instant since) {

    public Vanish {
        Objects.requireNonNull(playerId, "playerId");
        Objects.requireNonNull(playerName, "playerName");
        Objects.requireNonNull(level, "level");
        Objects.requireNonNull(since, "since");
    }
}
