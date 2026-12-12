package com.khomsi.game.algorithms.searching;

import com.khomsi.game.algorithms.metrics.OperationCounter;
import org.junit.jupiter.api.Test;

import java.util.Comparator;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

class LinearSearchTest {

    private final Comparator<Integer> natural = Comparator.naturalOrder();
    private final LinearSearch<Integer> search = new LinearSearch<>();

    @Test
    void findsElementAtTheStart() {
        OperationCounter counter = new OperationCounter();
        assertEquals(0, search.search(new Integer[]{7, 3, 9}, 7, natural, counter));
        assertEquals(1, counter.getComparisons());
    }

    @Test
    void findsElementInTheMiddleOfUnsortedData() {
        OperationCounter counter = new OperationCounter();
        assertEquals(3, search.search(new Integer[]{9, 1, 8, 4, 2}, 4, natural, counter));
        assertEquals(4, counter.getComparisons()); // index + 1
    }

    @Test
    void findsElementAtTheEnd() {
        OperationCounter counter = new OperationCounter();
        assertEquals(4, search.search(new Integer[]{9, 1, 8, 4, 2}, 2, natural, counter));
        assertEquals(5, counter.getComparisons());
    }

    @Test
    void returnsMinusOneWhenMissingAfterCheckingEverything() {
        OperationCounter counter = new OperationCounter();
        assertEquals(-1, search.search(new Integer[]{9, 1, 8, 4, 2}, 100, natural, counter));
        assertEquals(5, counter.getComparisons()); // worst case: n comparisons
    }

    @Test
    void handlesEmptyAndSingleElementArrays() {
        OperationCounter counter = new OperationCounter();
        assertEquals(-1, search.search(new Integer[]{}, 1, natural, counter));
        assertEquals(0, counter.getComparisons());
        assertEquals(0, search.search(new Integer[]{5}, 5, natural, counter));
    }

    @Test
    void worksWithStrings() {
        String[] names = {"Sword", "Potion", "Key"};
        LinearSearch<String> stringSearch = new LinearSearch<>();
        assertEquals(2, stringSearch.search(names, "Key", Comparator.naturalOrder(), new OperationCounter()));
    }

    @Test
    void doesNotRequireSortedData() {
        assertFalse(search.requiresSortedData());
    }
}
