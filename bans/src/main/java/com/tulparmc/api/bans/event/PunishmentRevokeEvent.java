package com.tulparmc.api.bans.event;

import com.tulparmc.api.bans.Punishment;
import org.bukkit.Bukkit;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;

/**
 * A staff member lifted a punishment on this server and the change was saved. The status is
 * {@link com.tulparmc.api.bans.PunishmentStatus#REVOKED}.
 *
 * <p>Fired on the thread that saved the change: usually a database thread, so it is asynchronous. Changes made on other
 * servers of the network are not announced here.
 */
public final class PunishmentRevokeEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    private final Punishment punishment;

    public PunishmentRevokeEvent(Punishment punishment) {
        super(!Bukkit.isPrimaryThread());
        this.punishment = Objects.requireNonNull(punishment, "punishment");
    }

    /** The punishment, revoked. */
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
