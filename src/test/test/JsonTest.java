package test;

import static org.junit.jupiter.api.Assertions.*;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;
import model.Holding;

// Referenced from the JsonSerialization Demo
// https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo

@ExcludeFromJacocoGeneratedReport
public class JsonTest {
    protected void checkHolding(String ticker, String name, String exchange, 
                                String sector, double currentPrice, double avgCost, int shares, Holding h) {
        assertNotNull(h);
        assertEquals(ticker, h.getStock().getTicker());
        assertEquals(name, h.getStock().getName());
        assertEquals(exchange, h.getStock().getExchange());
        assertEquals(sector, h.getStock().getSector());
        assertEquals(currentPrice, h.getStock().getCurrentPrice(), 0);
        assertEquals(avgCost, h.getAvgCost(), 0);
        assertEquals(shares, h.getShares());
    }

}
