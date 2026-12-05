package com.tulparmc.api.fishing;

import org.bukkit.Material;

import java.util.Objects;

/**
 * A fish that can be caught, as it is configured.
 *
 * @param id        the fish's id in fish.yml
 * @param name      the name as players read it, without colour tags; in the server's language
 * @param rarityId  the id of its rarity ({@link FishRarity#id()}); may name a rarity the server does not define
 * @param material  the item the fish is caught as
 * @param area      the liquid it is caught in
 * @param minLength the shortest length it can have, in centimetres
 * @param maxLength the longest length it can have, in centimetres; never below {@code minLength}
 */
public record FishType(String id, String name, String rarityId, Material material, FishingArea area, double minLength,
                       double maxLength) {

    public FishType {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(name, "name");
        Objects.requireNonNull(rarityId, "rarityId");
        Objects.requireNonNull(material, "material");
        Objects.requireNonNull(area, "area");
        if (maxLength < minLength) {
            maxLength = minLength;
        }
    }
}
