package com.demo;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class InventorySyncSystemTest {

    private InventorySyncSystem system;

    @BeforeEach
    void setUp() { 
        system = new InventorySyncSystem(); 
    }

    @Test
    void testAddStockSuccessfully() {
        system.addStock("Screen", 15);
        assertEquals(15, system.getStock("Screen"));
        system.addStock("Screen", 10);
        assertEquals(25, system.getStock("Screen"));
    }

    @Test
    void testSyncStockOverridesCurrentLevel() {
        system.addStock("Keyboard", 30);
        system.syncStock("Keyboard", 50);
        assertEquals(50, system.getStock("Keyboard"));
    }

    @Test
    void testRemoveStockReducesTotal() {
        system.addStock("Tablet", 40);
        system.removeStock("Tablet", 15);
        assertEquals(25, system.getStock("Tablet"));
    }

    @Test
    void testRemoveStockThrowsErrorIfInsufficient() {
        system.addStock("Phone", 10);
        assertThrows(IllegalStateException.class, () -> {
            system.removeStock("Phone", 15);
        });
    }

    @Test
    void testGetStockReturnsZeroForUnknownItem() {
        assertEquals(0, system.getStock("UnknownPart"));
    }
    
    @Test
    void testNegativeStockValuesThrowException() {
        assertThrows(IllegalArgumentException.class, () -> system.addStock("Camera", -5));
        assertThrows(IllegalArgumentException.class, () -> system.syncStock("Camera", -10));
        assertThrows(IllegalArgumentException.class, () -> system.removeStock("Camera", -2));
    }
    
    @Test
    void testEmptyOrNullItemNameThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> system.addStock("", 10));
        assertThrows(IllegalArgumentException.class, () -> system.getStock(null));
    }
}
