package com.tulparmc.api.pvpseason;

import com.tulparmc.api.TulparApi;

import java.util.List;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * TulparPvpSeason: the current points season, players' season stats, the leaderboard, past champions and the
 * automatic season events.
 *
 * <p>Most methods read TulparPvpSeason's memory, so they are cheap. The exceptions are marked in their javadoc:
 * {@link #stats(UUID)} and {@link #runningEvent()} must be called on the server thread, {@link #storedStats(UUID)}
 * reads the database. Changes are announced by the events in {@link com.tulparmc.api.pvpseason.event}.
 *
 * <pre>{@code
 * PvpSeasonApi.find().flatMap(pvp -> pvp.stats(player.getUniqueId()))
 *         .ifPresent(stats -> player.sendMessage("Points: " + stats.points()));
 * }</pre>
 *
 * Available while TulparPvpSeason's season module is enabled.
 */
public interface PvpSeasonApi {

    /** The API, or empty when TulparPvpSeason is not enabled. */
    static Optional<PvpSeasonApi> find() {
        return TulparApi.find(PvpSeasonApi.class);
    }

    /**
     * The API.
     *
     * @throws com.tulparmc.api.ApiUnavailableException when TulparPvpSeason is not enabled
     */
    static PvpSeasonApi get() {
        return TulparApi.get(PvpSeasonApi.class);
    }

    // ==================== Season ====================

    /**
     * The current season: its number, name and whether points count right now. Before the first season has ever
     * started, the number is 0 and the season is not active. Any thread.
     */
    Season season();

    /**
     * The current season's totals of a player who is online on this server, from memory. Empty when the player is
     * offline or their stored totals have not arrived yet. Must be called on the server thread.
     */
    Optional<PlayerStats> stats(UUID playerId);

    /**
     * The current season's stored totals of any player, read from the database. Completes on a database thread: hop
     * back to the server thread before using Bukkit. Empty when the player has no points this season.
     */
    CompletableFuture<Optional<PlayerStats>> storedStats(UUID playerId);

    /**
     * The players with the most points, kills or best streak in the current season, as of the last leaderboard
     * refresh (a few seconds old at most). Any thread.
     */
    List<LeaderboardEntry> leaderboard(LeaderboardSort sort);

    /**
     * The player's place on the points leaderboard, 1 being the first, as of the last refresh. Empty when the player is
     * not on the list. Any thread.
     */
    OptionalInt pointsRank(UUID playerId);

    /**
     * The player's prestige: how many times they have prestiged in the pit, which is kept across seasons. Empty when
     * their pit profile is not loaded (they are offline). Any thread.
     */
    OptionalInt prestige(UUID playerId);

    /** The winners of past seasons, newest first. Any thread. */
    List<Champion> champions();

    // ==================== Events ====================

    /**
     * The automatic season event running right now, if any. Must be called on the server thread.
     */
    Optional<PvpEventType> runningEvent();
}
