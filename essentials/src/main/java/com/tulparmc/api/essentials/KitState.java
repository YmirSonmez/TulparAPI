package com.tulparmc.api.essentials;

/** Where a player stands with a kit right now. */
public enum KitState {

    /** The player's claims are not loaded yet (they are loaded when the player joins). */
    LOADING,
    /** The player can claim the kit now. */
    READY,
    /** The player claimed it recently and must wait for the cooldown to end. */
    COOLDOWN,
    /** The player does not meet the kit's requirements (permission, playtime, other conditions). */
    LOCKED,
    /** The player has used up the claims the kit allows. */
    USED_UP
}
