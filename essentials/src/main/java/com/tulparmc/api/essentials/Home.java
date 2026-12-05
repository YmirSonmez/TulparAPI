package com.tulparmc.api.essentials;

import org.bukkit.Location;
import org.bukkit.Material;

import java.util.Objects;

/**
 * A player's home, as it was when you asked for it.
 *
 * @param name     the home's name, lower case ({@code "base"})
 * @param location where the home is; a new copy each time, so changing it moves nothing
 * @param icon     the item the home shows in the homes menu
 */
public record Home(String name, Location location, Material icon) {

    public Home {
        Objects.requireNonNull(name, "name");
        Objects.requireNonNull(location, "location");
        Objects.requireNonNull(icon, "icon");
    }
}
