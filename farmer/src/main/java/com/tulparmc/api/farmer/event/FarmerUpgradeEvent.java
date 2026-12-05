package com.tulparmc.api.farmer.event;

import org.bukkit.Material;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * A player raised a product's level in a farmer: with money in its menu, or with an upgrade item in hand. The new level
 * is saved when this is fired. Staff level changes are not reported here.
 *
 * <p>Fired on the server thread (region thread on Folia), never asynchronously. Not cancellable.
 */
public final class FarmerUpgradeEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    private final UUID farmerId;
    private final UUID playerId;
    private final Material product;
    private final int level;
    private final double cost;

    /**
     * @param level the product's new level
     * @param cost  the money paid; 0 when an upgrade item was used
     */
    public FarmerUpgradeEvent(UUID farmerId, UUID playerId, Material product, int level, double cost) {
        super(false);
        this.farmerId = farmerId;
        this.playerId = playerId;
        this.product = product;
        this.level = level;
        this.cost = cost;
    }

    /** The farmer that was upgraded. */
    public UUID farmerId() {
        return farmerId;
    }

    /** The player who upgraded it. */
    public UUID playerId() {
        return playerId;
    }

    /** The product whose level went up. */
    public Material product() {
        return product;
    }

    /** The product's new level. */
    public int level() {
        return level;
    }

    /** The money paid for the upgrade; 0 when an upgrade item was used. */
    public double cost() {
        return cost;
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
