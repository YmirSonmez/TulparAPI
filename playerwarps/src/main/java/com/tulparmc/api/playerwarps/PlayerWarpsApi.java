package com.tulparmc.api.playerwarps;

import com.tulparmc.api.TulparApi;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * TulparPlayerWarps: player warps, the places players open for others to visit (in their own claim), with their
 * owner, entry fee, category, visits and stars.
 *
 * <p>Every method here reads TulparPlayerWarps' memory, never the database, so it is cheap and can be called from any
 * thread. Creating, deleting and visiting a warp is announced by the events in {@link com.tulparmc.api.playerwarps.event}.
 *
 * <pre>{@code
 * PlayerWarpsApi.find()
 *         .flatMap(warps -> warps.warp("spawn-market"))
 *         .ifPresent(warp -> player.sendMessage("Owned by " + warp.owner()));
 * }</pre>
 *
 * Available while TulparPlayerWarps' {@code PlayerWarps} module is enabled.
 */
public interface PlayerWarpsApi {

    /** The API, or empty when TulparPlayerWarps (or its module) is not enabled. */
    static Optional<PlayerWarpsApi> find() {
        return TulparApi.find(PlayerWarpsApi.class);
    }

    /**
     * The API.
     *
     * @throws com.tulparmc.api.ApiUnavailableException when TulparPlayerWarps (or its module) is not enabled
     */
    static PlayerWarpsApi get() {
        return TulparApi.get(PlayerWarpsApi.class);
    }

    /** The warp with this name (case-insensitive); empty when there is no such warp. */
    Optional<Warp> warp(String name);

    /** Every warp on the server, open and closed, locked and unlocked. */
    List<Warp> warps();

    /** Every warp {@code owner} owns. */
    List<Warp> warpsOf(UUID owner);

    /** Every warp in the category {@code category} (the id the server defines); the category is matched exactly. */
    List<Warp> warpsIn(String category);

    /** The visits and stars of the warp; empty when there is no such warp. */
    Optional<WarpStats> stats(String name);
}
