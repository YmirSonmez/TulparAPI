package com.tulparmc.api.delivery;

import com.tulparmc.api.TulparApi;

import java.time.Instant;
import java.util.List;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.Optional;
import java.util.UUID;

/**
 * TulparDelivery: delivery seasons. Players hand in items of the season's categories for points; the points make the
 * rankings of each category and the personal tiers.
 *
 * <p>Every method reads TulparDelivery's memory, never the database, so it is cheap and can be called from any thread.
 * Points and tiers are known for online players only (the ones TulparDelivery has loaded): offline players give empty
 * answers. Deliveries are announced by {@link com.tulparmc.api.delivery.event.ItemsDeliveredEvent}.
 *
 * <pre>{@code
 * DeliveryApi.find().ifPresent(delivery -> delivery.currentSeason().ifPresent(season ->
 *         player.sendMessage("Season " + season.number() + ": " + season.name())));
 * }</pre>
 *
 * Available while TulparDelivery is enabled.
 */
public interface DeliveryApi {

    /** The id of the overall ranking (every category's points added up), where a category id is asked for. */
    String OVERALL = "overall";

    /** The API, or empty when TulparDelivery is not enabled. */
    static Optional<DeliveryApi> find() {
        return TulparApi.find(DeliveryApi.class);
    }

    /**
     * The API.
     *
     * @throws com.tulparmc.api.ApiUnavailableException when TulparDelivery is not enabled
     */
    static DeliveryApi get() {
        return TulparApi.get(DeliveryApi.class);
    }

    /** Whether a season runs, the server is between two seasons, or none has started yet. */
    DeliveryPhase phase();

    /** The running season; empty during a break and before the first season. */
    Optional<DeliverySeason> currentSeason();

    /** When the next season starts, while the server is between two seasons; empty otherwise. */
    Optional<Instant> nextSeasonStart();

    /** The categories of the running season, in the order of its profile. Empty when no season runs. */
    List<DeliveryCategory> categories();

    /**
     * {@code playerId}'s points in a category of the running season ({@link #OVERALL} for all of them added up). Empty
     * when the player is not online, the category does not exist or no season runs.
     */
    OptionalDouble points(UUID playerId, String categoryId);

    /**
     * The number of the highest tier {@code playerId} has reached in a category: {@code 0} when none, {@code 1} for the
     * first one, and so on. Empty when the player is not online, the category does not exist (the overall ranking has
     * no tiers) or no season runs.
     */
    OptionalInt tier(UUID playerId, String categoryId);

    /**
     * The places of a category's ranking in the running season, best first (the top of the ranking, refreshed about
     * every few seconds). Empty when no season runs or there is no such category.
     */
    List<DeliveryStanding> leaderboard(String categoryId);

    /**
     * {@code playerId}'s place in a category's ranking; empty when they have no points in it or no season runs. Works for
     * offline players too, from the last refresh of the ranking.
     */
    OptionalInt rank(UUID playerId, String categoryId);
}
