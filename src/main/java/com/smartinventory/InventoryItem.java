package com.smartinventory;

import java.util.Objects;

public record InventoryItem(
        String sku,
        String name,
        String category,
        int quantity,
        int reorderLevel,
        double unitPrice,
        double avgDailyUsage) {

    public InventoryItem {
        Objects.requireNonNull(sku, "sku is required");
        Objects.requireNonNull(name, "name is required");
        Objects.requireNonNull(category, "category is required");
        if (quantity < 0 || reorderLevel < 0 || unitPrice < 0 || avgDailyUsage < 0) {
            throw new IllegalArgumentException("Inventory values cannot be negative");
        }
    }

    public boolean isLowStock() {
        return quantity <= reorderLevel;
    }

    public InventoryItem withQuantity(int updatedQuantity) {
        return new InventoryItem(sku, name, category, updatedQuantity, reorderLevel, unitPrice, avgDailyUsage);
    }
}
