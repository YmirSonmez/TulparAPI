package com.tulparmc.api.allpvp;

import com.tulparmc.api.TulparApi;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * AllPvpCore: PvP statistics, combat tags and team integration. The place to plug in a team plugin AllPvpCore does not
 * know ({@link #registerTeamProvider}).
 *
 * <p>Reads come from AllPvpCore's memory, never the database, so they are cheap and can be called from any thread. A
 * player's statistics are loaded while they are online and dropped some time after they leave, so an offline player
 * may get an empty answer. Combat tags and kills are announced by the events in
 * {@link com.tulparmc.api.allpvp.event}.
 *
 * <pre>{@code
 * AllPvpApi.find().flatMap(pvp -> pvp.stats(player.getUniqueId()))
 *         .ifPresent(stats -> player.sendMessage("Kills: " + stats.kills()));
 * }</pre>
 *
 * <h2>Team providers</h2>
 * <p>Several providers can be registered at once (AllPvpCore's own TulparClan and BetterTeams support are two of
 * them, with priorities {@code 0} and {@code -1}). The setting {@code provider} in AllPvpCore's
 * {@code configs/TeamIntegration.yml} decides which one answers:
 * <ul>
 *   <li>{@code auto} (default): the <em>available</em> provider with the highest priority; on equal priority the one
 *       registered first. A provider you register with a priority above {@code 0} therefore wins over the built-in
 *       ones.</li>
 *   <li>a provider id (for example {@code mycoolteams}, {@code tulparclan}, {@code betterteams}): exactly that
 *       provider, whatever its priority; no team integration while it is missing or unavailable.</li>
 *   <li>{@code none}: team integration is off.</li>
 * </ul>
 * Only one provider answers at a time; providers are never combined.
 */
public interface AllPvpApi {

    /** The API, or empty when AllPvpCore is not enabled. */
    static Optional<AllPvpApi> find() {
        return TulparApi.find(AllPvpApi.class);
    }

    /**
     * The API.
     *
     * @throws com.tulparmc.api.ApiUnavailableException when AllPvpCore is not enabled
     */
    static AllPvpApi get() {
        return TulparApi.get(AllPvpApi.class);
    }

    // ==================== Teams ====================

    /**
     * Registers a team provider. It is removed again when {@code owner} is disabled, or by
     * {@link #unregisterTeamProvider(TeamProvider)}. Registering works before and after AllPvpCore's team integration
     * module starts, and survives {@code /allpvp reload}.
     *
     * @param owner    your plugin
     * @param provider the provider
     * @param priority higher wins; the built-in TulparClan provider has {@code 0} and BetterTeams {@code -1}
     * @throws IllegalStateException when a provider with the same {@link TeamProvider#id()} is already registered
     */
    void registerTeamProvider(Plugin owner, TeamProvider provider, int priority);

    /** Removes a provider; does nothing when it is not registered. */
    void unregisterTeamProvider(TeamProvider provider);

    /** Every registered provider that is {@link TeamProvider#available() available}, best first. */
    List<TeamProvider> teamProviders();

    /** The provider that answers right now, as the {@code provider} setting picks it; empty when there is none. */
    Optional<TeamProvider> activeTeamProvider();

    /** How two players stand to each other; {@link TeamRelation#NO_TEAM} when no provider is active. */
    TeamRelation relation(UUID first, UUID second);

    /** {@link #relation(UUID, UUID)} for two online players. */
    default TeamRelation relation(Player first, Player second) {
        return relation(first.getUniqueId(), second.getUniqueId());
    }

    // ==================== Statistics ====================

    /** The player's PvP totals. Empty when their statistics are not in memory. */
    Optional<PvpStats> stats(UUID playerId);

    // ==================== Combat ====================

    /** Whether the player has a running combat tag. */
    boolean inCombat(UUID playerId);

    /** The player's running combat tag; empty when they have none. */
    Optional<CombatState> combat(UUID playerId);
}
