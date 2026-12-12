package com.khomsi.game.benchmark;

import java.util.List;

/**
 * Settings of a benchmark run.
 *
 * @param sizes       array sizes to test
 * @param repetitions how many measured executions per algorithm and dataset
 * @param warmupRuns  executions that are run first and NOT recorded, so the JVM can warm up
 * @param baseSeed    base seed of the random data (fixed, so results are reproducible)
 */
public record BenchmarkConfig(List<Integer> sizes, int repetitions, int warmupRuns, long baseSeed) {

    /** Full benchmark required by the assignment: 10, 100, 1000 and 10000 elements. */
    public static BenchmarkConfig full() {
        return new BenchmarkConfig(List.of(10, 100, 1_000, 10_000), 5, 1, 12345L);
    }

    /** Fast run to check that everything works (no 10000-element arrays). */
    public static BenchmarkConfig quick() {
        return new BenchmarkConfig(List.of(10, 100, 1_000), 1, 0, 12345L);
    }
}
