package com.tulparmc.api.duels;

/** How a match ended. */
public enum DuelOutcome {

    /** A team won by eliminating the other one (or by the win condition of the mode). */
    WIN,
    /** Nobody won: the match was drawn. */
    DRAW,
    /** A player gave up or left, and the other side won. */
    FORFEIT,
    /** The time limit ran out and the win condition decided the match. */
    TIMEOUT,
    /** Staff voided the match: nobody won and nothing counts. */
    VOID,
    /** The match was called off after the fight began (an error, a lost arena, a shutdown); nothing counts. */
    ABORTED
}
