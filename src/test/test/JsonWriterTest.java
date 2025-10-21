package test;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;
import model.Holding;
import model.Portfolio;
import persistence.JsonReader;
import persistence.JsonWriter;

// Referenced from the JsonSerialization Demo
// https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo

@ExcludeFromJacocoGeneratedReport
public class JsonWriterTest extends JsonTest {

    @Test
    public void testWriterInvalidFile() {
        try {
            JsonWriter writer = new JsonWriter("./data/my\0illegal:fileName.json");
            writer.open();
            fail("IOException was expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    public void testWriterEmptyPortfolio() {
        try {
            Portfolio p = new Portfolio();
            JsonWriter writer = new JsonWriter("./data/testWriterEmptyPortfolio.json");
            writer.open();
            writer.write(p);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterEmptyPortfolio.json");
            p = reader.read();
            assertEquals(0, p.getHoldings().size());
        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

    @Test
    public void testWriterGeneralPortfolio() {
        try {
            Portfolio p = new Portfolio();
            p.buyNewStock("AAPL", "Apple", 130, 200, "Technology", "NASDAQ");
            p.getHoldingByName("AAPL").getStock().setCurrentPrice(230.0);
            p.buyNewStock("TSLA", "Tesla", 150.0, 100, "Technology", "NASDAQ");
            p.getHoldingByName("TSLA").getStock().setCurrentPrice(400);

            JsonWriter writer = new JsonWriter("./data/testWriterGeneralPortfolio.json");
            writer.open();
            writer.write(p);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterGeneralPortfolio.json");
            p = reader.read();

            assertEquals(2, p.getHoldings().size());
            Holding aapl = p.getHoldingByName("AAPL");
            Holding tsla = p.getHoldingByName("TSLA");
            assertNotNull(aapl);
            assertNotNull(tsla);
            checkHolding("AAPL", "Apple", "NASDAQ", "Technology", 230.0, 130, 200, aapl);
            checkHolding("TSLA", "Tesla", "NASDAQ", "Technology", 400, 150, 100, tsla);
        } catch (IOException e) {
            fail("Excepton should not have been thrown");
        }
    }
}
