package com.tulparmc.api.pvpseason.event;

import com.tulparmc.api.pvpseason.Champion;
import com.tulparmc.api.pvpseason.Season;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Objects;

/**
 * A season ended: its totals are written, the podium is archived and the announcement is made. Points no longer count.
 *
 * <p>Fired on the server thread, after the podium is saved.
 */
public final class SeasonEndEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    private final Season season;
    private final List<Champion> podium;

    public SeasonEndEvent(Season season, List<Champion> podium) {
        super(false);
        this.season = Objects.requireNonNull(season, "season");
        this.podium = List.copyOf(podium);
    }

    /** The season that ended; {@link Season#active()} is false. */
    public Season season() {
        return season;
    }

    /** The top three of the season, first place first; empty when nobody scored. */
    public List<Champion> podium() {
        return podium;
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
