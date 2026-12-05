package com.tulparmc.api.bans.event;

import com.tulparmc.api.bans.Punishment;
import org.bukkit.Bukkit;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;

/**
 * A punishment on this server ran out of time, and the periodic expiry check saved that. The status is
 * {@link com.tulparmc.api.bans.PunishmentStatus#EXPIRED}.
 *
 * <p>Fired on the thread that saved the change: usually a database thread, so it is asynchronous. Changes made on other
 * servers of the network are not announced here.
 */
public final class PunishmentExpireEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    private final Punishment punishment;

    public PunishmentExpireEvent(Punishment punishment) {
        super(!Bukkit.isPrimaryThread());
        this.punishment = Objects.requireNonNull(punishment, "punishment");
    }

    /** The punishment, expired. */
    public Punishment punishment() {
        return punishment;
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
