package com.khomsi.game.algorithms.sorting;

import com.khomsi.game.algorithms.metrics.OperationCounter;
import org.junit.jupiter.api.Test;

import java.util.Comparator;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ShellSortTest extends AbstractSortAlgorithmTest {

    @Override
    protected SortAlgorithm<Integer> createAlgorithm() {
        return new ShellSort<>();
    }

    @Test
    void sortedInputDoesNotShiftAnything() {
        Integer[] data = new Integer[1000];
        for (int i = 0; i < data.length; i++) {
            data[i] = i;
        }
        OperationCounter counter = new OperationCounter();
        new ShellSort<Integer>().sort(data, Comparator.naturalOrder(), counter);
        assertEquals(0, counter.getMoves());
        assertTrue(counter.getComparisons() < 10_000, "far fewer than n^2/2 = 500000");
    }

    @Test
    void beatsQuadraticGrowthOnReversedInput() {
        Integer[] data = new Integer[2000];
        for (int i = 0; i < data.length; i++) {
            data[i] = data.length - i;
        }
        OperationCounter counter = new OperationCounter();
        new ShellSort<Integer>().sort(data, Comparator.naturalOrder(), counter);
        // Insertion Sort would need n(n-1)/2 = about 2,000,000 comparisons here
        assertTrue(counter.getComparisons() < 400_000);
    }
}
