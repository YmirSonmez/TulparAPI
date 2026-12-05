package com.tulparmc.api.envoys;

/** Why an envoy event wave ended. */
public enum EnvoyEndReason {

    /** The wave's run time passed. */
    RUN_TIME_EXPIRED,
    /** Every crate was opened. */
    ALL_CRATES_CLAIMED,
    /** An admin stopped it with {@code /envoy admin stop}. */
    ADMIN_STOPPED,
    /** The server is shutting down or the plugin is disabled. */
    SERVER_STOPPING
}
