package com.tulparmc.api.verse;

/** The weather a world is held to, by its file. */
public enum WorldWeather {

    /** Not held: the weather changes as in vanilla. */
    DYNAMIC,
    /** Held clear: it does not rain or thunder. */
    CLEAR,
    /** Held raining. */
    RAIN,
    /** Held thundering (and raining). */
    THUNDER
}
