package com.tulparmc.api.playershop;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.inventory.ItemStack;

import java.math.BigDecimal;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * A physical player shop, as it was when you asked for it.
 *
 * <p>The place is stored as a world name and coordinates, so it can be read even while the world is not loaded;
 * {@link #location()} is empty in that case.
 *
 * @param id        the shop's id; stable for the shop's whole life
 * @param owner     the player who owns the shop
 * @param name      the owner's name for the shop; empty when there is none
 * @param world     the name of the world the shop is in
 * @param x         the x coordinate of the shop's block
 * @param y         the y coordinate of the shop's block
 * @param z         the z coordinate of the shop's block
 * @param product   one item of what the shop trades; a copy, so changing it changes nothing
 * @param mode      whether the shop sells to visitors ({@link ShopMode#SELL}) or buys from them ({@link ShopMode#BUY})
 * @param unitPrice the price of one item, in the shop's economy
 * @param economy   the id of the economy the shop trades in
 * @param stock     for a SELL shop, how many items are for sale; for a BUY shop, how many visitors delivered that the owner
 *                  has not collected yet
 * @param capacity  the most items the shop's stock can hold
 * @param wanted    for a BUY shop, how many more items the owner wants; {@code 0} for a SELL shop
 * @param open      whether the owner switched the shop on; a closed shop is shown but trades nothing
 */
public record PlayerShop(String id, UUID owner, String name, String world, double x, double y, double z, ItemStack product,
                         ShopMode mode, BigDecimal unitPrice, String economy, int stock, int capacity, int wanted, boolean open) {

    public PlayerShop {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(owner, "owner");
        Objects.requireNonNull(name, "name");
        Objects.requireNonNull(world, "world");
        Objects.requireNonNull(product, "product");
        Objects.requireNonNull(mode, "mode");
        Objects.requireNonNull(unitPrice, "unitPrice");
        Objects.requireNonNull(economy, "economy");
        product = product.clone();
    }

    /** A copy of the product; changing it changes nothing. */
    @Override
    public ItemStack product() {
        return product.clone();
    }

    /** The shop's block; empty when the world is not loaded right now. */
    public Optional<Location> location() {
        return Optional.ofNullable(Bukkit.getWorld(world)).map(bukkitWorld -> new Location(bukkitWorld, x, y, z));
    }
}
