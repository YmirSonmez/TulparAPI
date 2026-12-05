package com.tulparmc.api.farmer.event;

import com.tulparmc.api.farmer.FarmerInfo;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * A farmer was taken back: by its owner with the egg, or by staff who deleted it. Its stored products and the egg were
 * handed to {@link #recipientId()}; what did not fit stayed in the farmer, so the farmer is removed only once it is
 * empty. It is already gone from {@code FarmerApi.get}.
 *
 * <p>Fired on the server thread (region thread on Folia), never asynchronously. Not cancellable.
 */
public final class FarmerRemoveEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    private final FarmerInfo farmer;
    private final UUID recipientId;

    /**
     * @param farmer      the farmer as it was before it was removed
     * @param recipientId the player who received the items and the egg: the owner, or staff when the owner was offline
     */
    public FarmerRemoveEvent(FarmerInfo farmer, UUID recipientId) {
        super(false);
        this.farmer = farmer;
        this.recipientId = recipientId;
    }

    /** The farmer as it was before it was removed. */
    public FarmerInfo farmer() {
        return farmer;
    }

    /** The player who received the items and the egg. */
    public UUID recipientId() {
        return recipientId;
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
