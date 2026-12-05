package com.tulparmc.api.moderation;

import com.tulparmc.api.TulparApi;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * TulparModeration: which players are frozen, which staff are vanished, which staff are on duty, and whether one
 * player can see another. Changes are announced by the events in {@link com.tulparmc.api.moderation.event}.
 *
 * <p>Every method reads TulparModeration's memory, never the database, so it is cheap and can be called from any
 * thread. Each part answers only while its module is enabled: a frozen-player answer is empty when the freeze module is
 * off, and {@link #canSee(UUID, UUID)} then says every player is visible.
 *
 * <pre>{@code
 * ModerationApi.find().flatMap(moderation -> moderation.freeze(player.getUniqueId()))
 *         .ifPresent(freeze -> player.sendMessage("You are frozen: " + freeze.reason()));
 * }</pre>
 *
 * Available while TulparModeration's core module is enabled.
 */
public interface ModerationApi {

    /** The API, or empty when TulparModeration (or its core module) is not enabled. */
    static Optional<ModerationApi> find() {
        return TulparApi.find(ModerationApi.class);
    }

    /**
     * The API.
     *
     * @throws com.tulparmc.api.ApiUnavailableException when TulparModeration (or its core module) is not enabled
     */
    static ModerationApi get() {
        return TulparApi.get(ModerationApi.class);
    }

    // ==================== Freeze ====================

    /** The player's active freeze; empty when they are not frozen or the freeze module is off. */
    Optional<Freeze> freeze(UUID playerId);

    /** Every player who is frozen right now; empty when the freeze module is off. */
    List<Freeze> frozenPlayers();

    // ==================== Vanish ====================

    /** The player's vanish session; empty when they are not vanished or the vanish module is off. */
    Optional<Vanish> vanish(UUID playerId);

    /** Every vanished player on this server; empty when the vanish module is off. */
    List<Vanish> vanished();

    /**
     * Whether {@code viewerId} can see {@code targetId} as online. A vanished player is seen only by viewers with the
     * configured see-all permission; with the vanish module off, everyone is visible.
     */
    boolean canSee(UUID viewerId, UUID targetId);

    // ==================== Staff on duty ====================

    /** The staff session of this player; empty when they are not on duty on this server or the staff module is off. */
    Optional<StaffDuty> staffDuty(UUID playerId);

    /** Every staff member on duty on this server; empty when the staff module is off. */
    List<StaffDuty> staffOnDuty();
}
