package com.tulparmc.api.spawner;

import org.bukkit.entity.EntityType;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/**
 * A spawner block, as it was when you asked for it.
 *
 * <p>The stack holds the spawners that are working now. Spawners that wait for the owner (after the block was switched
 * to a single type) are not in it, and so are not in {@link #size()}.
 *
 * @param world the name of the block's world
 * @param x     the block's x coordinate
 * @param y     the block's y coordinate
 * @param z     the block's z coordinate
 * @param owner the player who placed the block
 * @param stack the working spawners, by entity type, in the order they were added; never empty
 */
public record Spawner(String world, int x, int y, int z, UUID owner, Map<EntityType, Integer> stack) {

    public Spawner {
        Objects.requireNonNull(world, "world");
        Objects.requireNonNull(owner, "owner");
        Objects.requireNonNull(stack, "stack");
        stack = Collections.unmodifiableMap(new LinkedHashMap<>(stack));
    }

    /** How many spawners the block holds, counting every type. */
    public int size() {
        return stack.values().stream().mapToInt(Integer::intValue).sum();
    }
}
