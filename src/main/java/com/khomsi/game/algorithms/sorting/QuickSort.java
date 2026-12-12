package com.khomsi.game.algorithms.sorting;

import com.khomsi.game.algorithms.ArrayOperations;
import com.khomsi.game.algorithms.metrics.OperationCounter;

import java.util.Comparator;

/**
 * Quick Sort: picks a pivot, moves smaller elements to its left and bigger ones to its
 * right (partition), and sorts both sides recursively. Not stable, sorts in place.
 *
 * <p>Design decisions:
 * <ul>
 *   <li>Pivot = median of three (first, middle, last). This avoids the O(n^2) worst case
 *       on sorted and reversed input, which is what a naive "last element" pivot suffers.</li>
 *   <li>Partition scheme: Lomuto (simple to explain).</li>
 *   <li>The loop continues on the bigger side and recursion goes into the smaller side,
 *       so the recursion depth is at most about log2(n). No StackOverflowError.</li>
 * </ul>
 */
public class QuickSort<T> implements SortAlgorithm<T> {

    @Override
    public String getName() {
        return "Quick Sort";
    }

    @Override
    public void sort(T[] data, Comparator<T> comparator, OperationCounter counter) {
        quickSort(data, 0, data.length - 1, comparator, counter);
    }

    private void quickSort(T[] data, int low, int high,
                           Comparator<T> comparator, OperationCounter counter) {
        while (low < high) {
            int pivotIndex = partition(data, low, high, comparator, counter);
            // Recurse into the smaller side, keep looping on the bigger one
            if (pivotIndex - low < high - pivotIndex) {
                quickSort(data, low, pivotIndex - 1, comparator, counter);
                low = pivotIndex + 1;
            } else {
                quickSort(data, pivotIndex + 1, high, comparator, counter);
                high = pivotIndex - 1;
            }
        }
    }

    /** Partitions data[low..high] and returns the final index of the pivot. */
    private int partition(T[] data, int low, int high,
                          Comparator<T> comparator, OperationCounter counter) {
        if (high - low >= 2) {
            moveMedianOfThreeToEnd(data, low, high, comparator, counter);
        }
        T pivot = data[high];
        int boundary = low; // everything before "boundary" is smaller than the pivot

        for (int j = low; j < high; j++) {
            counter.countComparison();
            if (comparator.compare(data[j], pivot) < 0) {
                if (j != boundary) { // swapping a position with itself does nothing
                    ArrayOperations.swap(data, boundary, j, counter);
                }
                boundary++;
            }
        }
        if (boundary != high) {
            ArrayOperations.swap(data, boundary, high, counter); // put the pivot in its final place
        }
        return boundary;
    }

    /** Orders first, middle and last, then moves the median (the pivot) to the last position. */
    private void moveMedianOfThreeToEnd(T[] data, int low, int high,
                                        Comparator<T> comparator, OperationCounter counter) {
        int mid = low + (high - low) / 2;

        counter.countComparison();
        if (comparator.compare(data[mid], data[low]) < 0) {
            ArrayOperations.swap(data, low, mid, counter);
        }
        counter.countComparison();
        if (comparator.compare(data[high], data[low]) < 0) {
            ArrayOperations.swap(data, low, high, counter);
        }
        counter.countComparison();
        if (comparator.compare(data[high], data[mid]) < 0) {
            ArrayOperations.swap(data, mid, high, counter);
        }
        // Now data[low] <= data[mid] <= data[high]: the median is in the middle
        ArrayOperations.swap(data, mid, high, counter);
    }
}
