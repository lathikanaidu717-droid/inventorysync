package com.demo;

import java.util.HashMap;
import java.util.Map;

public class InventorySyncSystem {

    private Map<String, Integer> inventory;

    public InventorySyncSystem() {
        this.inventory = new HashMap<>();
    }

    public void addStock(String item, int quantity) {
        if (item == null || item.trim().isEmpty()) {
            throw new IllegalArgumentException("Item name cannot be empty");
        }
        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative");
        }
        inventory.put(item, inventory.getOrDefault(item, 0) + quantity);
    }

    public void syncStock(String item, int exactQuantity) {
        if (item == null || item.trim().isEmpty()) {
            throw new IllegalArgumentException("Item name cannot be empty");
        }
        if (exactQuantity < 0) {
            throw new IllegalArgumentException("Stock level cannot be negative");
        }
        inventory.put(item, exactQuantity);
    }

    public void removeStock(String item, int quantity) {
        if (item == null || item.trim().isEmpty()) {
            throw new IllegalArgumentException("Item name cannot be empty");
        }
        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative");
        }
        
        int currentStock = getStock(item);
        if (currentStock < quantity) {
            throw new IllegalStateException("Insufficient stock error for item: " + item);
        }
        
        inventory.put(item, currentStock - quantity);
    }

    public int getStock(String item) {
        if (item == null || item.trim().isEmpty()) {
            throw new IllegalArgumentException("Item name cannot be empty");
        }
        return inventory.getOrDefault(item, 0);
    }

    public static void main(String[] args) {
        System.out.println("=== Warehouse Inventory Sync System ===");
        InventorySyncSystem system = new InventorySyncSystem();
        
        system.addStock("Laptop", 50);
        system.addStock("Mouse", 200);
        
        System.out.println("Laptop stock: " + system.getStock("Laptop"));
        
        system.removeStock("Laptop", 10);
        System.out.println("Laptop stock after fulfillment: " + system.getStock("Laptop"));
        
        system.syncStock("Mouse", 210);
        System.out.println("Mouse stock synced from warehouse: " + system.getStock("Mouse"));
    }
}
