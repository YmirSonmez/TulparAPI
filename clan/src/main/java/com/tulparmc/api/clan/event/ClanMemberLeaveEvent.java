package com.tulparmc.api.clan.event;

import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * A player left a clan or was kicked from it. Members of a disbanded clan get {@link ClanDisbandEvent} instead.
 *
 * <p>Fired off the server thread (asynchronous).
 */
public final class ClanMemberLeaveEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    private final long clanId;
    private final UUID playerId;
    private final boolean kicked;

    public ClanMemberLeaveEvent(long clanId, UUID playerId, boolean kicked) {
        super(true);
        this.clanId = clanId;
        this.playerId = playerId;
        this.kicked = kicked;
    }

    /** The clan they left. */
    public long clanId() {
        return clanId;
    }

    /** The player who left. */
    public UUID playerId() {
        return playerId;
    }

    /** Whether they were kicked rather than leaving themselves. */
    public boolean kicked() {
        return kicked;
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
