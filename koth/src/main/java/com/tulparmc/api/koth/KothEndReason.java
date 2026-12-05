package com.tulparmc.api.koth;

/** Why a koth ended. */
public enum KothEndReason {

    /** The zone was captured (capture mode). */
    CAPTURED,
    /** The time limit ran out. */
    TIMED_OUT,
    /** Staff stopped it. */
    STOPPED,
    /** It was ended without a result: the arena was lost, an error, or the server shut down. */
    ABORTED
}
