package com.tulparmc.api.playerwarps;

/**
 * What players did with a warp, as it was when you asked for it. Visits are counted for everyone but the owner.
 *
 * @param totalVisits    how many visits the warp had so far
 * @param uniqueVisitors how many different players visited it
 * @param averageStars   the average of the stars players gave it, from 1 to 5; {@code 0} when nobody rated it
 * @param votes          how many players rated it
 */
public record WarpStats(long totalVisits, int uniqueVisitors, double averageStars, int votes) {
}
