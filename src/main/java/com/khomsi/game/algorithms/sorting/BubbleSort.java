package com.khomsi.game.algorithms.sorting;

import com.khomsi.game.algorithms.ArrayOperations;
import com.khomsi.game.algorithms.metrics.OperationCounter;

import java.util.Comparator;

/**
 * Bubble Sort: repeatedly compares neighbours and swaps them when they are out of order.
 * After each pass the largest remaining element "bubbles up" to its final position.
 * Includes the usual optimisation: stop as soon as a full pass makes no swap.
 */
public class BubbleSort<T> implements SortAlgorithm<T> {

    @Override
    public String getName() {
        return "Bubble Sort";
    }

    @Override
    public void sort(T[] data, Comparator<T> comparator, OperationCounter counter) {
        int n = data.length;
        for (int pass = 0; pass < n - 1; pass++) {
            boolean swapped = false;
            // The last "pass" elements are already in their final place
            for (int i = 0; i < n - 1 - pass; i++) {
                counter.countComparison();
                if (comparator.compare(data[i], data[i + 1]) > 0) {
                    ArrayOperations.swap(data, i, i + 1, counter);
                    swapped = true;
                }
            }
            if (!swapped) {
                return; // already sorted: best case finishes after one pass
            }
        }
    }
}
