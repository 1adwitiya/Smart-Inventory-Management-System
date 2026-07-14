package com.smartinventory;

import java.util.Map;

public class App {
    public static void main(String[] args) {
        SmartInventoryManager manager = new SmartInventoryManager();

        manager.addOrUpdateItem(new InventoryItem("LAP-001", "Laptop", "Electronics", 8, 10, 75000, 1.2));
        manager.addOrUpdateItem(new InventoryItem("MOU-002", "Wireless Mouse", "Electronics", 45, 15, 1200, 3.5));
        manager.addOrUpdateItem(new InventoryItem("CHA-003", "Office Chair", "Furniture", 5, 6, 6000, 0.8));

        DashboardSummary summary = manager.getDashboardSummary();
        System.out.println("=== Smart Inventory Dashboard ===");
        System.out.println("Total SKUs: " + summary.itemCount());
        System.out.println("Units in stock: " + summary.totalUnitsInStock());
        System.out.printf("Inventory value: %.2f%n", summary.totalInventoryValue());
        System.out.println("Low stock items: " + summary.lowStockItemCount());
        System.out.println("Stock by category: " + summary.stockByCategory());

        System.out.println("\n=== Low Stock Alerts ===");
        manager.getLowStockItems().forEach(item ->
                System.out.printf("ALERT: %s (%s) at %d units (reorder level: %d)%n",
                        item.name(), item.sku(), item.quantity(), item.reorderLevel()));

        System.out.println("\n=== Smart Restock Recommendations (7-day lead time) ===");
        Map<String, Integer> recommendations = manager.getRestockRecommendations(7);
        recommendations.forEach((sku, qty) -> System.out.printf("%s -> reorder %d units%n", sku, qty));
    }
}
