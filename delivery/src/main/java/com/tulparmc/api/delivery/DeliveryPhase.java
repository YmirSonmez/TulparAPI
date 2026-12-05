package com.tulparmc.api.delivery;

/** Where the delivery seasons stand. */
public enum DeliveryPhase {

    /** No season has run yet, or the rotation was stopped by an admin. */
    IDLE,
    /** A season takes deliveries. */
    RUNNING,
    /** The last season ended and the next one waits for its start time. */
    BREAK
}
