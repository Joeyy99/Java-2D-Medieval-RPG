package com.khomsi.game.algorithms.searching;

import com.khomsi.game.algorithms.metrics.OperationCounter;

import java.util.Comparator;

/**
 * Linear (sequential) search: checks the elements one by one from the start
 * until it finds the target or reaches the end. Works on any array, sorted or not.
 */
public class LinearSearch<T> implements SearchAlgorithm<T> {

    @Override
    public String getName() {
        return "Linear Search";
    }

    @Override
    public boolean requiresSortedData() {
        return false;
    }

    @Override
    public int search(T[] data, T target, Comparator<T> comparator, OperationCounter counter) {
        for (int i = 0; i < data.length; i++) {
            counter.countComparison();
            if (comparator.compare(data[i], target) == 0) {
                return i;
            }
        }
        return -1;
    }
}
