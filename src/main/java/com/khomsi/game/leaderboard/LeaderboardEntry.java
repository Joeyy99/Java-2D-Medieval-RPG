package com.khomsi.game.leaderboard;

/**
 * One row of the leaderboard.
 *
 * @param name        player name (fictional players have fixed names; the real player is "YOU 1", "YOU 2"...)
 * @param level       level reached
 * @param kills       enemies killed
 * @param playSeconds seconds played in that run
 * @param score       final score
 * @param runId       0 for fictional players, 1, 2, 3... for the runs of the real player
 */
public record LeaderboardEntry(String name, int level, int kills, long playSeconds, int score, int runId) {
}
