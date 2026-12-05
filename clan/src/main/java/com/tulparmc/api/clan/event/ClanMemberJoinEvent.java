package com.tulparmc.api.clan.event;

import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * A player joined a clan (accepted an invite or joined an open clan). Founding a clan fires
 * {@link ClanCreateEvent} instead.
 *
 * <p>Fired off the server thread (asynchronous).
 */
public final class ClanMemberJoinEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    private final long clanId;
    private final UUID playerId;

    public ClanMemberJoinEvent(long clanId, UUID playerId) {
        super(true);
        this.clanId = clanId;
        this.playerId = playerId;
    }

    /** The clan they joined. */
    public long clanId() {
        return clanId;
    }

    /** The player who joined. */
    public UUID playerId() {
        return playerId;
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
