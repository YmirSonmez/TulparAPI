package com.tulparmc.api.envoys.event;

import com.tulparmc.api.envoys.EnvoyPrize;
import org.bukkit.Bukkit;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Objects;

/**
 * A player opened an envoy crate and was granted its prizes. The crate is already gone when this fires.
 *
 * <p>Fired on the player's thread: the server thread on Paper, a region thread on Folia.
 */
public final class EnvoyOpenEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    private final Player player;
    private final Block block;
    private final String tier;
    private final List<EnvoyPrize> prizes;

    /**
     * @param player the player who opened the crate
     * @param block  the spot the crate stood on
     * @param tier   the id of the crate's tier
     * @param prizes the prizes granted, possibly empty
     */
    public EnvoyOpenEvent(Player player, Block block, String tier, List<EnvoyPrize> prizes) {
        super(!Bukkit.isPrimaryThread());
        this.player = Objects.requireNonNull(player, "player");
        this.block = Objects.requireNonNull(block, "block");
        this.tier = Objects.requireNonNull(tier, "tier");
        this.prizes = List.copyOf(prizes);
    }

    /** The player who opened the crate. */
    public Player player() {
        return player;
    }

    /** The spot the crate stood on. */
    public Block block() {
        return block;
    }

    /** The id of the crate's tier in the configuration; empty when the tier was removed by a reload. */
    public String tier() {
        return tier;
    }

    /** The prizes granted. */
    public List<EnvoyPrize> prizes() {
        return prizes;
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
