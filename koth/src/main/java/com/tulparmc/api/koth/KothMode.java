package com.tulparmc.api.koth;

/** How a koth is won. */
public enum KothMode {

    /** A player holds the zone for a set number of seconds without anyone else in it. */
    CAPTURE,
    /** Players score points while they stand in the zone; the highest score wins. */
    SCORE
}
