package com.tulparmc.api.duels.event;

import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * A match's fight began: the countdown is over and the players can hit each other. {@link com.tulparmc.api.duels.DuelsApi}
 * already reports the match as started.
 *
 * <p>Fired on the server thread.
 */
public final class DuelStartEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    private final UUID matchId;
    private final String mode;
    private final String kitId;
    private final List<UUID> players;

    /**
     * @param kitId the server kit's id, null when the players fight with their own inventory
     */
    public DuelStartEvent(UUID matchId, String mode, String kitId, List<UUID> players) {
        super(false);
        this.matchId = Objects.requireNonNull(matchId, "matchId");
        this.mode = Objects.requireNonNull(mode, "mode");
        this.kitId = kitId;
        this.players = List.copyOf(players);
    }

    /** The match's id. */
    public UUID matchId() {
        return matchId;
    }

    /** The mode id. */
    public String mode() {
        return mode;
    }

    /** The server kit's id; empty when the players fight with their own inventory. */
    public Optional<String> kit() {
        return Optional.ofNullable(kitId);
    }

    /** Every player in the match, teammates and opponents alike. */
    public List<UUID> players() {
        return players;
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
