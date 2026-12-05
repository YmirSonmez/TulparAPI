package com.tulparmc.api.essentials;

import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.OptionalDouble;

/**
 * Shop prices as one player sees them: discounts and price modifiers apply, so the same item can cost a player
 * something other than what it costs another. Available while the {@code shop} module is enabled.
 *
 * <p>Read-only and cheap; callable from any thread that may read the player's state.
 */
public interface ShopApi {

    /**
     * What the shop charges a player for one of an item.
     *
     * @param player the player who would buy
     * @param item   the item; only its type and the metadata the shop matches on count, the amount does not
     * @return the price of one item in the shop's currency, or empty when the shop does not sell the item or the module
     *         is off
     */
    OptionalDouble buyPrice(Player player, ItemStack item);

    /**
     * What the shop pays a player for one of an item.
     *
     * @param player the player who would sell
     * @param item   the item; only its type and the metadata the shop matches on count, the amount does not
     * @return the price of one item in the shop's currency, or empty when the shop does not buy the item or the module
     *         is off
     */
    OptionalDouble sellPrice(Player player, ItemStack item);
}
