package model;

import org.junit.jupiter.api.Test;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

@ExcludeFromJacocoGeneratedReport
public class TestPortfolio {
    private Portfolio testPortfolio;

    @BeforeEach
    void runBefore() {
        testPortfolio = new Portfolio(); 
    }

    @Test
    public void testConstructor() {
        assertEquals(0, testPortfolio.getHoldings().size());
    }

    // @Test
    // public void testGetHoldings() {
    //     assertEquals(testPortfolio.holdings, testPortfolio.getHoldings());
    // }

    @Test
    public void testNewStock() {
        assertEquals(0, testPortfolio.getHoldings().size());
        testPortfolio.buyNewStock("NVDA", "Nvdia", 180, 10, "NASDAQ", "Technology"); 
        assertEquals(1, testPortfolio.getHoldings().size());       
    }

    @Test
    public void testHoldingByName() {
        testPortfolio.buyNewStock("NVDA", "Nvdia", 180, 10, "Technology", "NASDAQ");
        Holding holding = testPortfolio.getHoldingByName("NVDA"); 
        assertEquals("NVDA", holding.getStock().getTicker());
        assertEquals(10, holding.getShares());
        assertEquals(180, holding.getAvgCost());
        assertNull(testPortfolio.getHoldingByName("APPL"));
    }

    @Test
    public void testBuy() {
        testPortfolio.buyNewStock("NVDA", "Nvdia", 180, 10, "Technology", "NASDAQ");
        testPortfolio.buy("NVDA", 200, 10);
        Holding h = testPortfolio.getHoldingByName("NVDA");
        assertEquals(20, h.getShares());
        assertEquals((200 * 10 + 180 * 10) / h.getShares(), h.getAvgCost());
    }

    @Test
    public void testSell() {
        testPortfolio.buyNewStock("NVDA", "Nvdia", 180, 10, "Technology", "NASDAQ");
        testPortfolio.sell("NVDA", 210, 8);
        Holding h = testPortfolio.getHoldingByName("NVDA");
        assertEquals(2, h.getShares());
        assertEquals(180, h.getAvgCost());
    }

    @Test
    public void testUnrealizedPL() {
        testPortfolio.buyNewStock("NVDA", "Nvdia", 180, 10, "Technology", "NASDAQ");
        testPortfolio.buy("NVDA", 190, 10);
        assertEquals(100, testPortfolio.totalUnrealizedPL()); 
    }

    @Test
    public void testTopMover() {
        testPortfolio.buyNewStock("NVDA", "Nvdia", 180, 10, "Technology", "NASDAQ");
        testPortfolio.buyNewStock("NFLX", "Netflix", 1000, 3, "Communication Servicees", "NASDAQ");
        testPortfolio.buyNewStock("TSLA", "Tesla", 430, 10, "Consumer Discretionary", "NASDAQ"); 
        testPortfolio.getHoldingByName("TSLA").getStock().setCurrentPrice(530);
        testPortfolio.getHoldingByName("NFLX").getStock().setCurrentPrice(900);
        testPortfolio.getHoldingByName("NVDA").getStock().setCurrentPrice(150);
        Holding h = testPortfolio.topMover();
        assertNotNull(h);
        assertEquals(testPortfolio.getHoldingByName("TSLA"), testPortfolio.topMover());
    }

}
