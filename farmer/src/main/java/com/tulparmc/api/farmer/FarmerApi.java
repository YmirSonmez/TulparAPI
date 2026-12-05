package com.tulparmc.api.farmer;

import com.tulparmc.api.TulparApi;
import org.bukkit.Location;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * TulparFarmer: the claim farmers of this server, who owns and may use each one, and what each one stores.
 *
 * <p>Every method reads the plugin's memory, never the database, so it is cheap and can be called from any thread.
 * {@link #ownedBy} and {@link #usableBy} look at every farmer on the server: call them from a menu or a command, not from
 * an event that fires often. Changes are announced by the events in {@link com.tulparmc.api.farmer.event}.
 *
 * <pre>{@code
 * FarmerApi.find().flatMap(farmers -> farmers.at(block.getLocation()))
 *         .ifPresent(farmer -> player.sendMessage("This claim has a farmer owned by " + farmer.owner()));
 * }</pre>
 *
 * Available while TulparFarmer's {@code Farmer} module is enabled.
 */
public interface FarmerApi {

    /** The API, or empty when TulparFarmer (or its module) is not enabled. */
    static Optional<FarmerApi> find() {
        return TulparApi.find(FarmerApi.class);
    }

    /**
     * The API.
     *
     * @throws com.tulparmc.api.ApiUnavailableException when TulparFarmer (or its module) is not enabled
     */
    static FarmerApi get() {
        return TulparApi.get(FarmerApi.class);
    }

    /** The farmer with this id, or empty when there is none. */
    Optional<FarmerInfo> get(UUID farmerId);

    /**
     * The farmer whose claim covers this block, or empty when none does. A farmer whose claim was deleted is not
     * found here, although {@link #get} still returns it.
     */
    Optional<FarmerInfo> at(Location location);

    /** The farmers the player owns. */
    List<FarmerInfo> ownedBy(UUID owner);

    /** The farmers the player may open: their own and those they are a member of. */
    List<FarmerInfo> usableBy(UUID playerId);

    /**
     * What the farmer stores: one entry for every product it collects, with the amount, the level and the capacity of
     * that product. Empty when there is no such farmer.
     */
    List<FarmerStock> stock(UUID farmerId);

    /** The farmer's lifetime statistics (what it collected and sold); empty when there is no such farmer. */
    Optional<FarmerTotals> totals(UUID farmerId);

    /**
     * Whether the player may do this at the farmer: the owner may do everything; a member may do what they were given.
     * Staff permissions are not checked here. False when there is no such farmer.
     */
    boolean can(UUID farmerId, UUID playerId, FarmerPermission permission);
}
