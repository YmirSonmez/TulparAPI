package com.tulparmc.api.envoys;

import java.util.Objects;

/**
 * A prize a crate granted when it was opened.
 *
 * @param id          the prize's id in the tier's configuration
 * @param displayName the prize's display name as the configuration writes it
 */
public record EnvoyPrize(String id, String displayName) {

    public EnvoyPrize {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(displayName, "displayName");
    }
}
