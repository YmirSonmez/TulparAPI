package com.tulparmc.api.fishing;

import java.time.Instant;
import java.util.Objects;

/**
 * A tournament that is running, as it was when you asked for it.
 *
 * @param number       the number of the tournament, counted from the first one ever started on this server
 * @param slotId       the id of the schedule slot that started it (an admin start uses the slot picked)
 * @param name         its name as players read it
 * @param kind         what it counts
 * @param targetFishId for {@link TournamentKind#RANDOM_CATCH}, the id of the fish that counts; empty otherwise
 * @param startedAt    when it started
 * @param endsAt       when it ends
 */
public record Tournament(int number, String slotId, String name, TournamentKind kind, String targetFishId, Instant startedAt,
                         Instant endsAt) {

    public Tournament {
        Objects.requireNonNull(slotId, "slotId");
        Objects.requireNonNull(name, "name");
        Objects.requireNonNull(kind, "kind");
        Objects.requireNonNull(startedAt, "startedAt");
        Objects.requireNonNull(endsAt, "endsAt");
        targetFishId = targetFishId == null ? "" : targetFishId;
    }
}
