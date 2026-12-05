package com.tulparmc.api.verse;

import java.io.Serial;
import java.util.Objects;

/**
 * A regeneration that {@link VerseApi#regenerate(String, long)} did not carry out. The future it returned completes with
 * this exception (wrapped in a {@link java.util.concurrent.CompletionException} once it has been chained on).
 */
public final class WorldRegenerationException extends IllegalStateException {

    @Serial
    private static final long serialVersionUID = 1L;

    private final String worldName;
    private final RegenerationFailure reason;

    public WorldRegenerationException(String worldName, RegenerationFailure reason, Throwable cause) {
        super(reason + ": " + worldName, cause);
        this.worldName = Objects.requireNonNull(worldName, "worldName");
        this.reason = Objects.requireNonNull(reason, "reason");
    }

    /** The world that was not regenerated. */
    public String worldName() {
        return worldName;
    }

    /** Why it was not regenerated. */
    public RegenerationFailure reason() {
        return reason;
    }
}
