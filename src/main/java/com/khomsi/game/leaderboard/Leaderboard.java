package com.khomsi.game.leaderboard;

import com.khomsi.game.algorithms.metrics.OperationCounter;
import com.khomsi.game.algorithms.searching.BinarySearch;
import com.khomsi.game.algorithms.searching.LinearSearch;
import com.khomsi.game.algorithms.sorting.BubbleSort;
import com.khomsi.game.algorithms.sorting.InsertionSort;
import com.khomsi.game.algorithms.sorting.MergeSort;
import com.khomsi.game.algorithms.sorting.QuickSort;
import com.khomsi.game.algorithms.sorting.SelectionSort;
import com.khomsi.game.algorithms.sorting.ShellSort;
import com.khomsi.game.algorithms.sorting.SortAlgorithm;

import java.util.ArrayList;
import java.util.List;

/**
 * The leaderboard shown when the player dies.
 *
 * <p>Every time the table is built, the fictional players plus the runs of the real player are put
 * in an UNSORTED list, sorted with the selected algorithm (highest score first), and the
 * position of the latest run is found with Binary Search (and with Linear Search, to compare).
 */
public class Leaderboard {

    /** Everything the screen needs to draw the table. */
    public record View(List<LeaderboardEntry> entries, String algorithmName,
                       long sortComparisons, long sortSwaps, long sortMoves,
                       int latestRunId, int playerRank,
                       long binaryComparisons, long linearComparisons) {
    }

    private final List<SortAlgorithm<LeaderboardEntry>> algorithms = List.of(
            new BubbleSort<>(),
            new SelectionSort<>(),
            new InsertionSort<>(),
            new ShellSort<>(),
            new MergeSort<>(),
            new QuickSort<>());

    private final BinarySearch<LeaderboardEntry> binarySearch = new BinarySearch<>();
    private final LinearSearch<LeaderboardEntry> linearSearch = new LinearSearch<>();
    private final List<LeaderboardEntry> sessionRuns = new ArrayList<>();

    private int selectedAlgorithm = 4; // Merge Sort
    private int runCounter = 0;
    private LeaderboardEntry latestRun;
    private boolean visible;
    private View view;

    /**
     * Adds the run that just ended, builds the table and makes it visible.
     *
     * @param playSecondsNow total play time of the game now (the tracker knows when the run started)
     */
    public LeaderboardEntry recordRun(ScoreTracker tracker, int level, int coins, long playSecondsNow) {
        runCounter++;
        LeaderboardEntry run = new LeaderboardEntry("YOU " + runCounter, level, tracker.getKills(),
                tracker.getRunSeconds(playSecondsNow), tracker.calculateScore(level, coins), runCounter);
        sessionRuns.add(run);
        latestRun = run;
        visible = true;
        refresh();
        return run;
    }

    public void selectNextAlgorithm() {
        selectedAlgorithm = (selectedAlgorithm + 1) % algorithms.size();
        if (latestRun != null) {
            refresh();
        }
    }

    public String getSelectedAlgorithmName() {
        return algorithms.get(selectedAlgorithm).getName();
    }

    public boolean isVisible() {
        return visible;
    }

    public void hide() {
        visible = false;
    }

    /** The current table, or null if no run has been recorded yet. */
    public View getView() {
        return view;
    }

    private void refresh() {
        List<LeaderboardEntry> unsorted = new ArrayList<>(LeaderboardData.fictionalPlayers());
        unsorted.addAll(sessionRuns);
        LeaderboardEntry[] table = unsorted.toArray(new LeaderboardEntry[0]);

        SortAlgorithm<LeaderboardEntry> algorithm = algorithms.get(selectedAlgorithm);
        OperationCounter sortCounter = new OperationCounter();
        algorithm.sort(table, LeaderboardComparators.byScoreDescending(), sortCounter);

        OperationCounter binaryCounter = new OperationCounter();
        OperationCounter linearCounter = new OperationCounter();
        int index = binarySearch.search(table, latestRun, LeaderboardComparators.byScoreDescending(), binaryCounter);
        linearSearch.search(table, latestRun, LeaderboardComparators.byScoreDescending(), linearCounter);

        view = new View(List.of(table), algorithm.getName(),
                sortCounter.getComparisons(), sortCounter.getSwaps(), sortCounter.getMoves(),
                latestRun.runId(), index + 1,
                binaryCounter.getComparisons(), linearCounter.getComparisons());
    }
}
