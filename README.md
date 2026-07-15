# Smart Inventory Management System

A Java-based smart inventory management application that tracks stock, highlights low-stock risk, and provides a dashboard view for quick decisions.

## Features
- Manage inventory items with SKU, category, quantity, reorder level, unit price, and average daily usage.
- Dashboard summary with:
  - total SKUs
  - total units in stock
  - total inventory value
  - low-stock item count
  - stock grouped by category
- Low-stock alerts whenever quantity is at or below reorder level.
- Smart restock recommendations based on lead-time demand forecasting.

## Build and Run
```bash
mvn test
mvn -DskipTests exec:java -Dexec.mainClass=com.smartinventory.App
```

## Project Structure
- `SmartInventoryManager` – inventory operations and smart analytics
- `InventoryItem` – inventory item model
- `DashboardSummary` – dashboard data model
- `SmartInventoryManagerTest` – focused unit tests for inventory logic
