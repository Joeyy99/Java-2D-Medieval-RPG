package com.khomsi.game.algorithms;

import com.khomsi.game.algorithms.metrics.OperationCounter;

import java.util.Comparator;

/** Small helpers shared by all algorithms, so every algorithm counts operations the same way. */
public final class ArrayOperations {

    private ArrayOperations() {
    }

    /** Exchanges two positions and counts it as one swap (and two moves). */
    public static <T> void swap(T[] data, int i, int j, OperationCounter counter) {
        T temp = data[i];
        data[i] = data[j];
        data[j] = temp;
        counter.countSwap();
    }

    /** Returns true if the array is ordered according to the comparator. Does not count operations. */
    public static <T> boolean isSorted(T[] data, Comparator<? super T> comparator) {
        for (int i = 1; i < data.length; i++) {
            if (comparator.compare(data[i - 1], data[i]) > 0) {
                return false;
            }
        }
        return true;
    }
}
