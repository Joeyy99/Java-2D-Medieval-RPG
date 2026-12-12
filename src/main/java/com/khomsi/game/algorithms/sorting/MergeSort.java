package com.khomsi.game.algorithms.sorting;

import com.khomsi.game.algorithms.metrics.OperationCounter;

import java.util.Comparator;

/**
 * Merge Sort: divide and conquer. Splits the array in two halves, sorts each half
 * recursively and merges the two sorted halves. Stable, always O(n log n),
 * but needs an auxiliary array of the same size (O(n) extra space).
 *
 * <p>Counting: copying a range into the auxiliary array and writing the merged result
 * back into the original array both count as moves.
 */
public class MergeSort<T> implements SortAlgorithm<T> {

    @Override
    public String getName() {
        return "Merge Sort";
    }

    @Override
    public void sort(T[] data, Comparator<T> comparator, OperationCounter counter) {
        if (data.length < 2) {
            return;
        }
        T[] aux = data.clone(); // one auxiliary array, created once and reused
        mergeSort(data, aux, 0, data.length - 1, comparator, counter);
    }

    private void mergeSort(T[] data, T[] aux, int low, int high,
                           Comparator<T> comparator, OperationCounter counter) {
        if (low >= high) {
            return; // 0 or 1 element: already sorted
        }
        int mid = low + (high - low) / 2;
        mergeSort(data, aux, low, mid, comparator, counter);
        mergeSort(data, aux, mid + 1, high, comparator, counter);
        merge(data, aux, low, mid, high, comparator, counter);
    }

    /** Merges the sorted ranges [low..mid] and [mid+1..high]. */
    private void merge(T[] data, T[] aux, int low, int mid, int high,
                       Comparator<T> comparator, OperationCounter counter) {
        // Copy the range to the auxiliary array
        for (int k = low; k <= high; k++) {
            aux[k] = data[k];
            counter.countMove();
        }

        int left = low;       // next element of the left half
        int right = mid + 1;  // next element of the right half
        for (int k = low; k <= high; k++) {
            if (left > mid) {
                data[k] = aux[right++];          // left half is finished
            } else if (right > high) {
                data[k] = aux[left++];           // right half is finished
            } else {
                counter.countComparison();
                // Take from the right only if it is strictly smaller: keeps the sort stable
                if (comparator.compare(aux[right], aux[left]) < 0) {
                    data[k] = aux[right++];
                } else {
                    data[k] = aux[left++];
                }
            }
            counter.countMove();
        }
    }
}
