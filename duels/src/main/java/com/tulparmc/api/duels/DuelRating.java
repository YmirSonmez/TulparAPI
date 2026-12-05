package com.tulparmc.api.duels;

/**
 * A player's ELO rating in one mode, as it was when you asked for it.
 *
 * @param rating the current rating; new players start at the server's start rating
 * @param games  the ranked matches the rating is based on
 * @param peak   the highest rating the player has reached in the mode
 */
public record DuelRating(int rating, int games, int peak) {
}
