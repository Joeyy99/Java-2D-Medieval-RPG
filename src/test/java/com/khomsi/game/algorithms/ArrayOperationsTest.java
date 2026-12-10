package com.khomsi.game.algorithms;

import com.khomsi.game.algorithms.metrics.OperationCounter;
import org.junit.jupiter.api.Test;

import java.util.Comparator;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ArrayOperationsTest {

    @Test
    void swapExchangesElementsAndCountsIt() {
        Integer[] data = {1, 2, 3};
        OperationCounter counter = new OperationCounter();

        ArrayOperations.swap(data, 0, 2, counter);

        assertArrayEquals(new Integer[]{3, 2, 1}, data);
        assertEquals(1, counter.getSwaps());
        assertEquals(2, counter.getMoves());
    }

    @Test
    void isSortedDetectsOrderedAndUnorderedArrays() {
        Comparator<Integer> ascending = Comparator.naturalOrder();
        assertTrue(ArrayOperations.isSorted(new Integer[]{}, ascending));
        assertTrue(ArrayOperations.isSorted(new Integer[]{1, 1, 2}, ascending));
        assertFalse(ArrayOperations.isSorted(new Integer[]{2, 1}, ascending));
    }
}
