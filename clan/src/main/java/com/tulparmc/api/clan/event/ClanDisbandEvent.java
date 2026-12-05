package com.tulparmc.api.clan.event;

import com.tulparmc.api.clan.Clan;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;
import java.util.UUID;

/**
 * A clan was disbanded: by its leader, or by the server (upkeep not paid, an admin). It is already gone from
 * {@link com.tulparmc.api.clan.ClanApi}; {@link #clan()} is how it was just before.
 *
 * <p>Fired off the server thread (asynchronous).
 */
public final class ClanDisbandEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    private final Clan clan;
    private final UUID actorId;
    private final String reason;

    /**
     * @param actorId the player who disbanded it, or null when the server did
     * @param reason  why the server did, or null when a player did
     */
    public ClanDisbandEvent(Clan clan, @Nullable UUID actorId, @Nullable String reason) {
        super(true);
        this.clan = clan;
        this.actorId = actorId;
        this.reason = reason;
    }

    /** The clan as it was before it was disbanded. */
    public Clan clan() {
        return clan;
    }

    /** The player who disbanded it; empty when the server did. */
    public Optional<UUID> actor() {
        return Optional.ofNullable(actorId);
    }

    /** Why the server disbanded it (for logs, not for players); empty when a player did. */
    public Optional<String> reason() {
        return Optional.ofNullable(reason);
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
