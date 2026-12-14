package com.khomsi.game.leaderboard;

import java.util.Comparator;

/** Comparators used to rank the leaderboard. */
public final class LeaderboardComparators {

    private static final Comparator<LeaderboardEntry> BY_SCORE_DESCENDING =
            Comparator.comparingInt((LeaderboardEntry entry) -> entry.score()).reversed()
                    .thenComparing(Comparator.comparingLong((LeaderboardEntry entry) -> entry.playSeconds()).reversed())
                    .thenComparing((LeaderboardEntry entry) -> entry.name())
                    .thenComparingInt((LeaderboardEntry entry) -> entry.runId());

    private LeaderboardComparators() {
    }

    /**
     * Highest score first. Ties are broken by more seconds played, then by name and finally by run id,
     * so no two different entries compare as equal. That makes the ranking identical for every sorting
     * algorithm and lets Binary Search find an exact entry.
     */
    public static Comparator<LeaderboardEntry> byScoreDescending() {
        return BY_SCORE_DESCENDING;
    }
}
