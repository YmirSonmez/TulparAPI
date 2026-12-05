package com.tulparmc.api.duels;

/**
 * A player's totals in one mode, as they were when you asked for them.
 *
 * @param wins       matches won
 * @param losses     matches lost
 * @param draws      matches ended in a draw
 * @param kills      players they eliminated
 * @param deaths     times they were eliminated
 * @param streak     wins in a row now (a draw keeps it, a loss ends it)
 * @param bestStreak the longest run of wins in a row
 */
public record DuelStats(int wins, int losses, int draws, int kills, int deaths, int streak, int bestStreak) {
}
