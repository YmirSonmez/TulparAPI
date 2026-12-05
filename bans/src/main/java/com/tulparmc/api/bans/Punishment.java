package com.tulparmc.api.bans;

import java.time.Instant;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * A punishment, as it was when you asked for it.
 *
 * @param id           the punishment's id; unique and stable
 * @param type         what it does
 * @param status       {@link PunishmentStatus#ACTIVE} while it applies, otherwise why it no longer does
 * @param targetId     the punished player's id
 * @param targetName   the player's name when the punishment was issued
 * @param targetIp     the address an IP punishment blocks; {@code ""} for the other types
 * @param issuerName   who issued it (a staff member, or the name of the automation); {@code ""} when none
 * @param issuerSource where it came from: {@code STAFF}, {@code TRIAL}, {@code SYSTEM}, or {@code AUTO:<filter>} for a
 *                     chat filter
 * @param reason       the reason; {@code ""} when none
 * @param silent       whether it was issued without a public announcement
 * @param serverId     the network server it was issued on
 * @param issuedAt     when it was issued
 * @param expiresAt    when it ends; empty for a permanent punishment and for a kick or warning
 * @param revokedBy    who revoked it; {@code ""} unless it was revoked
 * @param revokedAt    when it was revoked; empty unless it was revoked
 * @param revokeReason why it was revoked; {@code ""} when none
 */
public record Punishment(UUID id, PunishmentType type, PunishmentStatus status, UUID targetId, String targetName,
                         String targetIp, String issuerName, String issuerSource, String reason, boolean silent,
                         String serverId, Instant issuedAt, Optional<Instant> expiresAt, String revokedBy,
                         Optional<Instant> revokedAt, String revokeReason) {

    public Punishment {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(type, "type");
        Objects.requireNonNull(status, "status");
        Objects.requireNonNull(targetId, "targetId");
        Objects.requireNonNull(targetName, "targetName");
        Objects.requireNonNull(targetIp, "targetIp");
        Objects.requireNonNull(issuerName, "issuerName");
        Objects.requireNonNull(issuerSource, "issuerSource");
        Objects.requireNonNull(reason, "reason");
        Objects.requireNonNull(serverId, "serverId");
        Objects.requireNonNull(issuedAt, "issuedAt");
        Objects.requireNonNull(expiresAt, "expiresAt");
        Objects.requireNonNull(revokedBy, "revokedBy");
        Objects.requireNonNull(revokedAt, "revokedAt");
        Objects.requireNonNull(revokeReason, "revokeReason");
    }
}
