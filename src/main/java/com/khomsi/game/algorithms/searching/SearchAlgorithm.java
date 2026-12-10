package com.khomsi.game.algorithms.searching;

import com.khomsi.game.algorithms.metrics.OperationCounter;

import java.util.Comparator;

/** Contract that every search algorithm of the project must implement. */
public interface SearchAlgorithm<T> {

    /** Human readable name, used in benchmark results (for example "Binary Search"). */
    String getName();

    /** True if the algorithm only works when the array is already sorted. */
    boolean requiresSortedData();

    /**
     * Looks for the target in the array. Only comparisons are counted.
     *
     * @return the index of a matching element, or -1 if there is none
     */
    int search(T[] data, T target, Comparator<T> comparator, OperationCounter counter);
}
