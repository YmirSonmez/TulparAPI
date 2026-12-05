package com.tulparmc.api.milestones;

/** Where a goal stands. */
public enum GoalStatus {

    /** Its start time has not come yet: no progress lands. */
    NOT_STARTED,
    /** Running: progress lands on its running stage. */
    ACTIVE,
    /** Its end time passed: no more progress lands. */
    EXPIRED,
    /** A stage is complete and its world reset is counting down: no progress lands until the reset or its cancel. */
    AWAITING_RESET,
    /** Every stage is complete. */
    COMPLETED
}
