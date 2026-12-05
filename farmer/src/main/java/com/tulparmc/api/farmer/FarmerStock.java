package com.tulparmc.api.farmer;

import org.bukkit.Material;

import java.util.Objects;

/**
 * One product a farmer stores, as it was when you asked for it.
 *
 * @param material the product
 * @param amount   how many are stored
 * @param level    the product's level in this farmer (the level sets its capacity)
 * @param capacity the most that the level lets this farmer store
 */
public record FarmerStock(Material material, long amount, int level, int capacity) {

    public FarmerStock {
        Objects.requireNonNull(material, "material");
    }
}
