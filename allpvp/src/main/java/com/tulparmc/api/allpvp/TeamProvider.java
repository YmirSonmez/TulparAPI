package com.tulparmc.api.allpvp;

import org.bukkit.entity.Player;

import java.util.Optional;
import java.util.UUID;

/**
 * Connects a team plugin to AllPvpCore: it tells AllPvpCore who is on whose team, so teammates (and optionally allies)
 * do not count as kills, drop heads or glow as enemies. Register one with
 * {@link AllPvpApi#registerTeamProvider(org.bukkit.plugin.Plugin, TeamProvider, int)}.
 *
 * <p>AllPvpCore calls a provider often (every hit, from the server thread, sometimes from another thread), so answer
 * from memory and never block on a database or the network.
 */
public interface TeamProvider {

    /**
     * The provider's id: lower case, unique among providers and stable across restarts, because the server owner writes
     * it in AllPvpCore's {@code provider} setting to choose this provider.
     */
    String id();

    /** A name for logs and messages; the id by default. */
    default String name() {
        return id();
    }

    /**
     * Whether the provider can answer right now (its plugin is enabled and loaded). An unavailable provider is skipped
     * when AllPvpCore picks the active one. True by default.
     */
    default boolean available() {
        return true;
    }

    /**
     * How {@code first} stands to {@code second}. Both ids can belong to offline players. {@link TeamRelation#NO_TEAM}
     * when either is in no team; never null.
     */
    TeamRelation relation(UUID first, UUID second);

    /** {@link #relation(UUID, UUID)} for two online players. */
    default TeamRelation relation(Player first, Player second) {
        return relation(first.getUniqueId(), second.getUniqueId());
    }

    /** The team the player is in; empty when they are in none. */
    Optional<TeamInfo> teamOf(UUID playerId);

    /** Whether the player is in a team. */
    default boolean hasTeam(UUID playerId) {
        return teamOf(playerId).isPresent();
    }
}
