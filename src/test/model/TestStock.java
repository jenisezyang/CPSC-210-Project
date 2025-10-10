package model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

public class TestStock {
    private Stock testStock;
    
    @BeforeEach
    void runBefore() {
        testStock = new Stock("APPL", "Apple", 250, "NASDAQ", "Technology");
    }

    @Test
    void testConstructor() {
        assertEquals("APPL", testStock.getTicker()); 
        assertEquals("Apple", testStock.getName()); 
        assertEquals(250, testStock.getCurrentPrice()); 
        assertEquals("NASDAQ", testStock.getExchange()); 
        assertEquals("Technology", testStock.getSector());  
    }

    @Test
    void testGetSector() {
        assertEquals("Technology", testStock.getSector());
    }

    @Test
    void testGetTicker() {
        assertEquals("APPL", testStock.getTicker());
    }
}
