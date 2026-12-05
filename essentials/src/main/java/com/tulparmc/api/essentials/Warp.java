package com.tulparmc.api.essentials;

import org.bukkit.Location;

import java.util.Objects;

/**
 * A server warp, as it was when you asked for it.
 *
 * @param id          the warp's id, the name used in {@code /warp <id>}
 * @param displayName the name shown to players, as configured: MiniMessage text in the server's default language, not
 *                    translated for each player
 * @param category    the menu category the warp is listed under; empty when none
 * @param location    where the warp takes players; a new copy each time
 * @param hidden      whether the warp is left out of the warp menu and tab completion (it still works by name)
 */
public record Warp(String id, String displayName, String category, Location location, boolean hidden) {

    public Warp {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(displayName, "displayName");
        Objects.requireNonNull(location, "location");
        category = category == null ? "" : category;
    }
}
