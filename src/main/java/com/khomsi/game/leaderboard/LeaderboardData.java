package com.khomsi.game.leaderboard;

import java.util.List;

/** The fictional players that are always in the leaderboard. */
public final class LeaderboardData {

    private LeaderboardData() {
    }

    /**
     * Ten fixed players. They are listed in NO particular order on purpose, so the sorting
     * algorithms have real work to do every time the leaderboard is shown.
     * Edit this list to change the names or the scores.
     */
    public static List<LeaderboardEntry> fictionalPlayers() {
        return List.of(
                new LeaderboardEntry("Dara", 5, 8, 735, 1160, 0),
                new LeaderboardEntry("Jora", 1, 0, 150, 120, 0),
                new LeaderboardEntry("Aria", 9, 18, 1450, 2450, 0),
                new LeaderboardEntry("Garrick", 3, 3, 400, 470, 0),
                new LeaderboardEntry("Fiora", 3, 4, 480, 640, 0),
                new LeaderboardEntry("Cael", 6, 11, 900, 1480, 0),
                new LeaderboardEntry("Ivo", 2, 1, 220, 210, 0),
                new LeaderboardEntry("Borin", 7, 14, 1112, 1900, 0),
                new LeaderboardEntry("Helga", 2, 2, 300, 330, 0),
                new LeaderboardEntry("Eron", 4, 6, 610, 890, 0));
    }
}
