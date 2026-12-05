package com.tulparmc.api.essentials;

import java.time.Duration;
import java.util.UUID;

/**
 * Whether players are AFK, as TulparEssentials' AFK detection sees them. Available while the {@code afk} module is
 * enabled; otherwise nobody is AFK.
 *
 * <p>Reads are cheap and callable from any thread. Each change is announced by
 * {@link com.tulparmc.api.essentials.event.AfkChangeEvent}.
 */
public interface AfkApi {

    /**
     * Whether the player is AFK right now. False for a player that is not tracked (offline, or the module is off).
     *
     * @param playerId the player's id
     * @return true while the player is AFK
     */
    boolean isAfk(UUID playerId);

    /**
     * How long the player has been AFK.
     *
     * @param playerId the player's id
     * @return the time since the player became AFK, or {@link Duration#ZERO} when they are not AFK
     */
    Duration afkDuration(UUID playerId);
}
