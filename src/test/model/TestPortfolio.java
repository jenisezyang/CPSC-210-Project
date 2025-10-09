package model;

import org.junit.Test;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.*;

public class TestPortfolio {
    private Portfolio testPortfolio;
    private Holding holding1;
    private Holding holding2; 
    private Stock NVDA;
    private Stock TSLA; 

    @BeforeEach
    void runBefore() {
        NVDA = new Stock("NVDA", "Nvdia", 180, "NASDAQ", "Technology"); 
        TSLA = new Stock("TSLA", "Tesla", 430, "NASDAQ", "Consumer Discretionary"); 
        holding1 = new Holding(NVDA, 180, 10); 
        holding2 = new Holding(TSLA, 430, 15); 
        testPortfolio = new Portfolio(); 
    }

    @Test
    void testConstructor() {
        assertEquals(0, testPortfolio.holdings.size());
    }

    @Test
    void testNewStock() {
        assertEquals(0, testPortfolio.holdings.size());
        testPortfolio.buyNewStock("NVDA", "Nvdia", 180, 10, "NASDAQ", "Technology"); 
        assertEquals(1, testPortfolio.holdings.size());       
    }

    @Test
    void testHoldingByName() {
        testPortfolio.buyNewStock("NVDA", "Nvdia", 180, 10, "Technology", "NASDAQ");
        assertEquals(NVDA, testPortfolio.getHoldingByName("NVDA"));
    }

    @Test
    void testBuy() {
        testPortfolio.buy(NVDA, 200, 10);
        Holding h = testPortfolio.getHoldingByName("NVDA");
        assertEquals(10, h.getShares());
        assertEquals(200*10, h.getAvgCost());
    }

    @Test
    void testSell() {
        testPortfolio.buyNewStock("NVDA", "Nvdia", 180, 10, "Technology", "NASDAQ");
        testPortfolio.sell(NVDA, 210, 8);
        Holding h = testPortfolio.getHoldingByName("NVDA");
        assertEquals(2, h.getShares());
        assertEquals(2*180, h.getAvgCost());
    }

    @Test
    void testSellAll() {
        testPortfolio.buyNewStock("NVDA", "Nvdia", 180, 10, "Technology", "NASDAQ");
        testPortfolio.sell(NVDA, 210, 10);
        Holding h = testPortfolio.getHoldingByName("NVDA");
        assertNull(testPortfolio.getHoldingByName("NVDA"));
        assertEquals(0,testPortfolio.holdings.size());
    }

    @Test
    void testUnrealizedPL() {
        assertEquals(-500, testPortfolio.totalUnrealizedPL()); 
    }

    @Test
    void testTopMover() {
        testPortfolio.buyNewStock("TSLA", "Tesla", 430, 10, "Consumer Discretionary", "NASDAQ"); 
        testPortfolio.getHoldingByName("TSLA").getStock().setCurrentPrice(530);
        testPortfolio.getHoldingByName("NVDA").getStock().setCurrentPrice(150);
        Holding h = testPortfolio.topMover();
        assertNotNull(h);
        assertEquals("TSLA", testPortfolio.topMover());
    }

}
