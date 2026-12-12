package com.khomsi.game.inventory;

import com.khomsi.game.entity.Entity;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class InventoryComparatorsTest {

    private Entity item(String name, int price, int amount) {
        Entity item = new Entity(null);
        item.name = name;
        item.price = price;
        item.amount = amount;
        return item;
    }

    @Test
    void byNameIsAlphabeticalAndExact() {
        assertTrue(InventoryComparators.byName().compare(item("Axe", 0, 1), item("Key", 0, 1)) < 0);
        assertEquals(0, InventoryComparators.byName().compare(item("Key", 1, 1), item("Key", 9, 9)));
    }

    @Test
    void byPriceUsesNameWhenPricesAreEqual() {
        assertTrue(InventoryComparators.forKey(InventorySortKey.PRICE)
                .compare(item("Potion", 20, 1), item("Lantern", 20, 1)) > 0);
        assertTrue(InventoryComparators.forKey(InventorySortKey.PRICE)
                .compare(item("Sword", 10, 1), item("Axe", 20, 1)) < 0);
    }

    @Test
    void byAmountUsesNameWhenAmountsAreEqual() {
        assertTrue(InventoryComparators.forKey(InventorySortKey.AMOUNT)
                .compare(item("Axe", 5, 3), item("Key", 1, 3)) < 0);
        assertTrue(InventoryComparators.forKey(InventorySortKey.AMOUNT)
                .compare(item("Axe", 5, 4), item("Key", 1, 3)) > 0);
    }
}
