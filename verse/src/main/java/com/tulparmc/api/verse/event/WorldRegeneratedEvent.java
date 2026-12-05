package com.tulparmc.api.verse.event;

import org.bukkit.World;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;

/**
 * A managed world was regenerated: it is new, its file records {@link #seed()}, and its settings are applied again. Fired
 * for every regeneration, from the API and from {@code /verse regenerate}.
 *
 * <p>Fired on the server thread.
 */
public final class WorldRegeneratedEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    private final World world;
    private final long seed;

    public WorldRegeneratedEvent(World world, long seed) {
        super(false);
        this.world = Objects.requireNonNull(world, "world");
        this.seed = seed;
    }

    /** The regenerated world, already loaded. */
    public World world() {
        return world;
    }

    /** The new world's seed. */
    public long seed() {
        return seed;
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
