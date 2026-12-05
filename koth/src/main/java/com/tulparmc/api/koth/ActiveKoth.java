package com.tulparmc.api.koth;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * A running koth as it was when you asked for it.
 *
 * @param id                 the koth's id, as configured
 * @param name               the koth's display name
 * @param mode               how the koth is won
 * @param leaderId           the player holding the zone (capture mode) or leading the score (score mode); null when
 *                           nobody does
 * @param progress           capture mode: the seconds the leader has held the zone so far; score mode: the leader's score
 * @param secondsLeft        the seconds until the time limit runs out; -1 when the koth has no time limit
 * @param captureSecondsLeft capture mode: the seconds the leader still has to hold the zone; -1 in score mode
 * @param players            the players inside the koth's arena
 * @param contested          whether two or more players are in the zone at once, so nobody can capture it
 */
public record ActiveKoth(String id, String name, KothMode mode, UUID leaderId, int progress, int secondsLeft,
                         int captureSecondsLeft, int players, boolean contested) {

    public ActiveKoth {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(name, "name");
        Objects.requireNonNull(mode, "mode");
    }

    /** The player holding the zone or leading the score; empty when nobody does. */
    public Optional<UUID> leader() {
        return Optional.ofNullable(leaderId);
    }
}
