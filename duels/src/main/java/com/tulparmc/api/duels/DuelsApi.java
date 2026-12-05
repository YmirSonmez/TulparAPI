package com.tulparmc.api.duels;

import com.tulparmc.api.TulparApi;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * TulparDuels: the matches players fight in (from the moment their arena is prepared until they are home again), their
 * statistics per mode and their ELO ratings.
 *
 * <p>Every method reads TulparDuels' memory, never the database, so it is cheap and can be called from any thread
 * (placeholders, scoreboards, combat listeners). Matches are answered while TulparDuels' {@code match} module is
 * enabled; statistics and ratings also need its {@code stats} module. A player's statistics are loaded when they join
 * and dropped again some time after they leave, so an offline player may get an empty answer. Matches start and end
 * are announced by the events in {@link com.tulparmc.api.duels.event}.
 *
 * <pre>{@code
 * DuelsApi.find().flatMap(duels -> duels.matchOf(player.getUniqueId()))
 *         .ifPresent(match -> player.sendMessage("You are in a " + match.mode() + " duel"));
 * }</pre>
 */
public interface DuelsApi {

    /** The API, or empty when TulparDuels (or its match module) is not enabled. */
    static Optional<DuelsApi> find() {
        return TulparApi.find(DuelsApi.class);
    }

    /**
     * The API.
     *
     * @throws com.tulparmc.api.ApiUnavailableException when TulparDuels (or its match module) is not enabled
     */
    static DuelsApi get() {
        return TulparApi.get(DuelsApi.class);
    }

    // ==================== Matches ====================

    /**
     * The match {@code playerId} is in: from the moment its arena is prepared (queued players are not in a match yet),
     * through the countdown, until the players are given their own things back. Empty when they are in none.
     */
    Optional<DuelMatch> matchOf(UUID playerId);

    /** Whether {@code playerId} is in a match right now: the same as {@code matchOf(playerId).isPresent()}. */
    boolean isInDuel(UUID playerId);

    /** Every match in progress, in no particular order. */
    List<DuelMatch> matches();

    // ==================== Modes ====================

    /** The ids of the modes players can fight in, in the order the menus list them. */
    List<String> modes();

    // ==================== Statistics ====================

    /**
     * The player's totals in one mode over every match played to an outcome (ranked or not). Empty when their
     * statistics are not in memory; all zeros for a mode they have never played.
     *
     * @param mode the mode id, as {@link #modes()} lists it
     */
    Optional<DuelStats> stats(UUID playerId, String mode);

    /**
     * The player's ELO rating in one mode. Empty when their statistics are not in memory or they have no ranked fight in
     * that mode yet.
     *
     * @param mode the mode id, as {@link #modes()} lists it
     */
    Optional<DuelRating> rating(UUID playerId, String mode);
}
