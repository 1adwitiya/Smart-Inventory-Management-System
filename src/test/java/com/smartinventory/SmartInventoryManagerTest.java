package com.smartinventory;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Map;

import org.junit.jupiter.api.Test;

class SmartInventoryManagerTest {

    @Test
    void shouldCreateDashboardAndLowStockAlerts() {
        SmartInventoryManager manager = new SmartInventoryManager();
        manager.addOrUpdateItem(new InventoryItem("A-100", "Printer", "Electronics", 3, 5, 20000, 0.6));
        manager.addOrUpdateItem(new InventoryItem("B-200", "Desk", "Furniture", 9, 2, 7000, 0.2));

        DashboardSummary summary = manager.getDashboardSummary();

        assertEquals(2, summary.itemCount());
        assertEquals(12, summary.totalUnitsInStock());
        assertEquals(123000, summary.totalInventoryValue());
        assertEquals(1, summary.lowStockItemCount());
        assertEquals(Map.of("Electronics", 3, "Furniture", 9), summary.stockByCategory());
        assertEquals("A-100", manager.getLowStockItems().get(0).sku());
    }

    @Test
    void shouldRecommendRestockUsingLeadTimeDemand() {
        SmartInventoryManager manager = new SmartInventoryManager();
        manager.addOrUpdateItem(new InventoryItem("C-300", "Server Rack", "Infrastructure", 4, 6, 85000, 1.5));

        Map<String, Integer> recommendations = manager.getRestockRecommendations(4);

        assertEquals(8, recommendations.get("C-300"));
    }

    @Test
    void shouldRejectNegativeStockAfterUpdate() {
        SmartInventoryManager manager = new SmartInventoryManager();
        manager.addOrUpdateItem(new InventoryItem("D-400", "Keyboard", "Accessories", 2, 1, 900, 0.3));

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> manager.updateStock("D-400", -3));

        assertEquals("Stock cannot be negative for SKU: D-400", exception.getMessage());
    }
}
