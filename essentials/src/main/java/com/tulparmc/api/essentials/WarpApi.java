package com.tulparmc.api.essentials;

import java.util.List;
import java.util.Optional;

/**
 * Server warps: the places players reach with {@code /warp} (set by staff with {@code /setwarp}). Available while the
 * {@code warps} module is enabled.
 *
 * <p>Hidden warps are included (see {@link Warp#hidden()}); a warp in a world that is not loaded is left out.
 */
public interface WarpApi {

    /**
     * Every warp.
     *
     * @return the warps, sorted by id; empty when the module is off
     */
    List<Warp> warps();

    /**
     * One warp.
     *
     * @param id the warp's id, as in {@code /warp <id>}
     * @return the warp, or empty when there is no such warp
     */
    Optional<Warp> warp(String id);
}
