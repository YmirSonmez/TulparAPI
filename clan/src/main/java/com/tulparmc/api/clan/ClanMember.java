package com.tulparmc.api.clan;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

/**
 * A player's place in a clan, as it was when you asked for it.
 *
 * @param clanId   the clan's id ({@link Clan#id()})
 * @param playerId the player
 * @param role     their role
 * @param joinedAt when they joined
 */
public record ClanMember(long clanId, UUID playerId, ClanRole role, Instant joinedAt) {

    public ClanMember {
        Objects.requireNonNull(playerId, "playerId");
        Objects.requireNonNull(role, "role");
        Objects.requireNonNull(joinedAt, "joinedAt");
    }
}
