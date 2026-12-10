package com.khomsi.game.algorithms.sorting;

import com.khomsi.game.algorithms.metrics.OperationCounter;

import java.util.Comparator;

/** Contract that every manual sorting algorithm of the project must implement. */
public interface SortAlgorithm<T> {

    /** Human readable name, used in benchmark results (for example "Bubble Sort"). */
    String getName();

    /**
     * Sorts the array in place, in ascending order according to the comparator.
     *
     * @param data       array to sort (modified in place)
     * @param comparator defines the order of the elements
     * @param counter    receives the count of comparisons, swaps and moves
     */
    void sort(T[] data, Comparator<T> comparator, OperationCounter counter);
}
