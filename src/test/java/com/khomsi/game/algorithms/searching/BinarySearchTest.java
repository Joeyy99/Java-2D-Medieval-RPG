package com.khomsi.game.algorithms.searching;

import com.khomsi.game.algorithms.metrics.OperationCounter;
import org.junit.jupiter.api.Test;

import java.util.Comparator;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BinarySearchTest {

    private final Comparator<Integer> natural = Comparator.naturalOrder();
    private final BinarySearch<Integer> search = new BinarySearch<>();

    private Integer[] oneTo(int n) {
        Integer[] data = new Integer[n];
        for (int i = 0; i < n; i++) {
            data[i] = i + 1;
        }
        return data;
    }

    @Test
    void findsTheMiddleElementWithOneComparison() {
        OperationCounter counter = new OperationCounter();
        assertEquals(7, search.search(oneTo(15), 8, natural, counter));
        assertEquals(1, counter.getComparisons());
    }

    @Test
    void findsFirstAndLastElements() {
        OperationCounter first = new OperationCounter();
        OperationCounter last = new OperationCounter();
        assertEquals(0, search.search(oneTo(15), 1, natural, first));
        assertEquals(14, search.search(oneTo(15), 15, natural, last));
        assertEquals(4, first.getComparisons());
        assertEquals(4, last.getComparisons());
    }

    @Test
    void returnsMinusOneWhenMissing() {
        OperationCounter counter = new OperationCounter();
        assertEquals(-1, search.search(oneTo(15), 0, natural, counter));
        assertEquals(-1, search.search(oneTo(15), 16, natural, counter));
    }

    @Test
    void neverNeedsMoreThanLog2NPlusOneComparisons() {
        OperationCounter counter = new OperationCounter();
        search.search(oneTo(1023), 5000, natural, counter); // missing: worst case
        assertTrue(counter.getComparisons() <= 10, "log2(1023) is about 10");
    }

    @Test
    void handlesEmptyAndSingleElementArrays() {
        OperationCounter counter = new OperationCounter();
        assertEquals(-1, search.search(new Integer[]{}, 1, natural, counter));
        assertEquals(0, counter.getComparisons());
        assertEquals(0, search.search(new Integer[]{5}, 5, natural, counter));
        assertEquals(-1, search.search(new Integer[]{5}, 6, natural, counter));
    }

    @Test
    void findsEveryElementOfALargeSortedArray() {
        Integer[] data = oneTo(500);
        for (int value = 1; value <= 500; value++) {
            assertEquals(value - 1, search.search(data, value, natural, new OperationCounter()));
        }
    }

    @Test
    void worksWithStringsSortedByName() {
        String[] names = {"Axe", "Key", "Potion", "Sword"};
        BinarySearch<String> stringSearch = new BinarySearch<>();
        assertEquals(2, stringSearch.search(names, "Potion", Comparator.naturalOrder(), new OperationCounter()));
    }

    @Test
    void requiresSortedData() {
        assertTrue(search.requiresSortedData());
    }
}
