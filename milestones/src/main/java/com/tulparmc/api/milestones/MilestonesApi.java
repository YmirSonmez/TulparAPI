package com.tulparmc.api.milestones;

import com.tulparmc.api.TulparApi;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * TulparMilestones: server goals. A goal is a chain of stages the whole server fills together; each stage has
 * objectives (donations, deliveries, kills, breaks ...) and the contributions of the players are ranked.
 *
 * <p>Every method reads TulparMilestones' memory, never the database, so it is cheap and can be called from any thread
 * (placeholders, scoreboards, bossbars). Completions are announced by the events in
 * {@link com.tulparmc.api.milestones.event}.
 *
 * <pre>{@code
 * MilestonesApi.find().flatMap(goals -> goals.goal("spawn-bridge"))
 *         .ifPresent(goal -> player.sendMessage(goal.name() + ": " + (int) (goal.progress() * 100) + "%"));
 * }</pre>
 *
 * Available while TulparMilestones is enabled.
 */
public interface MilestonesApi {

    /** The API, or empty when TulparMilestones is not enabled. */
    static Optional<MilestonesApi> find() {
        return TulparApi.find(MilestonesApi.class);
    }

    /**
     * The API.
     *
     * @throws com.tulparmc.api.ApiUnavailableException when TulparMilestones is not enabled
     */
    static MilestonesApi get() {
        return TulparApi.get(MilestonesApi.class);
    }

    /** Every goal on the server, by id. */
    List<Goal> goals();

    /** The goal with this id (its file name under {@code chains/}, such as {@code "spawn-bridge"}); empty when there is none. */
    Optional<Goal> goal(String goalId);

    /**
     * The ranking of the players who contributed to a goal, best first. {@link ContributionScope#STAGE} is the running
     * stage; {@link ContributionScope#TOTAL} is everything since the goal started. Empty when there is no such goal.
     */
    List<Contribution> leaderboard(String goalId, ContributionScope scope);

    /**
     * {@code playerId}'s place in a goal's ranking for {@code scope}; empty when they have no contribution in that scope
     * or there is no such goal.
     */
    Optional<Contribution> contribution(String goalId, UUID playerId, ContributionScope scope);
}
