package com.khomsi.game.algorithms.sorting;

import com.khomsi.game.algorithms.metrics.OperationCounter;
import org.junit.jupiter.api.Test;

import java.util.Comparator;

import static org.junit.jupiter.api.Assertions.assertEquals;

class BubbleSortTest extends AbstractSortAlgorithmTest {

    private record Item(int key, int order) {
    }

    @Override
    protected SortAlgorithm<Integer> createAlgorithm() {
        return new BubbleSort<>();
    }

    @Test
    void sortedInputNeedsOnePassAndNoSwaps() {
        Integer[] data = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        OperationCounter counter = new OperationCounter();
        new BubbleSort<Integer>().sort(data, Comparator.naturalOrder(), counter);
        assertEquals(9, counter.getComparisons()); // n - 1
        assertEquals(0, counter.getSwaps());
    }

    @Test
    void reversedInputIsTheWorstCase() {
        Integer[] data = {10, 9, 8, 7, 6, 5, 4, 3, 2, 1};
        OperationCounter counter = new OperationCounter();
        new BubbleSort<Integer>().sort(data, Comparator.naturalOrder(), counter);
        assertEquals(45, counter.getComparisons()); // n(n-1)/2
        assertEquals(45, counter.getSwaps());       // every comparison swaps
        assertEquals(90, counter.getMoves());       // a swap is 2 moves
    }

    @Test
    void isStable() {
        Item[] items = {new Item(3, 0), new Item(1, 1), new Item(3, 2), new Item(1, 3), new Item(2, 4)};
        new BubbleSort<Item>().sort(items, Comparator.comparingInt(Item::key), new OperationCounter());
        assertEquals(1, items[0].order());
        assertEquals(3, items[1].order());
        assertEquals(4, items[2].order());
        assertEquals(0, items[3].order());
        assertEquals(2, items[4].order());
    }
}
