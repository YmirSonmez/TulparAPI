package com.tulparmc.api.envoys;

import java.time.Instant;
import java.util.Objects;

/**
 * The envoy event that is running.
 *
 * @param startedAt when the wave started dropping crates
 * @param endsAt    when the wave is due to end, its run time from the start; it may end earlier when every crate is opened
 * @param cratesLeft how many crates nobody has opened yet
 */
public record EnvoyEvent(Instant startedAt, Instant endsAt, int cratesLeft) {

    public EnvoyEvent {
        Objects.requireNonNull(startedAt, "startedAt");
        Objects.requireNonNull(endsAt, "endsAt");
    }
}
