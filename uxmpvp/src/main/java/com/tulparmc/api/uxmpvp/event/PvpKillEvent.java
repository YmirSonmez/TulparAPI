package com.tulparmc.api.uxmpvp.event;

import com.tulparmc.api.uxmpvp.CombatEndReason;
import org.bukkit.Bukkit;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;
import java.util.UUID;

/**
 * A kill was counted in the statistics: a tagged player died to another player. Not fired when the kill did not count
 * (the two are teammates or allies and the settings block it, another plugin cancelled the statistics, or the player
 * killed themselves). {@code UxmPvpApi.stats} already includes the kill.
 *
 * <p>Fired on the server thread (the region thread of the victim on Folia).
 */
public final class PvpKillEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    private final UUID killerId;
    private final UUID victimId;
    private final CombatEndReason reason;

    /**
     * @param reason why the victim's tag ended, which is how they died ({@code DEATH}, or {@code LOGOUT} for a
     *               combat logout)
     */
    public PvpKillEvent(UUID killerId, UUID victimId, CombatEndReason reason) {
        super(!Bukkit.isPrimaryThread());
        this.killerId = Objects.requireNonNull(killerId, "killerId");
        this.victimId = Objects.requireNonNull(victimId, "victimId");
        this.reason = Objects.requireNonNull(reason, "reason");
    }

    /** The player who got the kill. */
    public UUID killerId() {
        return killerId;
    }

    /** The player who died. */
    public UUID victimId() {
        return victimId;
    }

    /** Why the victim's combat tag ended. */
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
