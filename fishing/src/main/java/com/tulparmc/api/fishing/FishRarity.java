package com.tulparmc.api.fishing;

import java.util.Objects;

/**
 * A rarity tier fish belong to.
 *
 * @param id        the rarity's id in rarities.yml
 * @param name      the name as players read it, in the server's language
 * @param weight    its share in the draw, relative to the other rarities; a fish's own weight multiplies it
 * @param luckBonus how much each luck level of the rod raises its weight: the weight is multiplied by
 *                  {@code 1 + luckBonus} per level
 * @param announce  whether a catch of this rarity is announced to everyone online
 */
public record FishRarity(String id, String name, double weight, double luckBonus, boolean announce) {

    public FishRarity {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(name, "name");
    }
}
