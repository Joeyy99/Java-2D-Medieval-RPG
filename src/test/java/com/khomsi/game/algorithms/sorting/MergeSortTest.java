package com.khomsi.game.algorithms.sorting;

import com.khomsi.game.algorithms.metrics.OperationCounter;
import org.junit.jupiter.api.Test;

import java.util.Comparator;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MergeSortTest extends AbstractSortAlgorithmTest {

    private record Item(int key, int order) {
    }

    @Override
    protected SortAlgorithm<Integer> createAlgorithm() {
        return new MergeSort<>();
    }

    @Test
    void neverUsesMoreThanNLogNComparisons() {
        Random random = new Random(1);
        Integer[] data = new Integer[1024];
        for (int i = 0; i < data.length; i++) {
            data[i] = random.nextInt(100_000);
        }
        OperationCounter counter = new OperationCounter();
        new MergeSort<Integer>().sort(data, Comparator.naturalOrder(), counter);
        assertTrue(counter.getComparisons() <= 1024 * 10, "n * log2(n) = 10240");
    }

    @Test
    void doesNotCountSwaps() {
        Integer[] data = {4, 3, 2, 1};
        OperationCounter counter = new OperationCounter();
        new MergeSort<Integer>().sort(data, Comparator.naturalOrder(), counter);
        assertEquals(0, counter.getSwaps()); // merge sort copies, it never swaps
        assertTrue(counter.getMoves() > 0);
    }

    @Test
    void isStable() {
        Item[] items = {new Item(3, 0), new Item(1, 1), new Item(3, 2), new Item(1, 3), new Item(2, 4)};
        new MergeSort<Item>().sort(items, Comparator.comparingInt(Item::key), new OperationCounter());
        assertEquals(1, items[0].order());
        assertEquals(3, items[1].order());
        assertEquals(4, items[2].order());
        assertEquals(0, items[3].order());
        assertEquals(2, items[4].order());
    }
}
