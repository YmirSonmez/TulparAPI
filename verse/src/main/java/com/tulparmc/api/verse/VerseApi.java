package com.tulparmc.api.verse;

import com.tulparmc.api.TulparApi;
import org.bukkit.Location;
import org.bukkit.World;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

/**
 * TulparVerse: the extra worlds of the server, each one defined by its own file. Read a world's name, whether it is
 * managed, its spawn and its settings (fixed time, weather, difficulty), and regenerate a managed world with a new seed.
 *
 * <p>The reads come from memory and can be called from any thread. {@link #regenerate} does its work on the server
 * thread, and its future completes there too; a {@link com.tulparmc.api.verse.event.WorldRegeneratedEvent} is fired
 * when a regeneration succeeds.
 *
 * <pre>{@code
 * VerseApi verse = VerseApi.get();
 * if (verse.isManaged("arena")) {
 *     verse.regenerate("arena").thenAccept(world -> getLogger().info("New seed: " + world.getSeed()));
 * }
 * }</pre>
 *
 * Available while TulparVerse is enabled.
 */
public interface VerseApi {

    /** The API, or empty when TulparVerse is not enabled. */
    static Optional<VerseApi> find() {
        return TulparApi.find(VerseApi.class);
    }

    /**
     * The API.
     *
     * @throws com.tulparmc.api.ApiUnavailableException when TulparVerse is not enabled
     */
    static VerseApi get() {
        return TulparApi.get(VerseApi.class);
    }

    /**
     * Whether TulparVerse manages {@code worldName}: it has a world file and it is not the main world, so
     * {@link #regenerate} works on it. The main world's file is still listed by {@link #world} and {@link #worlds}.
     */
    boolean isManaged(String worldName);

    /** The settings of {@code worldName}, from its file; empty when TulparVerse has no file for that world. */
    Optional<ManagedWorld> world(String worldName);

    /** Every world TulparVerse has a file for, sorted by name. */
    List<ManagedWorld> worlds();

    /**
     * Where players are put when they go to {@code worldName} with TulparVerse: the spawn set for it, else the world's own
     * spawn. Empty when the world has no file or is not loaded.
     */
    Optional<Location> spawn(String worldName);

    /**
     * Regenerates {@code worldName} with a random seed. Its settings are kept, the new seed is written to its file, and the
     * players inside are first sent to the hub world. See {@link #regenerate(String, long)}.
     */
    CompletableFuture<World> regenerate(String worldName);

    /**
     * Regenerates {@code worldName} with {@code seed}: the world is rebuilt in place, keeps its settings, its file records
     * the new seed, and the players inside are sent to the hub world first.
     *
     * @return the new world; the future fails with a {@link WorldRegenerationException} when the world cannot be
     *         regenerated (see its {@link WorldRegenerationException#reason()})
     */
    CompletableFuture<World> regenerate(String worldName, long seed);
}
