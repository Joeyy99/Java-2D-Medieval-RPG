package com.khomsi.game.leaderboard;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class LeaderboardTest {

    /** Builds a tracker whose score is exactly "kills * 100" (no walking, level 1, no coins). */
    private ScoreTracker trackerWithKills(int kills) {
        ScoreTracker tracker = new ScoreTracker();
        tracker.reset(0);
        for (int i = 0; i < kills; i++) {
            tracker.addKill();
        }
        return tracker;
    }

    private List<String> names(Leaderboard.View view) {
        List<String> names = new ArrayList<>();
        for (LeaderboardEntry entry : view.entries()) {
            names.add(entry.name());
        }
        return names;
    }

    @Test
    void startsHiddenWithoutAView() {
        Leaderboard leaderboard = new Leaderboard();
        assertFalse(leaderboard.isVisible());
        assertEquals(null, leaderboard.getView());
    }

    @Test
    void recordingARunShowsTheTableWithElevenEntriesSortedByScore() {
        Leaderboard leaderboard = new Leaderboard();
        leaderboard.recordRun(trackerWithKills(5), 1, 0, 120);

        assertTrue(leaderboard.isVisible());
        Leaderboard.View view = leaderboard.getView();
        assertEquals(11, view.entries().size());
        for (int i = 1; i < view.entries().size(); i++) {
            assertTrue(view.entries().get(i - 1).score() >= view.entries().get(i).score());
        }
    }

    @Test
    void theRealPlayerIsPlacedBetweenTheFictionalOnes() {
        Leaderboard leaderboard = new Leaderboard();
        leaderboard.recordRun(trackerWithKills(5), 1, 0, 120); // 500 points: between Fiora (640) and Garrick (470)

        Leaderboard.View view = leaderboard.getView();
        assertEquals(7, view.playerRank());
        assertEquals("YOU 1", view.entries().get(6).name());
    }

    @Test
    void everySortingAlgorithmGivesTheSameRanking() {
        Leaderboard leaderboard = new Leaderboard();
        leaderboard.recordRun(trackerWithKills(5), 1, 0, 120);
        List<String> expected = names(leaderboard.getView());
        List<String> algorithmsSeen = new ArrayList<>();

        for (int i = 0; i < 6; i++) {
            leaderboard.selectNextAlgorithm();
            Leaderboard.View view = leaderboard.getView();
            algorithmsSeen.add(view.algorithmName());
            assertEquals(expected, names(view), view.algorithmName());
            assertEquals(7, view.playerRank(), view.algorithmName());
        }
        assertEquals(6, algorithmsSeen.stream().distinct().count());
    }

    @Test
    void binaryAndLinearSearchFindTheSameRank() {
        Leaderboard leaderboard = new Leaderboard();
        leaderboard.recordRun(trackerWithKills(30), 1, 0, 300); // 3000 points: first place
        Leaderboard.View view = leaderboard.getView();
        assertEquals(1, view.playerRank());
        assertEquals(1, view.linearComparisons()); // found at the first position
        assertTrue(view.binaryComparisons() >= 1);
    }

    @Test
    void lastPlaceNeedsAsManyLinearComparisonsAsEntries() {
        Leaderboard leaderboard = new Leaderboard();
        leaderboard.recordRun(trackerWithKills(0), 1, 0, 10); // 0 points: last place
        Leaderboard.View view = leaderboard.getView();
        assertEquals(11, view.playerRank());
        assertEquals(11, view.linearComparisons());
        assertTrue(view.binaryComparisons() <= 4, "log2(11) is about 3.5");
    }

    @Test
    void sortingCountersAreRecorded() {
        Leaderboard leaderboard = new Leaderboard();
        leaderboard.recordRun(trackerWithKills(5), 1, 0, 120);
        assertTrue(leaderboard.getView().sortComparisons() > 0);
    }

    @Test
    void secondRunIsAddedAndTheLatestOneIsTheOneLocated() {
        Leaderboard leaderboard = new Leaderboard();
        leaderboard.recordRun(trackerWithKills(5), 1, 0, 120);   // 500
        leaderboard.hide();
        assertFalse(leaderboard.isVisible());

        leaderboard.recordRun(trackerWithKills(12), 1, 0, 400);  // 1200
        Leaderboard.View view = leaderboard.getView();

        assertTrue(leaderboard.isVisible());
        assertEquals(12, view.entries().size());
        assertEquals(2, view.latestRunId());
        assertEquals("YOU 2", view.entries().get(view.playerRank() - 1).name());
        assertEquals(4, view.playerRank()); // after Aria (2450), Borin (1900), Cael (1480)
    }

    @Test
    void changingTheAlgorithmBeforeAnyRunDoesNothing() {
        Leaderboard leaderboard = new Leaderboard();
        leaderboard.selectNextAlgorithm();
        assertEquals(null, leaderboard.getView());
        assertEquals("Quick Sort", leaderboard.getSelectedAlgorithmName());
    }
}
