package com.tulparmc.api.spawner;

import com.tulparmc.api.TulparApi;
import org.bukkit.Chunk;
import org.bukkit.Location;

import java.util.List;
import java.util.Optional;

/**
 * TulparSpawner: the stackable spawner blocks of this server, what each one holds and who owns it.
 *
 * <p>Every method reads the plugin's memory, never the database, so it is cheap and can be called from any thread
 * (placeholders, holograms, protection checks). Changes are announced by the events in
 * {@link com.tulparmc.api.spawner.event}.
 *
 * <pre>{@code
 * SpawnerApi.find().flatMap(spawners -> spawners.at(block.getLocation()))
 *         .ifPresent(spawner -> player.sendMessage(spawner.size() + " spawners stacked here"));
 * }</pre>
 *
 * Available while TulparSpawner's {@code Spawner} module is enabled.
 */
public interface SpawnerApi {

    /** The API, or empty when TulparSpawner (or its module) is not enabled. */
    static Optional<SpawnerApi> find() {
        return TulparApi.find(SpawnerApi.class);
    }

    /**
     * The API.
     *
     * @throws com.tulparmc.api.ApiUnavailableException when TulparSpawner (or its module) is not enabled
     */
    static SpawnerApi get() {
        return TulparApi.get(SpawnerApi.class);
    }

    /**
     * The spawner block at this location's block, or empty when there is none there (also empty for a vanilla spawner,
     * which TulparSpawner does not stack). The location's exact position inside the block does not matter.
     */
    Optional<Spawner> at(Location location);

    /** Every spawner block in this chunk; empty for a chunk with none. */
    List<Spawner> inChunk(Chunk chunk);

    /** How many spawners one block may hold at most (the config's {@code maxPerBlock}). */
    int maxPerBlock();

    /** How many different types one block may hold at most (the config's {@code maxTypesPerBlock}). */
    int maxTypesPerBlock();
}
