package com.tulparmc.api.verse;

/** Why {@link VerseApi#regenerate(String, long)} could not regenerate a world. */
public enum RegenerationFailure {

    /** TulparVerse has no file for the world. */
    NOT_MANAGED,
    /** The world is the server's main world, which is never regenerated. */
    MAIN_WORLD,
    /** The world is not loaded; load it first. */
    NOT_LOADED,
    /** The world's generator plugin is not installed on the server. */
    GENERATOR_MISSING,
    /** The server cannot regenerate worlds at run time (Folia). */
    UNSUPPORTED,
    /** Something else went wrong; the exception's cause says what. */
    FAILED
}
