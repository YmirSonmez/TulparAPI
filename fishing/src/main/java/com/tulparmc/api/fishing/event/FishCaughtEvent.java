package com.tulparmc.api.fishing.event;

import com.tulparmc.api.fishing.FishType;
import org.bukkit.Bukkit;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;
import java.util.UUID;

/**
 * A player caught fish: the catch is given to them and counted in the catalog and the running tournament when this is
 * fired. A double catch (the rod's chance) is one event with {@link #amount()} 2.
 *
 * <p>Fired on the thread that resolved the bite: off the server thread when the server runs regions, otherwise on it.
 */
public final class FishCaughtEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    private final UUID playerId;
    private final FishType fish;
    private final double length;
    private final int amount;

    /**
     * @param playerId the player who caught it
     * @param fish     the fish
     * @param length   its length in centimetres
     * @param amount   how many were given: 1, or 2 with the rod's double chance
     */
    public FishCaughtEvent(UUID playerId, FishType fish, double length, int amount) {
        super(!Bukkit.isPrimaryThread());
        this.playerId = Objects.requireNonNull(playerId, "playerId");
        this.fish = Objects.requireNonNull(fish, "fish");
        this.length = length;
        this.amount = amount;
    }

    /** The player who caught it. */
    public UUID playerId() {
        return playerId;
    }

    /** The fish. */
    public FishType fish() {
        return fish;
    }

    /** Its length in centimetres. */
    public double length() {
        return length;
    }

    /** How many were given: 1, or 2 with the rod's double chance. */
    public int amount() {
        return amount;
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
