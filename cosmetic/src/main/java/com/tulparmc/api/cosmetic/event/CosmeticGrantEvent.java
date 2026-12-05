package com.tulparmc.api.cosmetic.event;

import com.tulparmc.api.cosmetic.Cosmetic;
import com.tulparmc.api.cosmetic.CosmeticGrantSource;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * A player was granted a cosmetic they did not own before: bought, or given by staff or a command. The grant is saved
 * and {@code CosmeticApi.owns} already returns true. A grant that only changes an existing cosmetic's value does not
 * fire this event.
 *
 * <p>Fired on the server thread (region thread on Folia), never asynchronously.
 */
public final class CosmeticGrantEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    private final UUID playerId;
    private final Cosmetic cosmetic;
    private final CosmeticGrantSource source;
    private final String grantedBy;

    /**
     * @param grantedBy the name of the staff member or command sender, or the player's own name for a purchase
     */
    public CosmeticGrantEvent(UUID playerId, Cosmetic cosmetic, CosmeticGrantSource source, String grantedBy) {
        super(false);
        this.playerId = playerId;
        this.cosmetic = cosmetic;
        this.source = source;
        this.grantedBy = grantedBy;
    }

    /** The player who now owns the cosmetic. */
    public UUID playerId() {
        return playerId;
    }

    /** The cosmetic that was granted. */
    public Cosmetic cosmetic() {
        return cosmetic;
    }

    /** How the player got it. */
    public CosmeticGrantSource source() {
        return source;
    }

    /** Who granted it: a staff name or the console name, or the player's own name for a purchase. */
    public String grantedBy() {
        return grantedBy;
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
