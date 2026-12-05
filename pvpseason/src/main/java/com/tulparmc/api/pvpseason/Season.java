package com.tulparmc.api.pvpseason;

import java.time.Instant;
import java.util.Objects;

/**
 * A season, as it was when you asked for it.
 *
 * @param number    the season's number, counted from 1; 0 before the first season has started
 * @param name      the season's display name; empty before the first season
 * @param active    whether the season is running, so points count
 * @param startedAt when the season started; {@link Instant#EPOCH} before the first season
 * @param endsAt    when the season ends; {@link Instant#EPOCH} when it has no end date
 */
public record Season(int number, String name, boolean active, Instant startedAt, Instant endsAt) {

    public Season {
        Objects.requireNonNull(name, "name");
        Objects.requireNonNull(startedAt, "startedAt");
        Objects.requireNonNull(endsAt, "endsAt");
    }
}
