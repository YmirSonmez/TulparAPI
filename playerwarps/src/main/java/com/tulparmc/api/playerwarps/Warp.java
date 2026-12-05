package com.tulparmc.api.playerwarps;

import org.bukkit.Bukkit;
import org.bukkit.Location;

import java.math.BigDecimal;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * A player warp, as it was when you asked for it.
 *
 * <p>The place is stored as a world name and coordinates, so it can be read even while the world is not loaded;
 * {@link #location()} is empty in that case.
 *
 * @param name        the warp's name, lowercase and unique on the server
 * @param owner       the player who owns the warp
 * @param world       the name of the world the warp is in
 * @param x           the x coordinate of the spot visitors arrive at
 * @param y           the y coordinate of that spot
 * @param z           the z coordinate of that spot
 * @param yaw         the direction visitors face on arrival, in degrees
 * @param pitch       the vertical look direction visitors have on arrival, in degrees
 * @param entryFee    what one visit costs a visitor; zero when visits are free
 * @param locked      whether the owner locked the warp: only the owner and staff may visit it
 * @param closed      whether the warp is closed because its claim changed; visits are refused until its owner reopens it
 * @param category    the id of the warp's category as the server defines it; empty when there is none
 * @param description the owner's short description; empty when there is none
 */
public record Warp(String name, UUID owner, String world, double x, double y, double z, float yaw, float pitch,
                   BigDecimal entryFee, boolean locked, boolean closed, String category, String description) {

    public Warp {
        Objects.requireNonNull(name, "name");
        Objects.requireNonNull(owner, "owner");
        Objects.requireNonNull(world, "world");
        Objects.requireNonNull(entryFee, "entryFee");
        category = category == null ? "" : category;
        description = description == null ? "" : description;
    }

    /** The spot visitors arrive at; empty when the world is not loaded right now. */
    public Optional<Location> location() {
        return Optional.ofNullable(Bukkit.getWorld(world)).map(bukkitWorld -> new Location(bukkitWorld, x, y, z, yaw, pitch));
    }
}
