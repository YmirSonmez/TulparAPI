package com.tulparmc.api.essentials.event;

import org.bukkit.Bukkit;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;
import java.util.UUID;

/**
 * A player became AFK, or active again. {@link com.tulparmc.api.essentials.AfkApi#isAfk} already returns the new state
 * when this event is called.
 *
 * <p>Fired on the server thread (the global scheduler), never on the player's thread.
 */
public final class AfkChangeEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    private final UUID playerId;
    private final String playerName;
    private final boolean afk;

    /**
     * @param playerId   the player
     * @param playerName the player's last known name
     * @param afk        true when the player became AFK, false when they became active again
     */
    public AfkChangeEvent(UUID playerId, String playerName, boolean afk) {
        super(!Bukkit.isPrimaryThread());
        this.playerId = Objects.requireNonNull(playerId, "playerId");
        this.playerName = Objects.requireNonNull(playerName, "playerName");
        this.afk = afk;
    }

    /** The player's id. */
    public UUID playerId() {
        return playerId;
    }

    /** The player's last known name. */
    public String playerName() {
        return playerName;
    }

    /** True when the player became AFK, false when they became active again. */
    public boolean afk() {
        return afk;
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
