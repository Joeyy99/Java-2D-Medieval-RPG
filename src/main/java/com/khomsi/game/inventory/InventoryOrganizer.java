package com.khomsi.game.inventory;

import com.khomsi.game.algorithms.ArrayOperations;
import com.khomsi.game.algorithms.metrics.OperationCounter;
import com.khomsi.game.algorithms.searching.BinarySearch;
import com.khomsi.game.algorithms.searching.LinearSearch;
import com.khomsi.game.algorithms.sorting.BubbleSort;
import com.khomsi.game.algorithms.sorting.InsertionSort;
import com.khomsi.game.algorithms.sorting.MergeSort;
import com.khomsi.game.algorithms.sorting.QuickSort;
import com.khomsi.game.algorithms.sorting.SelectionSort;
import com.khomsi.game.algorithms.sorting.ShellSort;
import com.khomsi.game.algorithms.sorting.SortAlgorithm;
import com.khomsi.game.entity.Entity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 * Connects the manual sorting and searching algorithms with the player's inventory.
 *
 * <p>It keeps the algorithm currently selected by the player and a short status text that
 * the inventory screen shows (what was sorted, with which algorithm and how many operations
 * it needed). It never changes the game rules: it only reorders the list of items.
 */
public class InventoryOrganizer {

    /** Result of running one algorithm on a copy of the inventory. */
    public record ComparisonResult(String algorithmName, long comparisons, long swaps, long moves) {
    }

    private final List<SortAlgorithm<Entity>> algorithms = List.of(
            new BubbleSort<>(),
            new SelectionSort<>(),
            new InsertionSort<>(),
            new ShellSort<>(),
            new MergeSort<>(),
            new QuickSort<>());

    private final LinearSearch<Entity> linearSearch = new LinearSearch<>();
    private final BinarySearch<Entity> binarySearch = new BinarySearch<>();

    private int selectedAlgorithm = 0;
    private InventorySortKey lastKey = InventorySortKey.NAME;
    private String status = "Ready";

    public String getSelectedAlgorithmName() {
        return algorithms.get(selectedAlgorithm).getName();
    }

    /** Text shown at the bottom of the inventory tools window. */
    public String getStatus() {
        return status;
    }

    public void selectNextAlgorithm() {
        selectedAlgorithm = (selectedAlgorithm + 1) % algorithms.size();
        status = "Using " + getSelectedAlgorithmName();
    }

    /** Sorts the inventory in place with the selected algorithm and returns the operation counts. */
    public OperationCounter sort(List<Entity> inventory, InventorySortKey key) {
        OperationCounter counter = new OperationCounter();
        sortWith(algorithms.get(selectedAlgorithm), inventory, key, counter);
        lastKey = key;
        status = capitalize(key.label()) + ": " + counter.getComparisons() + " cmp, "
                + counter.getSwaps() + " swp, " + counter.getMoves() + " mov";
        return counter;
    }

    /**
     * Runs every algorithm on its own copy of the same data and prints a table to the console.
     * The real inventory is not modified. Uses the key of the last sort (name by default).
     *
     * <p>The copy is shuffled with a fixed seed first: an inventory that is already sorted would
     * only show the best case of every algorithm, and the fixed seed keeps the result repeatable.
     */
    public List<ComparisonResult> compareAll(List<Entity> inventory) {
        List<Entity> scrambled = new ArrayList<>(inventory);
        Collections.shuffle(scrambled, new Random(42));

        List<ComparisonResult> results = new ArrayList<>();
        for (SortAlgorithm<Entity> algorithm : algorithms) {
            List<Entity> copy = new ArrayList<>(scrambled); // same data for every algorithm
            OperationCounter counter = new OperationCounter();
            sortWith(algorithm, copy, lastKey, counter);
            results.add(new ComparisonResult(algorithm.getName(),
                    counter.getComparisons(), counter.getSwaps(), counter.getMoves()));
        }
        printTable(results, inventory.size());
        status = "Compared 6 sorts (console)";
        return results;
    }

    /**
     * Looks for an item by name. If the inventory is sorted by name it uses Binary Search,
     * otherwise Linear Search (Binary Search would not be reliable on unsorted data).
     *
     * @return the index of the item, or -1 if it is not in the inventory
     */
    public int find(List<Entity> inventory, String itemName) {
        Entity[] items = inventory.toArray(new Entity[0]);
        boolean sortedByName = ArrayOperations.isSorted(items, InventoryComparators.byName());
        OperationCounter counter = new OperationCounter();

        int index;
        String algorithmName;
        if (sortedByName) {
            index = binarySearch.search(items, probe(itemName), InventoryComparators.byName(), counter);
            algorithmName = "Binary";
        } else {
            index = linearSearch.search(items, probe(itemName), InventoryComparators.byName(), counter);
            algorithmName = "Linear";
        }
        if (index >= 0) {
            status = itemName + " at slot " + (index + 1) + " (" + algorithmName + ", "
                    + counter.getComparisons() + " cmp)";
        } else {
            status = itemName + " not found (" + algorithmName + ", " + counter.getComparisons() + " cmp)";
        }
        return index;
    }

    /**
     * Linear search by exact name. Used by Player.searchItemInventory, so the game uses the
     * project's LinearSearch instead of its own loop.
     *
     * @return the index of the first item with that name, or -1 if there is none
     */
    public static int indexOfName(List<Entity> inventory, String itemName) {
        Entity[] items = inventory.toArray(new Entity[0]);
        return new LinearSearch<Entity>().search(items, probe(itemName),
                InventoryComparators.byName(), new OperationCounter());
    }

    /** A throw-away item that only carries the name we are looking for. */
    private static Entity probe(String itemName) {
        Entity probe = new Entity(null);
        probe.name = itemName;
        return probe;
    }

    private void sortWith(SortAlgorithm<Entity> algorithm, List<Entity> inventory,
                          InventorySortKey key, OperationCounter counter) {
        Entity[] items = inventory.toArray(new Entity[0]);
        algorithm.sort(items, InventoryComparators.forKey(key), counter);
        for (int i = 0; i < items.length; i++) {
            inventory.set(i, items[i]);
        }
    }

    private void printTable(List<ComparisonResult> results, int itemCount) {
        System.out.println();
        System.out.println("Inventory sort comparison (" + itemCount + " items, shuffled copy, by " + lastKey.label() + ")");
        System.out.printf("%-16s %12s %8s %8s%n", "Algorithm", "Comparisons", "Swaps", "Moves");
        for (ComparisonResult r : results) {
            System.out.printf("%-16s %12d %8d %8d%n", r.algorithmName(), r.comparisons(), r.swaps(), r.moves());
        }
    }

    private String capitalize(String text) {
        return Character.toUpperCase(text.charAt(0)) + text.substring(1);
    }
}
