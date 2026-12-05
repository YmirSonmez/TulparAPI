package com.tulparmc.api.farmer;

import java.util.Objects;
import java.util.UUID;

/**
 * A farmer, as it was when you asked for it.
 *
 * @param id      the farmer's id; stable for its whole life
 * @param owner   the player who owns it
 * @param world   the name of the world its claim is in
 * @param minX    the claim's smallest x coordinate
 * @param minY    the claim's smallest y coordinate
 * @param minZ    the claim's smallest z coordinate
 * @param maxX    the claim's largest x coordinate
 * @param maxY    the claim's largest y coordinate
 * @param maxZ    the claim's largest z coordinate
 * @param enabled whether it collects; false once its claim was deleted (its owner can still take it back)
 */
public record FarmerInfo(UUID id, UUID owner, String world, int minX, int minY, int minZ, int maxX, int maxY, int maxZ,
                         boolean enabled) {

    public FarmerInfo {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(owner, "owner");
        Objects.requireNonNull(world, "world");
    }
}
