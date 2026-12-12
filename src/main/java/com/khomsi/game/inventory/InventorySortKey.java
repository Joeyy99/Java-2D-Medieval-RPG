package com.khomsi.game.inventory;

/** The attributes by which the player's inventory can be sorted. */
public enum InventorySortKey {
    NAME("name"),
    PRICE("price"),
    AMOUNT("amount");

    private final String label;

    InventorySortKey(String label) {
        this.label = label;
    }

    /** Short lower-case name shown to the player (for example "price"). */
    public String label() {
        return label;
    }
}
