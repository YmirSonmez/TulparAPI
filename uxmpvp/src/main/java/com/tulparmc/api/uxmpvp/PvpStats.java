package com.tulparmc.api.uxmpvp;

/**
 * A player's PvP totals, as they were when you asked for them.
 *
 * @param kills              players they killed
 * @param deaths             times they died in PvP
 * @param kdr                kills divided by deaths (equal to kills while they have no death)
 * @param wins               fights won
 * @param losses             fights lost
 * @param rating             the current rating
 * @param peakRating         the highest rating they reached
 * @param killStreak         kills in a row now
 * @param bestKillStreak     the longest run of kills in a row
 * @param dailyKills         kills today
 * @param dailyDeaths        deaths today
 * @param damageGiven        total damage they dealt in tagged fights
 * @param damageReceived     total damage they took in tagged fights
 * @param combatLogouts      times they left the server while in combat
 */
public record PvpStats(int kills, int deaths, double kdr, int wins, int losses, double rating, double peakRating,
                       int killStreak, int bestKillStreak, int dailyKills, int dailyDeaths,
                       double damageGiven, double damageReceived, int combatLogouts) {
}
