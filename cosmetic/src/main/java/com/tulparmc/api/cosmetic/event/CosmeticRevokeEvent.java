package com.tulparmc.api.cosmetic.event;

import com.tulparmc.api.cosmetic.Cosmetic;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * A player lost a cosmetic because staff revoked it. The grant is removed and the cosmetic is no longer equipped
 * ({@code CosmeticApi.owns} already returns false). Not fired when a grant ends by expiring or by a season change.
 *
 * <p>Fired on the server thread (region thread on Folia), never asynchronously.
 */
public final class CosmeticRevokeEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    private final UUID playerId;
    private final Cosmetic cosmetic;

    public CosmeticRevokeEvent(UUID playerId, Cosmetic cosmetic) {
        super(false);
        this.playerId = playerId;
        this.cosmetic = cosmetic;
    }

    /** The player who lost the cosmetic. */
    public UUID playerId() {
        return playerId;
    }

    /** The cosmetic that was revoked. */
    public Cosmetic cosmetic() {
        return cosmetic;
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
