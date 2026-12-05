package com.tulparmc.api.spawner.event;

import com.tulparmc.api.spawner.Spawner;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

/**
 * A player placed a new spawner block. It is saved and {@code SpawnerApi.at} already returns it.
 *
 * <p>Fired on the server thread (region thread on Folia), never asynchronously. Not cancellable: the block is already
 * stored when this is fired.
 */
public final class SpawnerPlaceEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    private final Spawner spawner;

    public SpawnerPlaceEvent(Spawner spawner) {
        super(false);
        this.spawner = spawner;
    }

    /** The new block: one spawner of the type the placed item held. */
    public Spawner spawner() {
        return spawner;
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
