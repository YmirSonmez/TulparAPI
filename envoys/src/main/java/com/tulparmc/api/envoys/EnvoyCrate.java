package com.tulparmc.api.envoys;

import org.bukkit.Location;

import java.util.Objects;

/**
 * A crate of the running event, as it was when you asked for it. A crate is drawn with packets, so {@link #location()}
 * is the spot it stands on, not a block of the world.
 *
 * @param location the spot the crate stands on
 * @param tier     the id of the crate's tier in the configuration; empty when the tier was removed by a reload
 * @param landed   whether the crate has landed, so it can be opened (a falling crate cannot)
 */
public record EnvoyCrate(Location location, String tier, boolean landed) {

    public EnvoyCrate {
        Objects.requireNonNull(location, "location");
        Objects.requireNonNull(tier, "tier");
    }
}
