package com.khomsi.game.benchmark;

import com.khomsi.game.algorithms.ArrayOperations;
import org.junit.jupiter.api.Test;

import java.util.Comparator;
import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class DatasetGeneratorTest {

    private final DatasetGenerator generator = new DatasetGenerator();
    private final Comparator<Integer> ascending = Comparator.naturalOrder();

    @Test
    void generatesTheRequestedSizeForEveryType() {
        for (DatasetType type : DatasetType.values()) {
            for (int size : new int[]{10, 100, 1000, 10_000}) {
                assertEquals(size, generator.generate(type, size, 1L).length);
            }
        }
    }

    @Test
    void sortedDataIsAscending() {
        assertTrue(ArrayOperations.isSorted(generator.generate(DatasetType.SORTED, 100, 1L), ascending));
    }

    @Test
    void reversedDataIsStrictlyDescending() {
        Integer[] data = generator.generate(DatasetType.REVERSED, 100, 1L);
        for (int i = 1; i < data.length; i++) {
            assertTrue(data[i - 1] > data[i]);
        }
    }

    @Test
    void randomDataIsNotSorted() {
        assertFalse(ArrayOperations.isSorted(generator.generate(DatasetType.RANDOM, 100, 1L), ascending));
    }

    @Test
    void repeatedDataUsesFewDistinctValues() {
        Set<Integer> distinct = new HashSet<>(java.util.Arrays.asList(
                generator.generate(DatasetType.REPEATED, 1000, 1L)));
        assertTrue(distinct.size() <= 100, "at most size / 10 distinct values");
    }

    @Test
    void nearlySortedDataKeepsMostElementsInPlace() {
        Integer[] data = generator.generate(DatasetType.NEARLY_SORTED, 1000, 1L);
        int inPlace = 0;
        for (int i = 0; i < data.length; i++) {
            if (data[i] == i) {
                inPlace++;
            }
        }
        assertTrue(inPlace >= 850, "only about 5% of positions are swapped");
        assertFalse(ArrayOperations.isSorted(data, ascending));
    }

    @Test
    void smallNearlySortedDataIsNotPerfectlySorted() {
        for (long seed = 1; seed <= 20; seed++) {
            Integer[] data = generator.generate(DatasetType.NEARLY_SORTED, 10, seed);
            assertFalse(ArrayOperations.isSorted(data, ascending), "seed " + seed);
        }
    }

    @Test
    void sameSeedGivesSameDataAndDifferentSeedGivesDifferentData() {
        Integer[] a = generator.generate(DatasetType.RANDOM, 100, 42L);
        Integer[] b = generator.generate(DatasetType.RANDOM, 100, 42L);
        Integer[] c = generator.generate(DatasetType.RANDOM, 100, 43L);
        assertArrayEquals(a, b);
        assertFalse(java.util.Arrays.equals(a, c));
    }
}
