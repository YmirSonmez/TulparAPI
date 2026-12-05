package com.tulparmc.api.bans.event;

import com.tulparmc.api.bans.Punishment;
import org.bukkit.Bukkit;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;

/**
 * A punishment was issued on this server and saved. Kicks and warnings fire it too; their status is already
 * {@link com.tulparmc.api.bans.PunishmentStatus#EXPIRED}.
 *
 * <p>Fired on the thread that saved the change: usually a database thread, so it is asynchronous. Changes made on other
 * servers of the network are not announced here.
 */
public final class PunishmentIssueEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    private final Punishment punishment;

    public PunishmentIssueEvent(Punishment punishment) {
        super(!Bukkit.isPrimaryThread());
        this.punishment = Objects.requireNonNull(punishment, "punishment");
    }

    /** The punishment, with its status as saved. */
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
