package com.khomsi.game.algorithms.sorting;

import com.khomsi.game.algorithms.ArrayOperations;
import com.khomsi.game.algorithms.metrics.OperationCounter;
import org.junit.jupiter.api.Test;

import java.util.Comparator;

import static org.junit.jupiter.api.Assertions.assertTrue;

class QuickSortTest extends AbstractSortAlgorithmTest {

    @Override
    protected SortAlgorithm<Integer> createAlgorithm() {
        return new QuickSort<>();
    }

    @Test
    void sortedInputDoesNotDegradeToQuadratic() {
        Integer[] data = new Integer[1000];
        for (int i = 0; i < data.length; i++) {
            data[i] = i;
        }
        OperationCounter counter = new OperationCounter();
        new QuickSort<Integer>().sort(data, Comparator.naturalOrder(), counter);
        assertTrue(counter.getComparisons() < 30_000, "n^2/2 would be 500000");
    }

    @Test
    void reversedInputDoesNotDegradeToQuadratic() {
        Integer[] data = new Integer[1000];
        for (int i = 0; i < data.length; i++) {
            data[i] = data.length - i;
        }
        OperationCounter counter = new OperationCounter();
        new QuickSort<Integer>().sort(data, Comparator.naturalOrder(), counter);
        assertTrue(counter.getComparisons() < 30_000);
    }

    @Test
    void largeSortedAndReversedInputsDoNotOverflowTheStack() {
        Integer[] sorted = new Integer[50_000];
        Integer[] reversed = new Integer[50_000];
        for (int i = 0; i < sorted.length; i++) {
            sorted[i] = i;
            reversed[i] = sorted.length - i;
        }
        Comparator<Integer> ascending = Comparator.naturalOrder();
        new QuickSort<Integer>().sort(sorted, ascending, new OperationCounter());
        new QuickSort<Integer>().sort(reversed, ascending, new OperationCounter());
        assertTrue(ArrayOperations.isSorted(sorted, ascending));
        assertTrue(ArrayOperations.isSorted(reversed, ascending));
    }

    @Test
    void handlesArraysFullOfEqualElements() {
        Integer[] data = new Integer[2000];
        for (int i = 0; i < data.length; i++) {
            data[i] = 5;
        }
        Comparator<Integer> ascending = Comparator.naturalOrder();
        new QuickSort<Integer>().sort(data, ascending, new OperationCounter());
        assertTrue(ArrayOperations.isSorted(data, ascending));
    }
}
