package com.tulparmc.api.delivery;

import java.time.Instant;
import java.util.Objects;

/**
 * The running delivery season, as it was when you asked for it.
 *
 * @param number    the season's number, counted from the first one
 * @param profileId the id of the profile the season runs (its file name under {@code profiles/})
 * @param name      the profile's name as players read it, in the server's language
 * @param startedAt when the season started
 * @param endsAt    when the season ends
 */
public record DeliverySeason(int number, String profileId, String name, Instant startedAt, Instant endsAt) {

    public DeliverySeason {
        Objects.requireNonNull(profileId, "profileId");
        Objects.requireNonNull(name, "name");
        Objects.requireNonNull(startedAt, "startedAt");
        Objects.requireNonNull(endsAt, "endsAt");
    }
}
