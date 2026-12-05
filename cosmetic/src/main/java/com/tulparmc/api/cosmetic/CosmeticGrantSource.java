package com.tulparmc.api.cosmetic;

/** How a player came to own a cosmetic. */
public enum CosmeticGrantSource {

    /** Given by staff or by a command (the {@code /cosmetic grant} family). */
    COMMAND,
    /** Bought from the cosmetic menu with the configured economy. */
    PURCHASE
}
