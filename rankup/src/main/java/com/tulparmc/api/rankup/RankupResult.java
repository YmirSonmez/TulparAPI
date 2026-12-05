package com.tulparmc.api.rankup;

/** What {@link RankupApi#rankup} did. Only {@link #SUCCESS} promoted the player. */
public enum RankupResult {

    /** The player was promoted and the rewards were granted. */
    SUCCESS,
    /** The player is already at the top of the ladder, or is an operator. Nothing was taken. */
    NO_RANK_AVAILABLE,
    /** A requirement is not met. Nothing was taken. */
    FAILED_REQUIREMENTS,
    /** A payment or item could not be taken. Whatever was taken was given back. */
    FAILED_DEDUCTION,
    /** The LuckPerms promotion did not apply. Whatever was taken was given back. */
    FAILED_PROMOTION
}
