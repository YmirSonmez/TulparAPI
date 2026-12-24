package com.tulparmc.api.allpvp;

/** Why a combat tag ended. */
public enum CombatEndReason {

    /** Nobody hit again until the tag ran out. */
    EXPIRED,

    /** The tagged player died. */
    DEATH,

    /** The tagged player left the server. */
    LOGOUT,

    /** Another plugin or feature removed the tag. */
    MANUAL_REMOVE,

    /** A staff member removed the tag. */
    ADMIN
}
