package com.tulparmc.api.fishing;

import com.tulparmc.api.TulparApi;

import java.time.Instant;
import java.util.List;
import java.util.OptionalInt;
import java.util.Optional;
import java.util.UUID;

/**
 * TulparFishing: the fish that can be caught and their rarities, the rod levels players hold, and the scheduled
 * fishing tournaments with their standings.
 *
 * <p>Fish, rarity and tournament reads come from TulparFishing's memory, never the database, so they are cheap and can
 * be called from any thread. {@link #rodLevel(UUID)} reads the player's inventory, so call it from the thread that owns
 * that player (the server thread on Paper). Catches are announced by {@link com.tulparmc.api.fishing.event.FishCaughtEvent}.
 *
 * <pre>{@code
 * FishingApi.find().flatMap(fishing -> fishing.tournament())
 *         .ifPresent(tournament -> Bukkit.broadcastMessage("Fishing tournament: " + tournament.name()));
 * }</pre>
 *
 * Available while TulparFishing is enabled.
 */
public interface FishingApi {

    /** The API, or empty when TulparFishing is not enabled. */
    static Optional<FishingApi> find() {
        return TulparApi.find(FishingApi.class);
    }

    /**
     * The API.
     *
     * @throws com.tulparmc.api.ApiUnavailableException when TulparFishing is not enabled
     */
    static FishingApi get() {
        return TulparApi.get(FishingApi.class);
    }

    // ==================== Fish and rarities ====================

    /** Every fish that can be caught, in the order of fish.yml. */
    List<FishType> fish();

    /** The fish with this id (its key in fish.yml, such as {@code "levrek"}); empty when there is no such fish. */
    Optional<FishType> fish(String id);

    /** Every rarity, most common first. */
    List<FishRarity> rarities();

    /** The rarity with this id (such as {@code "legendary"}); empty when there is no such rarity. */
    Optional<FishRarity> rarity(String id);

    // ==================== Rods ====================

    /**
     * The level of the fishing rod {@code playerId} holds in the main hand, or else in the off hand. {@code 0} when they
     * hold no rod or a plain one. Empty when the player is not online.
     */
    OptionalInt rodLevel(UUID playerId);

    /** The highest rod level there is. */
    int maxRodLevel();

    // ==================== Tournaments ====================

    /** The tournament that is running now; empty when none is. */
    Optional<Tournament> tournament();

    /**
     * The standings of the running tournament, best first. Refreshed about once a second; empty when none is running or
     * nobody has scored yet.
     */
    List<TournamentStanding> tournamentStandings();

    /** {@code playerId}'s place in the running tournament; empty when they have no place (or none runs). */
    Optional<TournamentStanding> tournamentStanding(UUID playerId);

    /** The start of the next scheduled tournament; empty when no slot is scheduled. */
    Optional<Instant> nextTournament();
}
