package com.tulparmc.api.envoys;

import com.tulparmc.api.TulparApi;
import org.bukkit.Location;
import org.bukkit.block.Block;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

/**
 * TulparEnvoys: the envoy event, a single wave of supply crates dropped across the map for a while, and the crates
 * of the wave that is running.
 *
 * <p>Every method here reads TulparEnvoys' live crate state, which is not thread-safe: call them on the server thread
 * only. Changes are announced by the events in {@link com.tulparmc.api.envoys.event}.
 *
 * <pre>{@code
 * EnvoyApi.find().flatMap(EnvoyApi::activeEvent)
 *         .ifPresent(event -> Bukkit.broadcastMessage(event.cratesLeft() + " envoy crates are still unclaimed"));
 * }</pre>
 *
 * Available while TulparEnvoys' {@code envoy} module is enabled.
 */
public interface EnvoyApi {

    /** The API, or empty when TulparEnvoys (or its envoy module) is not enabled. */
    static Optional<EnvoyApi> find() {
        return TulparApi.find(EnvoyApi.class);
    }

    /**
     * The API.
     *
     * @throws com.tulparmc.api.ApiUnavailableException when TulparEnvoys (or its envoy module) is not enabled
     */
    static EnvoyApi get() {
        return TulparApi.get(EnvoyApi.class);
    }

    /** The envoy event running right now, or empty when none runs. Call on the server thread. */
    Optional<EnvoyEvent> activeEvent();

    /**
     * When the next automatic event is due. Empty while an event runs or when the automatic schedule is turned off.
     * Call on the server thread.
     */
    Optional<Instant> nextEventAt();

    /** The crates of the running event that nobody has opened yet. Empty when no event runs. Call on the server thread. */
    List<EnvoyCrate> crates();

    /** The crate standing on {@code block}, if any. Call on the server thread. */
    Optional<EnvoyCrate> crateAt(Block block);

    /**
     * Starts an event wave now, as {@code /envoy admin start} does, with the drop spots from the configuration. The
     * event is announced by {@link com.tulparmc.api.envoys.event.EnvoyEventStartEvent}, whose {@code starter()} is
     * {@code null}. Call on the server thread.
     *
     * @return {@code false} when an event already runs, no tier is configured, or no drop spot was found
     */
    boolean startEvent();
}
