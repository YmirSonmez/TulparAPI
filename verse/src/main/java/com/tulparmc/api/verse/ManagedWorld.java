package com.tulparmc.api.verse;

import org.bukkit.Difficulty;
import org.bukkit.World;

import java.util.Objects;
import java.util.OptionalLong;

/**
 * A world TulparVerse has a file for, with the settings that file holds, as they were when you asked for it.
 *
 * @param name        the world's name, which is also its file's name
 * @param environment the dimension: {@link World.Environment#NORMAL}, {@link World.Environment#NETHER} or
 *                    {@link World.Environment#THE_END}
 * @param managed     whether {@link VerseApi#regenerate(String, long)} works on it: false for the server's main world
 * @param loaded      whether the world is loaded right now
 * @param seed        the seed the world was made with (or last regenerated with); empty when its file has none yet
 * @param fixedTime   the time of day the world is held to, 0 to 23999; empty when time runs as in vanilla
 * @param weather     the weather the world is held to
 * @param difficulty  the world's difficulty
 * @param hardcore    whether players who die become spectators
 * @param pvp         whether players can hurt each other in the world
 */
public record ManagedWorld(String name, World.Environment environment, boolean managed, boolean loaded, OptionalLong seed,
                           OptionalLong fixedTime, WorldWeather weather, Difficulty difficulty, boolean hardcore, boolean pvp) {

    public ManagedWorld {
        Objects.requireNonNull(name, "name");
        Objects.requireNonNull(environment, "environment");
        Objects.requireNonNull(seed, "seed");
        Objects.requireNonNull(fixedTime, "fixedTime");
        Objects.requireNonNull(weather, "weather");
        Objects.requireNonNull(difficulty, "difficulty");
    }
}
