package com.khomsi.game.benchmark;

import com.khomsi.game.algorithms.sorting.InsertionSort;
import com.khomsi.game.algorithms.sorting.MergeSort;
import com.khomsi.game.algorithms.sorting.SortAlgorithm;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BenchmarkRunnerTest {

    private final BenchmarkConfig config = new BenchmarkConfig(List.of(10, 100), 2, 0, 99L);

    private List<BenchmarkResult> run(List<SortAlgorithm<Integer>> algorithms) {
        return new BenchmarkRunner(algorithms, config, message -> { }).runAll();
    }

    @Test
    void producesOneRowPerAlgorithmSizeTypeAndRepetition() {
        List<BenchmarkResult> results = run(List.of(new InsertionSort<>(), new MergeSort<>()));
        // 2 algorithms * 2 sizes * 5 dataset types * 2 repetitions
        assertEquals(40, results.size());
    }

    @Test
    void repetitionsOfTheSameCaseCountExactlyTheSameOperations() {
        List<BenchmarkResult> results = run(List.of(new InsertionSort<>()));
        for (int i = 0; i < results.size(); i += 2) {
            BenchmarkResult first = results.get(i);
            BenchmarkResult second = results.get(i + 1);
            assertEquals(first.comparisons(), second.comparisons());
            assertEquals(first.moves(), second.moves());
        }
    }

    @Test
    void recordsPositiveTimesAndComparisons() {
        for (BenchmarkResult r : run(List.of(new InsertionSort<>()))) {
            assertTrue(r.timeNanos() >= 0);
            assertTrue(r.comparisons() > 0);
        }
    }
}
