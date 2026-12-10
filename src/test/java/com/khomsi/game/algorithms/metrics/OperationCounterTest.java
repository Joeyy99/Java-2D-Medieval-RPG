package com.khomsi.game.algorithms.metrics;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class OperationCounterTest {

    @Test
    void startsAtZero() {
        OperationCounter counter = new OperationCounter();
        assertEquals(0, counter.getComparisons());
        assertEquals(0, counter.getSwaps());
        assertEquals(0, counter.getMoves());
    }

    @Test
    void swapCountsOneSwapAndTwoMoves() {
        OperationCounter counter = new OperationCounter();
        counter.countSwap();
        assertEquals(1, counter.getSwaps());
        assertEquals(2, counter.getMoves());
    }

    @Test
    void countsComparisonsAndMovesIndependently() {
        OperationCounter counter = new OperationCounter();
        counter.countComparison();
        counter.countComparison();
        counter.countMove();
        assertEquals(2, counter.getComparisons());
        assertEquals(1, counter.getMoves());
        assertEquals(0, counter.getSwaps());
    }

    @Test
    void resetSetsEverythingBackToZero() {
        OperationCounter counter = new OperationCounter();
        counter.countComparison();
        counter.countSwap();
        counter.reset();
        assertEquals(0, counter.getComparisons());
        assertEquals(0, counter.getSwaps());
        assertEquals(0, counter.getMoves());
    }
}
