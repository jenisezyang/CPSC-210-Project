package model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestStock {
    private Stock testStock;
    
    @BeforeEach
    void runBefore() {
        testStock = new Stock("AAPL", "Apple", 250, "NASDAQ", "Technology");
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
}
