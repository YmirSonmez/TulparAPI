package com.tulparmc.api.farmer.event;

import org.bukkit.Material;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;
import java.util.UUID;

/**
 * A farmer sold a product: one product from its menu, a "sell all", or the automatic sale of a full product. The
 * statistics are already counted when this is fired.
 *
 * <p>Fired on the server thread (region thread on Folia), never asynchronously. Not cancellable.
 */
public final class FarmerSellEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    private final UUID farmerId;
    private final UUID sellerId;
    private final Material material;
    private final long amount;
    private final double earned;
    private final double tax;

    /**
     * @param sellerId the member who sold it, or null for an automatic sale
     * @param earned   what the seller kept, after the tax
     * @param tax      the tax taken from the sale
     */
    public FarmerSellEvent(UUID farmerId, @Nullable UUID sellerId, Material material, long amount, double earned, double tax) {
        super(false);
        this.farmerId = farmerId;
        this.sellerId = sellerId;
        this.material = material;
        this.amount = amount;
        this.earned = earned;
        this.tax = tax;
    }

    /** The farmer that sold it. */
    public UUID farmerId() {
        return farmerId;
    }

    /** The player who sold it; empty for an automatic sale. */
    public Optional<UUID> sellerId() {
        return Optional.ofNullable(sellerId);
    }

    /** The product sold. */
    public Material material() {
        return material;
    }

    /** How many were sold. */
    public long amount() {
        return amount;
    }

    /** What the sale paid, after the tax. */
    public double earned() {
        return earned;
    }

    /** The tax taken from the sale (0 when none). */
    public double tax() {
        return tax;
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
