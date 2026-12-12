package com.khomsi.game.benchmark;

/**
 * One measured execution of one algorithm on one dataset.
 *
 * @param algorithm    algorithm name, for example "Bubble Sort"
 * @param datasetType  shape of the input data
 * @param size         number of elements
 * @param run          repetition number (1, 2, 3, ...)
 * @param timeNanos    elapsed time measured with System.nanoTime()
 * @param comparisons  number of element comparisons
 * @param swaps        number of exchanges of two positions
 * @param moves        number of writes into the array (a swap counts as 2)
 */
public record BenchmarkResult(String algorithm, DatasetType datasetType, int size, int run,
                              long timeNanos, long comparisons, long swaps, long moves) {
}
