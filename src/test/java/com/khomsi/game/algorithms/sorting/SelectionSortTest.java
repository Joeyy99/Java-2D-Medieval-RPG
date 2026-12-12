package com.khomsi.game.algorithms.sorting;

import com.khomsi.game.algorithms.metrics.OperationCounter;
import org.junit.jupiter.api.Test;

import java.util.Comparator;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SelectionSortTest extends AbstractSortAlgorithmTest {

    @Override
    protected SortAlgorithm<Integer> createAlgorithm() {
        return new SelectionSort<>();
    }

    @Test
    void alwaysDoesTheSameNumberOfComparisons() {
        Integer[] sorted = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        Integer[] reversed = {10, 9, 8, 7, 6, 5, 4, 3, 2, 1};
        OperationCounter sortedCounter = new OperationCounter();
        OperationCounter reversedCounter = new OperationCounter();

        new SelectionSort<Integer>().sort(sorted, Comparator.naturalOrder(), sortedCounter);
        new SelectionSort<Integer>().sort(reversed, Comparator.naturalOrder(), reversedCounter);

        assertEquals(45, sortedCounter.getComparisons());   // n(n-1)/2, even if already sorted
        assertEquals(45, reversedCounter.getComparisons());
    }

    @Test
    void sortedInputNeedsNoSwaps() {
        Integer[] data = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        OperationCounter counter = new OperationCounter();
        new SelectionSort<Integer>().sort(data, Comparator.naturalOrder(), counter);
        assertEquals(0, counter.getSwaps());
    }

    @Test
    void neverDoesMoreThanNMinusOneSwaps() {
        Integer[] data = {10, 9, 8, 7, 6, 5, 4, 3, 2, 1};
        OperationCounter counter = new OperationCounter();
        new SelectionSort<Integer>().sort(data, Comparator.naturalOrder(), counter);
        assertTrue(counter.getSwaps() <= 9);
    }
}
