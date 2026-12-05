package com.tulparmc.api.spawner.event;

import com.tulparmc.api.spawner.Spawner;
import org.bukkit.entity.EntityType;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * A player added spawners to an existing block (right-clicked it with spawners). The addition is saved and
 * {@code SpawnerApi.at} already shows it. The adder is not always the owner: a player with the bypass permission, or
 * a server that lets anyone stack, may add to someone else's block.
 *
 * <p>Fired on the server thread (region thread on Folia), never asynchronously. Not cancellable: the spawners are
 * already in the block.
 */
public final class SpawnerStackEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    private final Spawner spawner;
    private final EntityType type;
    private final int added;
    private final UUID actorId;

    /**
     * @param spawner the block after the addition
     * @param type    the type that was added
     * @param added   how many were added
     * @param actorId the player who added them
     */
    public SpawnerStackEvent(Spawner spawner, EntityType type, int added, UUID actorId) {
        super(false);
        this.spawner = spawner;
        this.type = type;
        this.added = added;
        this.actorId = actorId;
    }

    /** The block after the addition. */
    public Spawner spawner() {
        return spawner;
    }

    /** The type that was added. */
    public EntityType type() {
        return type;
    }

    /** How many were added. */
    public int added() {
        return added;
    }

    /** The player who added them. */
    public UUID actorId() {
        return actorId;
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
