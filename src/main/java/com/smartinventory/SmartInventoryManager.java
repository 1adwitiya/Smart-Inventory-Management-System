package com.smartinventory;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class SmartInventoryManager {
    private final Map<String, InventoryItem> inventory = new LinkedHashMap<>();

    public void addOrUpdateItem(InventoryItem item) {
        inventory.put(item.sku(), item);
    }

    public void updateStock(String sku, int quantityDelta) {
        InventoryItem existing = inventory.get(sku);
        if (existing == null) {
            throw new IllegalArgumentException("Unknown SKU: " + sku);
        }

        int updatedQuantity = existing.quantity() + quantityDelta;
        if (updatedQuantity < 0) {
            throw new IllegalArgumentException("Stock cannot be negative for SKU: " + sku);
        }

        inventory.put(sku, existing.withQuantity(updatedQuantity));
    }

    public List<InventoryItem> getLowStockItems() {
        return inventory.values().stream()
                .filter(InventoryItem::isLowStock)
                .toList();
    }

    public DashboardSummary getDashboardSummary() {
        int totalUnits = inventory.values().stream().mapToInt(InventoryItem::quantity).sum();
        double totalValue = inventory.values().stream()
                .mapToDouble(item -> item.quantity() * item.unitPrice())
                .sum();
        int lowStockCount = getLowStockItems().size();
        Map<String, Integer> stockByCategory = inventory.values().stream()
                .collect(Collectors.groupingBy(
                        InventoryItem::category,
                        LinkedHashMap::new,
                        Collectors.summingInt(InventoryItem::quantity)));

        return new DashboardSummary(inventory.size(), totalUnits, totalValue, lowStockCount, stockByCategory);
    }

    public Map<String, Integer> getRestockRecommendations(int leadTimeInDays) {
        if (leadTimeInDays < 0) {
            throw new IllegalArgumentException("Lead time cannot be negative");
        }

        Map<String, Integer> recommendations = new LinkedHashMap<>();
        for (InventoryItem item : inventory.values()) {
            int demandDuringLeadTime = (int) Math.ceil(item.avgDailyUsage() * leadTimeInDays);
            int targetStock = item.reorderLevel() + demandDuringLeadTime;
            int recommendation = Math.max(0, targetStock - item.quantity());
            recommendations.put(item.sku(), recommendation);
        }
        return recommendations;
    }

    public Map<String, InventoryItem> getInventorySnapshot() {
        return Collections.unmodifiableMap(inventory);
    }
}
