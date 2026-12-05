package com.tulparmc.api.sky;

import com.tulparmc.api.TulparApi;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * TulparSky: the island tools of a skyblock server. Two of them are read here: the timed island fly (each player's
 * balance of flying time, who is flying right now, the server-wide free-fly window) and the island ad slots that
 * players rent to advertise their warp.
 *
 * <p>Every method reads TulparSky's memory, never the database, so it is cheap and can be called from any thread
 * (placeholders, scoreboards, a menu). Changes are announced by the events in {@link com.tulparmc.api.sky.event}.
 *
 * <pre>{@code
 * SkyApi.find().ifPresent(sky -> {
 *     long seconds = sky.flyTimeRemaining(player.getUniqueId());
 *     sky.activeAdSlots().forEach(slot -> player.sendMessage(slot.ownerName() + " advertises " + slot.warpName()));
 * });
 * }</pre>
 *
 * Available while TulparSky is enabled. The fly methods answer 0 or false while the {@code fly} module is off, and the
 * ad slot methods answer with an empty list while the {@code ad} module is off.
 */
public interface SkyApi {

    /** The API, or empty when TulparSky is not enabled. */
    static Optional<SkyApi> find() {
        return TulparApi.find(SkyApi.class);
    }

    /**
     * The API.
     *
     * @throws com.tulparmc.api.ApiUnavailableException when TulparSky is not enabled
     */
    static SkyApi get() {
        return TulparApi.get(SkyApi.class);
    }

    // ==================== Fly ====================

    /**
     * The seconds of timed fly {@code playerId} has left. This is the balance in memory: 0 when the player has none, and
     * also 0 for a player whose balance is not loaded (offline). A player with the unlimited-fly permission is never
     * charged, so this can be 0 for them while they fly.
     */
    long flyTimeRemaining(UUID playerId);

    /** Whether {@code playerId} is flying with the timed fly right now. */
    boolean isFlying(UUID playerId);

    /** Whether the server-wide free-fly window is open right now: everyone flies free of charge while it lasts. */
    boolean isGlobalFlyActive();

    /** The seconds left in the server-wide free-fly window; 0 when it is not open. */
    long globalFlyRemainingSeconds();

    // ==================== Ad slots ====================

    /** Every island ad slot that is rented right now, across all ad packages. */
    List<AdSlot> activeAdSlots();

    /**
     * The rented ad slots of one ad package, by the package's id as the server's {@code ad} module names it. Empty when
     * there is no such package or nothing is rented in it.
     *
     * @param packageId the ad package's id, such as {@code bronze}
     */
    List<AdSlot> activeAdSlots(String packageId);
}
