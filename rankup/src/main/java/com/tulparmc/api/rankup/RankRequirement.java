package com.tulparmc.api.rankup;

import java.util.Objects;

/**
 * One requirement of a rank: what kind it is and how much of it is needed.
 *
 * @param type        what the requirement is about
 * @param amount      how much is needed: money for {@link RankRequirementType#CURRENCY}, items for
 *                    {@link RankRequirementType#ITEM}, the threshold for {@link RankRequirementType#PAPI_NUMERIC},
 *                    levels for {@link RankRequirementType#XP_LEVEL}
 * @param displayName the requirement's name in the server's source language; {@code ""} when none is set
 */
public record RankRequirement(RankRequirementType type, double amount, String displayName) {

    public RankRequirement {
        Objects.requireNonNull(type, "type");
        Objects.requireNonNull(displayName, "displayName");
    }
}
