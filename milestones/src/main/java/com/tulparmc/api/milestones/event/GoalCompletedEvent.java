package com.tulparmc.api.milestones.event;

import org.bukkit.Bukkit;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;

/**
 * A goal was completed: its last stage is done, so {@link com.tulparmc.api.milestones.Goal#status()} reads
 * {@code COMPLETED}. Fired after the goal's {@link StageCompletedEvent}.
 *
 * <p>Fired from the server's global task thread, never while TulparMilestones holds its lock.
 */
public final class GoalCompletedEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    private final String goalId;

    public GoalCompletedEvent(String goalId) {
        super(!Bukkit.isPrimaryThread());
        this.goalId = Objects.requireNonNull(goalId, "goalId");
    }

    /** The goal's id. */
    public String goalId() {
        return goalId;
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
