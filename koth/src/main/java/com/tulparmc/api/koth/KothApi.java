package com.tulparmc.api.koth;

import com.tulparmc.api.TulparApi;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * TulparKoth: the king-of-the-hill rounds. Only one koth runs at a time; it is started on schedule (or by staff), builds
 * its own arena for the round and ends with its prizes. This API reads the running koth, the schedule and the win board.
 *
 * <p>Every method reads TulparKoth's memory, never the database, so it is cheap and can be called from any thread
 * (placeholders, scoreboards). The koth's changes are announced by the events in {@link com.tulparmc.api.koth.event}.
 *
 * <pre>{@code
 * KothApi.find().flatMap(koths -> koths.active())
 *         .ifPresent(koth -> player.sendMessage(koth.name() + ": " + koth.players() + " players inside"));
 * }</pre>
 *
 * Available while TulparKoth is enabled.
 */
public interface KothApi {

    /** The API, or empty when TulparKoth is not enabled. */
    static Optional<KothApi> find() {
        return TulparApi.find(KothApi.class);
    }

    /**
     * The API.
     *
     * @throws com.tulparmc.api.ApiUnavailableException when TulparKoth is not enabled
     */
    static KothApi get() {
        return TulparApi.get(KothApi.class);
    }

    /** The koth that is running right now; empty when none is (between rounds, while its arena is being built). */
    Optional<ActiveKoth> active();

    /** The ids of every koth configured on the server, in the order the configuration lists them. */
    List<String> kothIds();

    /**
     * When the koth with this id starts next, by its weekly schedule; empty for an unknown koth or one with no slots.
     * The answer does not change while the koth is running.
     */
    Optional<Instant> nextStart(String kothId);

    /**
     * How many times {@code playerId} has won a koth: in the koth {@code kothId}, or in every koth when {@code kothId} is
     * blank. Counts the wins TulparKoth has in memory, which is every win since the server's data was loaded.
     */
    int wins(UUID playerId, String kothId);
}
