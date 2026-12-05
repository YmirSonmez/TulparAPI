package com.tulparmc.api.spawner.event;

import com.tulparmc.api.spawner.Spawner;
import org.bukkit.entity.EntityType;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/**
 * A player broke a spawner block, or took spawners out of it (a plain break takes one). The change is saved when this
 * is fired. {@link #spawner()} is the block as it was before the break; {@link #blockRemoved()} tells whether the
 * block itself is gone.
 *
 * <p>Fired on the server thread (region thread on Folia), never asynchronously. Not cancellable: the drops are already
 * decided and the block already changed.
 */
public final class SpawnerBreakEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    private final Spawner spawner;
    private final UUID actorId;
    private final Map<EntityType, Integer> drops;
    private final boolean blockRemoved;

    /**
     * @param spawner      the block before the break
     * @param actorId      the player who broke it
     * @param drops        the spawners handed back to the player, by type
     * @param blockRemoved whether the block itself is gone afterwards
     */
    public SpawnerBreakEvent(Spawner spawner, UUID actorId, Map<EntityType, Integer> drops, boolean blockRemoved) {
        super(false);
        this.spawner = spawner;
        this.actorId = actorId;
        this.drops = Collections.unmodifiableMap(new LinkedHashMap<>(Objects.requireNonNull(drops, "drops")));
        this.blockRemoved = blockRemoved;
    }

    /** The block as it was before the break. */
    public Spawner spawner() {
        return spawner;
    }

    /** The player who broke it. */
    public UUID actorId() {
        return actorId;
    }

    /** The spawners handed back to the player, by type; empty when a spawner was lost to the drop chance. */
    public Map<EntityType, Integer> drops() {
        return drops;
    }

    /** Whether the block itself is gone now (the last spawner came out, or a shift break took them all). */
    public boolean blockRemoved() {
        return blockRemoved;
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
