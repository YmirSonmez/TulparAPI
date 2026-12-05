package com.tulparmc.api.pvpseason.event;

import com.tulparmc.api.pvpseason.Season;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

/**
 * A season started: it is saved and {@link com.tulparmc.api.pvpseason.PvpSeasonApi#season()} already returns it.
 *
 * <p>Fired on the server thread.
 */
public final class SeasonStartEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    private final Season season;

    public SeasonStartEvent(Season season) {
        super(false);
        this.season = season;
    }

    /** The season that started. */
    public Season season() {
        return season;
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
