package com.tulparmc.api.clan;

import com.tulparmc.api.TulparApi;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * TulparClan: clans, their members and roles, alliances and the clan bank.
 *
 * <p>Every method here reads TulparClan's memory, never the database, so it is cheap and can be called from any
 * thread (placeholders, scoreboards, tab lists, combat listeners). Changes are announced by the events in
 * {@link com.tulparmc.api.clan.event}.
 *
 * <pre>{@code
 * ClanApi.find().flatMap(clans -> clans.clanOf(player.getUniqueId()))
 *         .ifPresent(clan -> player.sendMessage("Your clan: " + clan.name()));
 * }</pre>
 *
 * Available while TulparClan's {@code clan-core} module is enabled.
 */
public interface ClanApi {

    /** The API, or empty when TulparClan (or its clan-core module) is not enabled. */
    static Optional<ClanApi> find() {
        return TulparApi.find(ClanApi.class);
    }

    /**
     * The API.
     *
     * @throws com.tulparmc.api.ApiUnavailableException when TulparClan (or its clan-core module) is not enabled
     */
    static ClanApi get() {
        return TulparApi.get(ClanApi.class);
    }

    // ==================== Clans ====================

    /** The clan with this id. */
    Optional<Clan> clan(long clanId);

    /**
     * The clan whose name or tag is {@code reference} (case-insensitive), or whose {@link Clan#publicId()} it is: what
     * a player types in a command.
     */
    Optional<Clan> clan(String reference);

    /** Every clan on the server. */
    List<Clan> clans();

    // ==================== Members ====================

    /** The clan {@code playerId} is in. */
    Optional<Clan> clanOf(UUID playerId);

    /** {@code playerId}'s place in their clan: which clan, their role, since when. Empty when they are in no clan. */
    Optional<ClanMember> member(UUID playerId);

    /** Every member of the clan, leader first; empty when there is no such clan. */
    List<ClanMember> members(long clanId);

    /** Whether both players are in the same clan. */
    boolean sameClan(UUID firstPlayerId, UUID secondPlayerId);

    // ==================== Relations ====================

    /**
     * Whether the two clans are allies. Always false when TulparClan's {@code clan-relations} module is off, and for a
     * clan and itself.
     */
    boolean areAllies(long firstClanId, long secondClanId);

    /**
     * Whether the two players are in the same clan or in allied clans: the usual "do not hurt them" check for a
     * combat plugin.
     */
    boolean areFriendly(UUID firstPlayerId, UUID secondPlayerId);

    // ==================== Bank ====================

    /**
     * The clan bank's balance; empty when there is no such clan or TulparClan's {@code clan-bank} module is off. The
     * value is TulparClan's view, which reaches the database within its flush interval.
     */
    Optional<BigDecimal> bankBalance(long clanId);

    // ==================== War ====================

    /** Whether {@code playerId} is fighting in a clan war match right now. False when the {@code clan-war} module is off. */
    boolean isInWarMatch(UUID playerId);
}
