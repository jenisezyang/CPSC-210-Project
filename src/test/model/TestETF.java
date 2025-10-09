package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TestETF {
    private ETF testETF; 

    @BeforeEach
    void runBefore(){ 
        testETF = new ETF("SPY", "SPRD S&P 500 ETF Trust", 670, "NYSE", "S&P 500", 0.09);
    }

    @Test
    void testConstructor(){
        assertEquals("SPY", testETF.getTicker()); 
        assertEquals("SPRD S&P 500 ETF Trust", testETF.getName()); 
        assertEquals(670, testETF.getCurrentPrice()); 
        assertEquals("NYSE", testETF.getIndex()); 
        assertEquals("S&P 500", testETF.getIndex()); 
        assertEquals(0.09, testETF.getMerRatio()); 
    }

    @Test
    void testGetIndex(){
        assertEquals("NYSE", testETF.getIndex());
    }

    @Test
    void testGetMerRatio(){
        assertEquals("0.09", testETF.getMerRatio()); 
    }

}

