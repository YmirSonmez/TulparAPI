package com.tulparmc.api.rankup;

/** What a {@link RankRequirement} asks for. */
public enum RankRequirementType {

    /** A balance in an economy; the amount is paid when the player ranks up. */
    CURRENCY,
    /** Items in the player's inventory; they are taken when the player ranks up. */
    ITEM,
    /** A numeric PlaceholderAPI value that must reach the amount. Only checked, never taken. */
    PAPI_NUMERIC,
    /** A vanilla experience level. */
    XP_LEVEL
}
