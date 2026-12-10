package com.khomsi.game.algorithms.metrics;

/**
 * Counts the basic operations performed by a sorting or searching algorithm.
 *
 * <p>Team definitions (see docs/metrics-definitions.md):
 * <ul>
 *   <li>comparison: every comparison between two elements;</li>
 *   <li>swap: every exchange of two positions of the array;</li>
 *   <li>move: every write into an array position. A swap counts as 2 moves.</li>
 * </ul>
 * Algorithms must always receive a non-null counter.
 */
public class OperationCounter {
    private long comparisons;
    private long swaps;
    private long moves;

    /** Call once per comparison between two elements. */
    public void countComparison() {
        comparisons++;
    }

    /** Call once per exchange of two positions. Adds 1 swap and 2 moves. */
    public void countSwap() {
        swaps++;
        moves += 2;
    }

    /** Call once per write into an array position that is not part of a swap. */
    public void countMove() {
        moves++;
    }

    public long getComparisons() {
        return comparisons;
    }

    public long getSwaps() {
        return swaps;
    }

    public long getMoves() {
        return moves;
    }

    /** Sets all counters back to zero so the same instance can be reused. */
    public void reset() {
        comparisons = 0;
        swaps = 0;
        moves = 0;
    }

    @Override
    public String toString() {
        return "comparisons=" + comparisons + ", swaps=" + swaps + ", moves=" + moves;
    }
}
