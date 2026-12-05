package com.tulparmc.api.moderation;

import java.time.Instant;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * A freeze on a player, as it was when you asked for it.
 *
 * @param playerId  the frozen player
 * @param playerName the player's name when they were frozen
 * @param staffId   the staff member who froze them; empty when the server or the console did it
 * @param staffName who froze them; {@code "CONSOLE"} when no staff member did
 * @param reason    the reason; {@code ""} when none
 * @param category  the freeze's category, such as {@code default}
 * @param frozenAt  when they were frozen
 * @param expiresAt when the freeze runs out; empty for a freeze without an end
 */
public record Freeze(UUID playerId, String playerName, Optional<UUID> staffId, String staffName, String reason,
                     String category, Instant frozenAt, Optional<Instant> expiresAt) {

    public Freeze {
        Objects.requireNonNull(playerId, "playerId");
        Objects.requireNonNull(playerName, "playerName");
        Objects.requireNonNull(staffId, "staffId");
        Objects.requireNonNull(staffName, "staffName");
        Objects.requireNonNull(reason, "reason");
        Objects.requireNonNull(category, "category");
        Objects.requireNonNull(frozenAt, "frozenAt");
        Objects.requireNonNull(expiresAt, "expiresAt");
    }
}
