package com.tulparmc.api.rankup;

import java.util.List;
import java.util.Objects;

/**
 * A rank on the ladder, as it was when you asked for it.
 *
 * @param groupName    the LuckPerms group this rank is (its identity), e.g. {@code miner}
 * @param displayName  the name shown to players, in the server's configured source language; the group name when none is set
 * @param position     the place on the ladder, {@code 0} for the lowest rank
 * @param requirements what the player must have to rank up to this rank; an empty list when it is free
 */
public record Rank(String groupName, String displayName, int position, List<RankRequirement> requirements) {

    public Rank {
        Objects.requireNonNull(groupName, "groupName");
        Objects.requireNonNull(displayName, "displayName");
        requirements = List.copyOf(Objects.requireNonNull(requirements, "requirements"));
    }
}
