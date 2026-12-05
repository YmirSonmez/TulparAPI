package com.tulparmc.api.bans;

/** Whether a punishment still applies. */
public enum PunishmentStatus {

    /** In force now. */
    ACTIVE,
    /** Lifted by staff before it ended. */
    REVOKED,
    /** Ended on its own: its time ran out, or it never applied (kick, warning). */
    EXPIRED
}
