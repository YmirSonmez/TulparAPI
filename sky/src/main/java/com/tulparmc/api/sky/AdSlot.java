package com.tulparmc.api.sky;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

/**
 * An island ad slot that is rented right now, as it was when you asked for it.
 *
 * @param packageId  the ad package the slot belongs to
 * @param slotIndex  the slot's number inside its package, from 0
 * @param ownerId    the player who rented the slot
 * @param ownerName  the owner's name when they rented it
 * @param warpName   the island warp the advertisement sends visitors to
 * @param message    the advertisement's own text; {@code ""} when the owner wrote none
 * @param price      what the owner paid for this rental
 * @param currency   the id of the currency the price is in, as the server's economy names it
 * @param startedAt  when the rental started
 * @param expiresAt  when the rental ends
 */
public record AdSlot(String packageId, int slotIndex, UUID ownerId, String ownerName, String warpName, String message,
                     double price, String currency, Instant startedAt, Instant expiresAt) {

    public AdSlot {
        Objects.requireNonNull(packageId, "packageId");
        Objects.requireNonNull(ownerId, "ownerId");
        Objects.requireNonNull(ownerName, "ownerName");
        Objects.requireNonNull(warpName, "warpName");
        message = message == null ? "" : message;
        Objects.requireNonNull(currency, "currency");
        Objects.requireNonNull(startedAt, "startedAt");
        Objects.requireNonNull(expiresAt, "expiresAt");
    }
}
