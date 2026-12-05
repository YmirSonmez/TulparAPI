package com.tulparmc.api.cosmetic;

import com.tulparmc.api.TulparApi;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * TulparCosmetic: the cosmetic slots (categories), the cosmetics of the catalog, and what each player owns and has
 * equipped.
 *
 * <p>Catalog methods read the loaded catalog and work for any player. The player methods ({@link #owns},
 * {@link #owned}, {@link #equipped}) read the state of players who are online on this server; for a player who is
 * not online they answer as if nothing were owned or equipped. They read memory only, so they are cheap and can be
 * called from any thread. Changes are announced by the events in {@link com.tulparmc.api.cosmetic.event}.
 *
 * <pre>{@code
 * CosmeticApi.find().ifPresent(cosmetics -> {
 *     boolean hasTrail = cosmetics.owns(player.getUniqueId(), "trail_flame");
 * });
 * }</pre>
 *
 * Available while TulparCosmetic is enabled.
 */
public interface CosmeticApi {

    /** The API, or empty when TulparCosmetic is not enabled. */
    static Optional<CosmeticApi> find() {
        return TulparApi.find(CosmeticApi.class);
    }

    /**
     * The API.
     *
     * @throws com.tulparmc.api.ApiUnavailableException when TulparCosmetic is not enabled
     */
    static CosmeticApi get() {
        return TulparApi.get(CosmeticApi.class);
    }

    // ==================== Catalog ====================

    /** The enabled slots (categories), in the order the menus show them. */
    List<CosmeticSlot> slots();

    /** The enabled slot with this key, or empty when there is none. */
    Optional<CosmeticSlot> slot(String key);

    /**
     * The cosmetics of a slot that are enabled and available in the active season, in catalog order. Not filtered by
     * what a player may use: check {@link #owns} for that.
     */
    List<Cosmetic> cosmetics(String slotKey);

    /** The cosmetic with this id, or empty when the catalog has none. */
    Optional<Cosmetic> cosmetic(String cosmeticId);

    // ==================== Player ====================

    /**
     * Whether the player has been granted this cosmetic (bought, given by staff, or granted by a command) and the
     * grant has not expired. Ownership is not the same as being equipped; see {@link #equipped}.
     */
    boolean owns(UUID playerId, String cosmeticId);

    /** Every cosmetic the player owns, ordered by slot and then by id. Empty for a player who is not online. */
    List<Cosmetic> owned(UUID playerId);

    /**
     * The cosmetics the player has equipped in every slot, as they show now: a selection the player no longer may use
     * is not listed. Empty for a player who is not online.
     */
    List<Cosmetic> equipped(UUID playerId);

    /** The cosmetics equipped in one slot: one at most in a single-choice slot, up to the slot's limit otherwise. */
    List<Cosmetic> equipped(UUID playerId, String slotKey);
}
