package com.tulparmc.api.essentials;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Players' homes (created with {@code /sethome}). Available while the {@code homes} module is enabled.
 *
 * <p>Only the homes of players who are online, or were loaded since they joined, are in memory: for anyone else
 * the answer is empty. A home in a world that is not loaded is left out.
 */
public interface HomeApi {

    /**
     * The homes of a player, by name.
     *
     * @param owner the player's id
     * @return the homes, sorted by name; empty when the player is not loaded or has none
     */
    List<Home> homes(UUID owner);

    /**
     * One home of a player.
     *
     * @param owner the player's id
     * @param name  the home's name, in any letter case
     * @return the home, or empty when the player is not loaded or has no home with that name
     */
    Optional<Home> home(UUID owner, String name);
}
