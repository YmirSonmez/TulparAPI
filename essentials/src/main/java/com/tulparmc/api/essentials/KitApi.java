package com.tulparmc.api.essentials;

import org.bukkit.entity.Player;

import java.util.List;
import java.util.Optional;

/**
 * Server kits: the item bundles players claim with {@code /kit}. Available while the {@code kits} module is enabled.
 *
 * <p>{@link #state} reads the player's claims in memory and is empty until the player's claims are loaded (they are
 * loaded when the player joins). {@link #give} gives the kit the way staff does: no cost, no cooldown, no claim counted.
 */
public interface KitApi {

    /**
     * Every kit on the server.
     *
     * @return the kits, sorted by their configured order; empty when the module is off
     */
    List<KitInfo> kits();

    /**
     * Where a player stands with a kit.
     *
     * @param player the player
     * @param kitId  the kit's id
     * @return the state, or empty when there is no such kit or the module is off
     */
    Optional<KitState> state(Player player, String kitId);

    /**
     * Gives a kit to a player, the way {@code /kitadmin give} does: its items go into the player's inventory, and the
     * kit's actions run. The rules (cost, cooldown, claim limit) are not checked and no claim is counted. The player
     * must be online, and the call must be made on the server thread.
     *
     * @param player the player to receive the kit
     * @param kitId  the kit's id
     * @return true when the kit was given; false when there is no such kit, the module is off, or the items do not fit
     *         in the player's inventory
     */
    boolean give(Player player, String kitId);
}
