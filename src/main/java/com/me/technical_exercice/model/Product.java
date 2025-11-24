package com.me.technical_exercice.model;

/**
 * Represents the three types of products available in the store.
 */
public enum Product {
    HIGH_END_PHONE("High-end Phone"),
    MID_RANGE_PHONE("Mid-range Phone"),
    LAPTOP("Laptop");

    private final String displayName;

    Product(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}

