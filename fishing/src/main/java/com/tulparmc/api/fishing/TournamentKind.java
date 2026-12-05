package com.tulparmc.api.fishing;

/**
 * What a tournament counts. Only {@link #SHORTEST_LENGTH} ranks the smaller score first; every other kind ranks the
 * bigger one first.
 */
public enum TournamentKind {

    /** The most fish caught. The score is the count. */
    MOST_CATCH,
    /** The longest fish. The score is its length in centimetres. */
    LONGEST_LENGTH,
    /** The shortest fish. The score is its length in centimetres, and the smaller is better. */
    SHORTEST_LENGTH,
    /** All lengths added up. The score is the total in centimetres. */
    TOTAL_LENGTH,
    /** The most of one named fish, {@link Tournament#targetFishId()}. The score is the count. */
    RANDOM_CATCH,
    /** The longest cast. The score is the distance in blocks. */
    LONGEST_CAST,
    /** The most different biomes fished in. The score is the count of biomes. */
    MOST_BIOMES
}
