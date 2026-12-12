package com.khomsi.game.benchmark;

import com.khomsi.game.algorithms.ArrayOperations;
import com.khomsi.game.algorithms.metrics.OperationCounter;
import com.khomsi.game.algorithms.sorting.SortAlgorithm;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Consumer;

/**
 * Runs every sorting algorithm on every dataset and records time and operation counts.
 *
 * <p>Fairness: for each (dataset type, size) ONE master array is generated. Every algorithm
 * (and every repetition) works on its own copy of that same master array.
 * Only the call to sort(...) is timed; copying the array is not part of the measurement.
 */
public class BenchmarkRunner {

    private final List<SortAlgorithm<Integer>> algorithms;
    private final BenchmarkConfig config;
    private final Consumer<String> logger;
    private final DatasetGenerator generator = new DatasetGenerator();
    private final Comparator<Integer> comparator = Comparator.naturalOrder();

    public BenchmarkRunner(List<SortAlgorithm<Integer>> algorithms, BenchmarkConfig config,
                           Consumer<String> logger) {
        this.algorithms = algorithms;
        this.config = config;
        this.logger = logger;
    }

    public List<BenchmarkResult> runAll() {
        List<BenchmarkResult> results = new ArrayList<>();
        for (int size : config.sizes()) {
            for (DatasetType type : DatasetType.values()) {
                Integer[] master = generator.generate(type, size, seedFor(type, size));
                for (SortAlgorithm<Integer> algorithm : algorithms) {
                    logger.accept(algorithm.getName() + " | " + type.label() + " | " + size);
                    runOne(algorithm, type, size, master, results);
                }
            }
        }
        return results;
    }

    private void runOne(SortAlgorithm<Integer> algorithm, DatasetType type, int size,
                        Integer[] master, List<BenchmarkResult> results) {
        for (int w = 0; w < config.warmupRuns(); w++) {
            execute(algorithm, master); // result is discarded
        }
        for (int run = 1; run <= config.repetitions(); run++) {
            OperationCounter counter = new OperationCounter();
            long elapsed = execute(algorithm, master, counter);
            results.add(new BenchmarkResult(algorithm.getName(), type, size, run, elapsed,
                    counter.getComparisons(), counter.getSwaps(), counter.getMoves()));
        }
    }

    private long execute(SortAlgorithm<Integer> algorithm, Integer[] master) {
        return execute(algorithm, master, new OperationCounter());
    }

    private long execute(SortAlgorithm<Integer> algorithm, Integer[] master, OperationCounter counter) {
        Integer[] copy = master.clone(); // not timed

        long start = System.nanoTime();
        algorithm.sort(copy, comparator, counter);
        long elapsed = System.nanoTime() - start;

        if (!ArrayOperations.isSorted(copy, comparator)) {
            throw new IllegalStateException(algorithm.getName() + " produced an unsorted array");
        }
        return elapsed;
    }

    /** Same (type, size) always gets the same seed, whatever the algorithm. */
    private long seedFor(DatasetType type, int size) {
        return config.baseSeed() + size * 31L + type.ordinal();
    }
}
