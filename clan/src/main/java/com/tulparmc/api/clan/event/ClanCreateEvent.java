package com.tulparmc.api.clan.event;

import com.tulparmc.api.clan.Clan;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

/**
 * A clan was founded: it is saved and {@link com.tulparmc.api.clan.ClanApi} already returns it.
 *
 * <p>Fired off the server thread (asynchronous).
 */
public final class ClanCreateEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    private final Clan clan;

    public ClanCreateEvent(Clan clan) {
        super(true);
        this.clan = clan;
    }

    /** The new clan. */
    public Clan clan() {
        return clan;
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
