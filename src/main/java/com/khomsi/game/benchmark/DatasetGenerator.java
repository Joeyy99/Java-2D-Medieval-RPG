package com.khomsi.game.benchmark;

import java.util.Random;

/**
 * Creates the test arrays for the benchmark. The same (type, size, seed) always produces
 * the same array, so every algorithm can be tested with exactly the same data.
 */
public class DatasetGenerator {

    public Integer[] generate(DatasetType type, int size, long seed) {
        Random random = new Random(seed);
        Integer[] data = new Integer[size];

        switch (type) {
            case SORTED -> fillAscending(data);
            case REVERSED -> {
                for (int i = 0; i < size; i++) {
                    data[i] = size - 1 - i;
                }
            }
            case RANDOM -> {
                for (int i = 0; i < size; i++) {
                    data[i] = random.nextInt(size * 10);
                }
            }
            case REPEATED -> {
                // About size / 10 different values, so each value appears around 10 times
                int distinctValues = Math.max(2, size / 10);
                for (int i = 0; i < size; i++) {
                    data[i] = random.nextInt(distinctValues);
                }
            }
            case NEARLY_SORTED -> {
                fillAscending(data);
                shuffleSomePositions(data, random);
            }
        }
        return data;
    }

    private void fillAscending(Integer[] data) {
        for (int i = 0; i < data.length; i++) {
            data[i] = i;
        }
    }

    /** Swaps about 5% of the positions (at least one pair) with random partners. */
    private void shuffleSomePositions(Integer[] data, Random random) {
        if (data.length < 2) {
            return;
        }
        int swaps = Math.max(1, data.length / 20);
        for (int s = 0; s < swaps; s++) {
            int i = random.nextInt(data.length);
            int j = random.nextInt(data.length);
            while (j == i) {
                j = random.nextInt(data.length);
            }
            Integer temp = data[i];
            data[i] = data[j];
            data[j] = temp;
        }
    }
}
