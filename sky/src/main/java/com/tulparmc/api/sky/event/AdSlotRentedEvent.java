package com.tulparmc.api.sky.event;

import com.tulparmc.api.sky.AdSlot;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;

/**
 * An island ad slot was rented at its fixed price: the payment is taken and the rental is saved to the database.
 * {@link com.tulparmc.api.sky.SkyApi#activeAdSlots()} lists the slot shortly after this event, once TulparSky has
 * refreshed its memory.
 *
 * <p>Fired off the server thread (asynchronous), after the database write.
 */
public final class AdSlotRentedEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    private final AdSlot slot;

    public AdSlotRentedEvent(AdSlot slot) {
        super(true);
        this.slot = Objects.requireNonNull(slot, "slot");
    }

    /** The rented slot. */
    public AdSlot slot() {
        return slot;
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
