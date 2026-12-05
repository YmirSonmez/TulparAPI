package com.tulparmc.api.essentials;

import java.util.Objects;

/**
 * A kit, as the server lists it.
 *
 * @param id          the kit's id, the name used in {@code /kit <id>}
 * @param displayName the name shown to players, as configured (MiniMessage, server's default language); empty when none
 * @param category    the menu category the kit is listed under; empty when none
 */
public record KitInfo(String id, String displayName, String category) {

    public KitInfo {
        Objects.requireNonNull(id, "id");
        displayName = displayName == null ? "" : displayName;
        category = category == null ? "" : category;
    }
}
