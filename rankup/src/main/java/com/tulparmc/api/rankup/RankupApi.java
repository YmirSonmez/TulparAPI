package com.tulparmc.api.rankup;

import com.tulparmc.api.TulparApi;
import org.bukkit.entity.Player;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * TulparRankup: the rank ladder (the groups of its LuckPerms track, in track order), a player's current and next rank
 * with what the next one costs, and the rankup itself.
 *
 * <p>The reads ({@link #currentRank}, {@link #nextRank}, {@link #ladder}, {@link #rank}) use LuckPerms' cache and the
 * configured ladder: cheap, callable from any thread. {@link #rankup(Player)} runs the whole rankup (requirements,
 * payment, promotion, rewards) and must be called on the server thread, like any action on a player. Every successful
 * rankup fires {@link com.tulparmc.api.rankup.event.RankupEvent}.
 *
 * <pre>{@code
 * RankupApi.find().flatMap(ranks -> ranks.nextRank(player.getUniqueId()))
 *         .ifPresent(next -> player.sendMessage("Next rank: " + next.displayName()));
 * }</pre>
 *
 * Available while TulparRankup's {@code rankup-core} module is enabled. That module needs LuckPerms; without it the
 * API is not registered.
 */
public interface RankupApi {

    /** The API, or empty when TulparRankup (or its rankup-core module) is not enabled. */
    static Optional<RankupApi> find() {
        return TulparApi.find(RankupApi.class);
    }

    /**
     * The API.
     *
     * @throws com.tulparmc.api.ApiUnavailableException when TulparRankup (or its rankup-core module) is not enabled
     */
    static RankupApi get() {
        return TulparApi.get(RankupApi.class);
    }

    /**
     * The highest ladder rank the player is directly assigned in LuckPerms. Empty when they hold none yet, or when
     * LuckPerms has not loaded them (an offline player who is not in LuckPerms' cache).
     */
    Optional<Rank> currentRank(UUID playerId);

    /**
     * The rank the player can attempt next, with its requirements. Empty when they are at the top of the ladder, when
     * the player is offline, or when they are an operator (the rankup ignores operators).
     */
    Optional<Rank> nextRank(UUID playerId);

    /** Every rank on the ladder, lowest first. Ranks whose LuckPerms group has no configured rank are left out. */
    List<Rank> ladder();

    /** The ladder rank whose LuckPerms group is {@code groupName} (case-insensitive). */
    Optional<Rank> rank(String groupName);

    /**
     * Runs a rankup for an online player: checks every requirement of their next rank, takes the payment, promotes them
     * and grants the rank's rewards. A failed step gives back what was already taken. Call it on the server thread.
     *
     * @return what happened; {@link RankupResult#SUCCESS} when the player was promoted
     */
    RankupResult rankup(Player player);
}
