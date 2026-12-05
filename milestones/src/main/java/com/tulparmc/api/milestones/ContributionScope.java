package com.tulparmc.api.milestones;

/** Which contributions a ranking counts. */
public enum ContributionScope {

    /** The running stage only; starts over with each stage. */
    STAGE,
    /** Everything since the goal started. */
    TOTAL
}
