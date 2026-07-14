package com.smartinventory;

import java.util.Map;

public record DashboardSummary(
        int itemCount,
        int totalUnitsInStock,
        double totalInventoryValue,
        int lowStockItemCount,
        Map<String, Integer> stockByCategory) {
}
