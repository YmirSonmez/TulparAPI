package com.tulparmc.api.milestones.event;

import org.bukkit.Bukkit;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * A stage of a goal was completed: its objectives are met and its contributions are closed. The stage's actions run
 * next (or, with a world reset, after its countdown); a goal's last stage fires {@link GoalCompletedEvent} as well.
 *
 * <p>Fired from the server's global task thread, never while TulparMilestones holds its lock, so a listener may call
 * {@link com.tulparmc.api.milestones.MilestonesApi}.
 */
public final class StageCompletedEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    private final String goalId;
    private final String stageId;
    private final int contributors;
    private final UUID topContributorId;

    /**
     * @param goalId          the goal's id
     * @param stageId         the completed stage's id
     * @param contributors    how many players contributed to the stage
     * @param topContributorId the player with the most points in the stage, or null when nobody contributed
     */
    public StageCompletedEvent(String goalId, String stageId, int contributors, @Nullable UUID topContributorId) {
        super(!Bukkit.isPrimaryThread());
        this.goalId = Objects.requireNonNull(goalId, "goalId");
        this.stageId = Objects.requireNonNull(stageId, "stageId");
        this.contributors = contributors;
        this.topContributorId = topContributorId;
    }

    /** The goal's id. */
    public String goalId() {
        return goalId;
    }

    /** The completed stage's id. */
    public String stageId() {
        return stageId;
    }

    /** How many players contributed to the stage. */
    public int contributors() {
        return contributors;
    }

    /** The player with the most points in the stage; empty when nobody contributed. */
    public Optional<UUID> topContributor() {
        return Optional.ofNullable(topContributorId);
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
