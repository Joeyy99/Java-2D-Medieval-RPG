package com.khomsi.game.algorithms.searching;

import com.khomsi.game.algorithms.metrics.OperationCounter;

import java.util.Comparator;

/**
 * Binary search: looks at the middle element and discards the half where the target
 * cannot be. Each step halves the search range, so it needs about log2(n) comparisons.
 *
 * <p>Requirement: the array MUST already be sorted with the same comparator used to
 * search. On unsorted data the result is not reliable.
 */
public class BinarySearch<T> implements SearchAlgorithm<T> {

    @Override
    public String getName() {
        return "Binary Search";
    }

    @Override
    public boolean requiresSortedData() {
        return true;
    }

    @Override
    public int search(T[] data, T target, Comparator<T> comparator, OperationCounter counter) {
        int low = 0;
        int high = data.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2; // avoids overflow of (low + high) / 2
            counter.countComparison();
            int result = comparator.compare(data[mid], target);
            if (result == 0) {
                return mid;
            } else if (result < 0) {
                low = mid + 1;   // target is in the right half
            } else {
                high = mid - 1;  // target is in the left half
            }
        }
        return -1;
    }
}
