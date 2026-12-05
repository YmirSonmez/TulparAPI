package com.tulparmc.api.moderation;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

/**
 * A staff member's session on duty on this server, as it was when you asked for it.
 *
 * @param staffId   the staff member
 * @param staffName the staff member's name
 * @param startedAt when the session started
 */
public record StaffDuty(UUID staffId, String staffName, Instant startedAt) {

    public StaffDuty {
        Objects.requireNonNull(staffId, "staffId");
        Objects.requireNonNull(staffName, "staffName");
        Objects.requireNonNull(startedAt, "startedAt");
    }
}
