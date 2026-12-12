package com.khomsi.game.algorithms.sorting;

import com.khomsi.game.algorithms.ArrayOperations;
import com.khomsi.game.algorithms.metrics.OperationCounter;

import java.util.Comparator;

/**
 * Selection Sort: on every step it finds the smallest element of the unsorted part
 * and swaps it into the first position of that part. It does at most n - 1 swaps.
 */
public class SelectionSort<T> implements SortAlgorithm<T> {

    @Override
    public String getName() {
        return "Selection Sort";
    }

    @Override
    public void sort(T[] data, Comparator<T> comparator, OperationCounter counter) {
        int n = data.length;
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                counter.countComparison();
                if (comparator.compare(data[j], data[minIndex]) < 0) {
                    minIndex = j;
                }
            }
            // Swapping an element with itself does nothing, so it is not counted
            if (minIndex != i) {
                ArrayOperations.swap(data, i, minIndex, counter);
            }
        }
    }
}
