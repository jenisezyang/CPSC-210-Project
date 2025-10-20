package model;

import org.junit.jupiter.api.Test;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

@ExcludeFromJacocoGeneratedReport
public class TestHolding {
    private Holding testHolding;
    private Stock testStock;

    @BeforeEach
    void runBefore() {
        testStock = new Stock("AAPL", "Apple", 250, "NASDAQ", "Technology");
        testHolding = new Holding(testStock, testStock.getCurrentPrice(), 10); 
    }

    @Test
    void testConstructor() {
        assertEquals(testStock, testHolding.getStock());
        assertEquals(250, testHolding.getAvgCost());
        assertEquals(10, testHolding.getShares());
    }

    @Test
    void testBuy() {
        testHolding.buy(260, 10);
        assertEquals(20, testHolding.getShares());
        assertEquals(255, testHolding.getAvgCost()); 
    }

    @Test
    void testSell() {
        testHolding.sell(270, 5);
        assertEquals(5, testHolding.getShares());
        assertEquals(250, testHolding.getAvgCost());
    }

    @Test
    void testMarketValue() {
        assertEquals(3000, testHolding.marketValue(300));
    }

    @Test
    void testUnrealizedPL() {
        assertEquals(500, testHolding.unrealizedPL(300, 250));
    }

    @Test
    void testPercentReturn() {
        assertEquals(20, testHolding.percentReturn(300, 250));
    }

    @Test
    void testSetShares() {
        testHolding.setShares(20);
        assertEquals(20, testHolding.getShares());
    }

    @Test
    void testSetAvgCost() {
        testHolding.setAvgCost(1000);
        assertEquals(1000, testHolding.getAvgCost());
    }




}
