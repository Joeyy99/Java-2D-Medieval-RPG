package com.khomsi.game.benchmark;

/** The shapes of input data used to compare the algorithms. */
public enum DatasetType {
    /** 0, 1, 2, ... n-1 (ascending). Best case for adaptive algorithms. */
    SORTED,
    /** n-1, ..., 1, 0 (descending). Classic worst case for many algorithms. */
    REVERSED,
    /** Random values. The "average" case. */
    RANDOM,
    /** Random values taken from a small range, so many values repeat. */
    REPEATED,
    /** Sorted data where about 5% of the positions were swapped randomly. */
    NEARLY_SORTED;

    /** Lower-case label used in the CSV file (for example "nearly_sorted"). */
    public String label() {
        return name().toLowerCase();
    }
}
