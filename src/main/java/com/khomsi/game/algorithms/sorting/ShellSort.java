package com.khomsi.game.algorithms.sorting;

import com.khomsi.game.algorithms.metrics.OperationCounter;

import java.util.Comparator;

/**
 * Shell Sort: an improved Insertion Sort. It first sorts elements that are far apart
 * (a "gap"), then reduces the gap until it reaches 1 (a plain Insertion Sort, but on
 * an array that is already almost sorted).
 *
 * <p>Gap sequence used: Knuth (1, 4, 13, 40, 121, ... where next = 3 * previous + 1).
 */
public class ShellSort<T> implements SortAlgorithm<T> {

    @Override
    public String getName() {
        return "Shell Sort";
    }

    @Override
    public void sort(T[] data, Comparator<T> comparator, OperationCounter counter) {
        int n = data.length;

        // Largest gap of the Knuth sequence that is smaller than n / 3
        int gap = 1;
        while (gap < n / 3) {
            gap = 3 * gap + 1;
        }

        // Walk the sequence backwards: ..., 13, 4, 1
        for (; gap >= 1; gap /= 3) {
            // Insertion sort over elements that are "gap" positions apart
            for (int i = gap; i < n; i++) {
                T key = data[i];
                int j = i - gap;
                while (j >= 0) {
                    counter.countComparison();
                    if (comparator.compare(data[j], key) <= 0) {
                        break;
                    }
                    data[j + gap] = data[j];
                    counter.countMove();
                    j -= gap;
                }
                if (j + gap != i) {
                    data[j + gap] = key;
                    counter.countMove();
                }
            }
        }
    }
}
