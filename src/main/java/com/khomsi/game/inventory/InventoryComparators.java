package com.khomsi.game.inventory;

import com.khomsi.game.entity.Entity;

import java.util.Comparator;

/**
 * Comparators used to order the items of an inventory.
 *
 * <p>Price and amount ties are broken by name. That makes the final order the same for
 * every sorting algorithm, even for the ones that are not stable.
 */
public final class InventoryComparators {

    private static final Comparator<Entity> BY_NAME = Comparator.comparing((Entity item) -> item.name);

    private InventoryComparators() {
    }

    public static Comparator<Entity> byName() {
        return BY_NAME;
    }

    public static Comparator<Entity> forKey(InventorySortKey key) {
        return switch (key) {
            case NAME -> BY_NAME;
            case PRICE -> Comparator.comparingInt((Entity item) -> item.price).thenComparing(BY_NAME);
            case AMOUNT -> Comparator.comparingInt((Entity item) -> item.amount).thenComparing(BY_NAME);
        };
    }
}
