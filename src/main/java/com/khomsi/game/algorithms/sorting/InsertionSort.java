package com.khomsi.game.algorithms.sorting;

import com.khomsi.game.algorithms.metrics.OperationCounter;

import java.util.Comparator;

/**
 * Insertion Sort: keeps a sorted prefix and inserts each new element into its place
 * by shifting the bigger elements one position to the right.
 * Stable, and very fast on data that is already (almost) sorted.
 */
public class InsertionSort<T> implements SortAlgorithm<T> {

    @Override
    public String getName() {
        return "Insertion Sort";
    }

    @Override
    public void sort(T[] data, Comparator<T> comparator, OperationCounter counter) {
        for (int i = 1; i < data.length; i++) {
            T key = data[i];
            int j = i - 1;
            while (j >= 0) {
                counter.countComparison();
                if (comparator.compare(data[j], key) <= 0) {
                    break; // found the place: data[j] <= key
                }
                data[j + 1] = data[j]; // shift one position to the right
                counter.countMove();
                j--;
            }
            // Write the key only if it really changed position (no useless write)
            if (j + 1 != i) {
                data[j + 1] = key;
                counter.countMove();
            }
        }
    }
}
