package com.khomsi.game.inventory;

import com.khomsi.game.entity.Entity;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class InventoryOrganizerTest {

    /** Creates an item without a GameManager: the organizer only needs name, price and amount. */
    private Entity item(String name, int price, int amount) {
        Entity item = new Entity(null);
        item.name = name;
        item.price = price;
        item.amount = amount;
        return item;
    }

    private List<Entity> sampleInventory() {
        List<Entity> inventory = new ArrayList<>();
        inventory.add(item("Sword", 100, 1));
        inventory.add(item("Potion", 20, 5));
        inventory.add(item("Key", 0, 1));
        inventory.add(item("Lantern", 20, 1));
        inventory.add(item("Axe", 75, 1));
        inventory.add(item("Magic Necklace", 300, 2));
        return inventory;
    }

    private List<String> names(List<Entity> inventory) {
        List<String> names = new ArrayList<>();
        for (Entity entity : inventory) {
            names.add(entity.name);
        }
        return names;
    }

    @Test
    void everyAlgorithmSortsByNameTheSameWay() {
        InventoryOrganizer organizer = new InventoryOrganizer();
        for (int i = 0; i < 6; i++) {
            List<Entity> inventory = sampleInventory();
            organizer.sort(inventory, InventorySortKey.NAME);
            assertEquals(List.of("Axe", "Key", "Lantern", "Magic Necklace", "Potion", "Sword"),
                    names(inventory), organizer.getSelectedAlgorithmName());
            organizer.selectNextAlgorithm();
        }
    }

    @Test
    void sortsByPriceAndBreaksTiesByName() {
        InventoryOrganizer organizer = new InventoryOrganizer();
        for (int i = 0; i < 6; i++) {
            List<Entity> inventory = sampleInventory();
            organizer.sort(inventory, InventorySortKey.PRICE);
            // Lantern and Potion both cost 20: the name decides
            assertEquals(List.of("Key", "Lantern", "Potion", "Axe", "Sword", "Magic Necklace"),
                    names(inventory), organizer.getSelectedAlgorithmName());
            organizer.selectNextAlgorithm();
        }
    }

    @Test
    void sortsByAmount() {
        InventoryOrganizer organizer = new InventoryOrganizer();
        List<Entity> inventory = sampleInventory();
        organizer.sort(inventory, InventorySortKey.AMOUNT);
        assertEquals(List.of("Axe", "Key", "Lantern", "Sword", "Magic Necklace", "Potion"), names(inventory));
    }

    @Test
    void sortingKeepsTheSameItemObjects() {
        InventoryOrganizer organizer = new InventoryOrganizer();
        List<Entity> inventory = sampleInventory();
        Entity sword = inventory.get(0);
        organizer.sort(inventory, InventorySortKey.NAME);
        assertEquals(6, inventory.size());
        assertTrue(inventory.contains(sword), "the very same object must still be in the inventory");
        assertEquals(1, inventory.stream().filter(e -> e == sword).count());
    }

    @Test
    void selectNextAlgorithmCyclesThroughAllSixAndComesBack() {
        InventoryOrganizer organizer = new InventoryOrganizer();
        assertEquals("Bubble Sort", organizer.getSelectedAlgorithmName());
        List<String> seen = new ArrayList<>();
        for (int i = 0; i < 6; i++) {
            organizer.selectNextAlgorithm();
            seen.add(organizer.getSelectedAlgorithmName());
        }
        assertEquals(List.of("Selection Sort", "Insertion Sort", "Shell Sort", "Merge Sort", "Quick Sort",
                "Bubble Sort"), seen);
    }

    @Test
    void compareAllRunsSixAlgorithmsWithoutChangingTheInventory() {
        InventoryOrganizer organizer = new InventoryOrganizer();
        List<Entity> inventory = sampleInventory();
        List<String> before = names(inventory);

        List<InventoryOrganizer.ComparisonResult> results = organizer.compareAll(inventory);

        assertEquals(6, results.size());
        assertEquals(before, names(inventory));
        for (InventoryOrganizer.ComparisonResult result : results) {
            assertTrue(result.comparisons() > 0, result.algorithmName());
        }
    }

    @Test
    void findUsesLinearSearchWhenInventoryIsNotSortedByName() {
        InventoryOrganizer organizer = new InventoryOrganizer();
        List<Entity> inventory = sampleInventory();
        int index = organizer.find(inventory, "Key");
        assertEquals(2, index);
        assertTrue(organizer.getStatus().contains("Linear"), organizer.getStatus());
    }

    @Test
    void findUsesBinarySearchWhenInventoryIsSortedByName() {
        InventoryOrganizer organizer = new InventoryOrganizer();
        List<Entity> inventory = sampleInventory();
        organizer.sort(inventory, InventorySortKey.NAME);
        int index = organizer.find(inventory, "Key");
        assertEquals(1, index);
        assertTrue(organizer.getStatus().contains("Binary"), organizer.getStatus());
    }

    @Test
    void findReturnsMinusOneWhenTheItemIsMissing() {
        InventoryOrganizer organizer = new InventoryOrganizer();
        assertEquals(-1, organizer.find(sampleInventory(), "Dragon Egg"));
        assertTrue(organizer.getStatus().contains("not found"));
    }

    @Test
    void indexOfNameMatchesTheOriginalLoopBehaviour() {
        List<Entity> inventory = sampleInventory();
        inventory.add(item("Key", 0, 1)); // a second key: the first one must win
        assertEquals(2, InventoryOrganizer.indexOfName(inventory, "Key"));
        assertEquals(-1, InventoryOrganizer.indexOfName(inventory, "key")); // exact match, like equals()
        assertEquals(-1, InventoryOrganizer.indexOfName(new ArrayList<>(), "Key"));
    }
}
