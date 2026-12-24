package com.tulparmc.api.uxmpvp.event;

import com.tulparmc.api.uxmpvp.CombatEndReason;
import org.bukkit.Bukkit;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;
import java.util.UUID;

/**
 * A player's combat tag ended. {@code UxmPvpApi.inCombat} already reports them as out of combat.
 *
 * <p>Fired on the server thread (the region thread of the player on Folia).
 */
public final class PvpCombatEndEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    private final UUID playerId;
    private final CombatEndReason reason;

    public PvpCombatEndEvent(UUID playerId, CombatEndReason reason) {
        super(!Bukkit.isPrimaryThread());
        this.playerId = Objects.requireNonNull(playerId, "playerId");
        this.reason = Objects.requireNonNull(reason, "reason");
    }

    /** The player whose tag ended. */
    public UUID playerId() {
        return playerId;
    }

    /** Why the tag ended. */
    public CombatEndReason reason() {
        return reason;
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
