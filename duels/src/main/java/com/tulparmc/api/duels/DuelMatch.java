package com.tulparmc.api.duels;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * A match as it was when you asked for it.
 *
 * @param id       the match's id; unique for the match's life
 * @param mode     the mode id ({@code classic}, {@code sumo} ...)
 * @param kitId    the server kit's id; null when the players fight with their own inventory
 * @param ranked   whether the players asked for a ranked match (the rating moves only when the mode counts it)
 * @param started  whether the fight has begun (false during the countdown)
 * @param players  every player in the match, teammates and opponents alike
 */
public record DuelMatch(UUID id, String mode, String kitId, boolean ranked, boolean started, List<UUID> players) {

    public DuelMatch {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(mode, "mode");
        players = List.copyOf(players);
    }

    /** The server kit's id; empty when the players fight with their own inventory. */
    public Optional<String> kit() {
        return Optional.ofNullable(kitId);
    }
}
