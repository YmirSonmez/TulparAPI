package com.tulparmc.api.delivery.event;

import com.tulparmc.api.delivery.CategoryDelivery;
import org.bukkit.Bukkit;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * A player delivered items: the points are on their account and any tier they reached is announced to them. A delivery
 * that gave nothing (no item of the running season) fires no event.
 *
 * <p>Fired on the thread of the player who delivers: off the server thread when the server runs regions, otherwise on it.
 */
public final class ItemsDeliveredEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    private final UUID playerId;
    private final int items;
    private final double points;
    private final List<CategoryDelivery> categories;

    /**
     * @param playerId   the player who delivered
     * @param items      how many items were delivered in total
     * @param points     the points they gave in total
     * @param categories what each category got
     */
    public ItemsDeliveredEvent(UUID playerId, int items, double points, List<CategoryDelivery> categories) {
        super(!Bukkit.isPrimaryThread());
        this.playerId = Objects.requireNonNull(playerId, "playerId");
        this.items = items;
        this.points = points;
        this.categories = List.copyOf(categories);
    }

    /** The player who delivered. */
    public UUID playerId() {
        return playerId;
    }

    /** How many items were delivered in total. */
    public int items() {
        return items;
    }

    /** The points they gave in total. */
    public double points() {
        return points;
    }

    /** What each category got, in the order the items were found. */
    public List<CategoryDelivery> categories() {
        return categories;
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
