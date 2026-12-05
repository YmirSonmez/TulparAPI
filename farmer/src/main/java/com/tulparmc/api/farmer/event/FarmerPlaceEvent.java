package com.tulparmc.api.farmer.event;

import com.tulparmc.api.farmer.FarmerInfo;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

/**
 * A player placed a farmer egg and a farmer now stands in a claim. It is saved and {@code FarmerApi.get} already
 * returns it.
 *
 * <p>Fired on the server thread (region thread on Folia), never asynchronously. Not cancellable.
 */
public final class FarmerPlaceEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    private final FarmerInfo farmer;

    public FarmerPlaceEvent(FarmerInfo farmer) {
        super(false);
        this.farmer = farmer;
    }

    /** The new farmer. */
    public FarmerInfo farmer() {
        return farmer;
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
