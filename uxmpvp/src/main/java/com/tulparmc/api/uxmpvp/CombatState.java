package com.tulparmc.api.uxmpvp;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * A player's running combat tag, as it was when you asked for it.
 *
 * @param playerId        the tagged player
 * @param lastAttackerId  who hit them last; null when unknown
 * @param remainingMillis how long until the tag ends if nobody hits again (never negative)
 * @param durationSeconds the tag's length in seconds
 * @param damageGiven     damage the player dealt during this tag
 * @param damageTaken     damage the player took during this tag
 */
public record CombatState(UUID playerId, UUID lastAttackerId, long remainingMillis, int durationSeconds,
                          double damageGiven, double damageTaken) {

    public CombatState {
        Objects.requireNonNull(playerId, "playerId");
    }

    /** Who hit the player last; empty when unknown. */
    public Optional<UUID> lastAttacker() {
        return Optional.ofNullable(lastAttackerId);
    }
}
