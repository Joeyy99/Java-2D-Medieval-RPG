package com.khomsi.game.algorithms.sorting;

import com.khomsi.game.algorithms.ArrayOperations;
import com.khomsi.game.algorithms.metrics.OperationCounter;
import org.junit.jupiter.api.Test;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Shared tests for every sorting algorithm. To test a new algorithm, create a class that
 * extends this one and implement createAlgorithm(). Example:
 *
 * <pre>
 * class BubbleSortTest extends AbstractSortAlgorithmTest {
 *     protected SortAlgorithm&lt;Integer&gt; createAlgorithm() { return new BubbleSort&lt;&gt;(); }
 * }
 * </pre>
 *
 * The checks do not use any built-in Java sort: the result is validated by checking the
 * order and that the same elements are still present.
 */
public abstract class AbstractSortAlgorithmTest {

    private static final Comparator<Integer> ASCENDING = Comparator.naturalOrder();

    protected abstract SortAlgorithm<Integer> createAlgorithm();

    @Test
    void sortsEmptyArray() {
        Integer[] data = {};
        sortAndVerify(data, ASCENDING);
    }

    @Test
    void sortsSingleElement() {
        sortAndVerify(new Integer[]{7}, ASCENDING);
    }

    @Test
    void sortsAlreadySortedArray() {
        sortAndVerify(new Integer[]{1, 2, 3, 4, 5, 6, 7, 8}, ASCENDING);
    }

    @Test
    void sortsReversedArray() {
        sortAndVerify(new Integer[]{9, 8, 7, 6, 5, 4, 3, 2, 1}, ASCENDING);
    }

    @Test
    void sortsRandomArrayWithManyDuplicates() {
        Random random = new Random(42);
        Integer[] data = new Integer[200];
        for (int i = 0; i < data.length; i++) {
            data[i] = random.nextInt(20);
        }
        sortAndVerify(data, ASCENDING);
    }

    @Test
    void sortsLargerRandomArray() {
        Random random = new Random(7);
        Integer[] data = new Integer[1000];
        for (int i = 0; i < data.length; i++) {
            data[i] = random.nextInt(100_000);
        }
        sortAndVerify(data, ASCENDING);
    }

    @Test
    void respectsCustomComparator() {
        Integer[] data = {3, 1, 4, 1, 5, 9, 2, 6};
        sortAndVerify(data, Comparator.<Integer>reverseOrder());
    }

    @Test
    void countsComparisonsWhenSorting() {
        Integer[] data = {5, 4, 3, 2, 1};
        OperationCounter counter = new OperationCounter();
        createAlgorithm().sort(data, ASCENDING, counter);
        assertTrue(counter.getComparisons() > 0, "a sort of 5 elements must compare at least once");
    }

    @Test
    void hasAName() {
        String name = createAlgorithm().getName();
        assertTrue(name != null && !name.isBlank());
    }

    private void sortAndVerify(Integer[] data, Comparator<Integer> comparator) {
        Map<Integer, Integer> before = countOccurrences(data);

        createAlgorithm().sort(data, comparator, new OperationCounter());

        assertTrue(ArrayOperations.isSorted(data, comparator), "array is not sorted");
        assertEquals(before, countOccurrences(data), "elements were lost or duplicated");
    }

    private Map<Integer, Integer> countOccurrences(Integer[] data) {
        Map<Integer, Integer> occurrences = new HashMap<>();
        for (Integer value : data) {
            occurrences.merge(value, 1, Integer::sum);
        }
        return occurrences;
    }
}
