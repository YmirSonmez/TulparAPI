package com.tulparmc.api.milestones;

import java.util.Objects;

/**
 * A goal, as it was when you asked for it.
 *
 * @param id               the goal's id (its file name under {@code chains/})
 * @param name             the name players read, in the server's language
 * @param status           where the goal stands
 * @param stageCount       how many stages the goal has
 * @param currentStageId   the id of the running stage; empty when the goal is completed
 * @param currentStageName the name of the running stage in the server's language; empty when the goal is completed
 * @param progress         how far the running stage is, from 0 to 1 (1 when the goal is completed)
 */
public record Goal(String id, String name, GoalStatus status, int stageCount, String currentStageId, String currentStageName,
                   double progress) {

    public Goal {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(name, "name");
        Objects.requireNonNull(status, "status");
        currentStageId = currentStageId == null ? "" : currentStageId;
        currentStageName = currentStageName == null ? "" : currentStageName;
    }
}
