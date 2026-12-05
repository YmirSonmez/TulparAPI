package com.tulparmc.api.essentials.event;

import org.bukkit.Bukkit;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;
import java.util.UUID;

/**
 * A player received a kit: its items are in their inventory (or, for a box, the box is in their hands and the items come
 * when it is opened). The kit's own actions have run by the time this event is called.
 *
 * <p>Fired on the thread that gave the kit: the player's thread for a claim or a gift, and the thread that opened the
 * box for {@link How#BOX_OPENED}. Both are the server thread on Paper.
 */
public final class KitClaimEvent extends Event {

    /** How the player received the kit. */
    public enum How {
        /** Claimed with {@code /kit}, under the kit's rules. */
        CLAIM,
        /** Claimed as a box: the items come when the box is opened. */
        BOX,
        /** A box was opened and its items were given. */
        BOX_OPENED,
        /** Given by staff, or on the player's first join. */
        GIVEN
    }

    private static final HandlerList HANDLERS = new HandlerList();

    private final UUID playerId;
    private final String kitId;
    private final How how;

    /**
     * @param playerId the player who received the kit
     * @param kitId    the kit's id
     * @param how      how the kit was received
     */
    public KitClaimEvent(UUID playerId, String kitId, How how) {
        super(!Bukkit.isPrimaryThread());
        this.playerId = Objects.requireNonNull(playerId, "playerId");
        this.kitId = Objects.requireNonNull(kitId, "kitId");
        this.how = Objects.requireNonNull(how, "how");
    }

    /** The player who received the kit. */
    public UUID playerId() {
        return playerId;
    }

    /** The kit's id. */
    public String kitId() {
        return kitId;
    }

    /** How the kit was received. */
    public How how() {
        return how;
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
