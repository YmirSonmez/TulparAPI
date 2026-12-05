package com.tulparmc.api.games;

import com.tulparmc.api.TulparApi;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * TulparGames: chat and objective rounds that everyone may join, math rounds, and the wagered 1v1 duels (coinflip, dice
 * duel). Games are identified by their id, such as {@code trivia}, {@code hunt}, {@code coinflip} or {@code diceduel}.
 *
 * <p>Round games are open to everyone on the server, so no player is "in" one: {@link #activeRound()} says which one is
 * running. A player is in a game while they are in a wagered duel ({@link #gameOf(UUID)}). Changes are announced by the
 * events in {@link com.tulparmc.api.games.event}.
 *
 * <p>Every method reads TulparGames' memory, never the database, so it is cheap and can be called from any thread.
 *
 * <pre>{@code
 * GamesApi.find().filter(games -> games.isInGame(player.getUniqueId()))
 *         .ifPresent(games -> player.sendMessage("You are in a duel right now."));
 * }</pre>
 *
 * Available while TulparGames is enabled.
 */
public interface GamesApi {

    /** The API, or empty when TulparGames is not enabled. */
    static Optional<GamesApi> find() {
        return TulparApi.find(GamesApi.class);
    }

    /**
     * The API.
     *
     * @throws com.tulparmc.api.ApiUnavailableException when TulparGames is not enabled
     */
    static GamesApi get() {
        return TulparApi.get(GamesApi.class);
    }

    /**
     * The ids of the games that are switched on right now: a round game whose type is enabled in its module, and a duel
     * or slot game whose module is enabled. A game is listed even while it is not running.
     */
    List<String> availableGames();

    /** Whether the game with this id is in {@link #availableGames()}. */
    boolean isAvailable(String gameId);

    /** The round game running right now; empty when no round is running. */
    Optional<ActiveRound> activeRound();

    /** The wagered duel the player is in (its game id), from the moment it is accepted until its result; empty otherwise. */
    Optional<String> gameOf(UUID playerId);

    /** Whether the player is in a wagered duel right now: the same as {@code gameOf(playerId).isPresent()}. */
    boolean isInGame(UUID playerId);
}
