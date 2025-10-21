package test;


import java.io.IOException;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;
import model.Holding;
import model.Portfolio;
import persistence.JsonReader;

// Referenced from the JsonSerialization Demo
// https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo

@ExcludeFromJacocoGeneratedReport
public class JsonReaderTest extends JsonTest {

    @Test
    public void testReaderNonExistentFile() {
        JsonReader reader = new JsonReader("./data/noSuchFile.json");
        try {
            Portfolio p = reader.read();
            fail("IOException expected");
        } catch (IOException e) {
            // pass, file detected as expected
        }
    }

    @Test
    public void testReaderEmptyPortfolio() {
        JsonReader reader = new JsonReader("./data/testReaderEmptyPortfolio.json");
        try {
            Portfolio p = reader.read();
            assertEquals(0, p.getHoldings().size());
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

    @Test
    public void testReaderGeneralPortfolio() {
        JsonReader reader = new JsonReader("./data/testReaderGeneralPortfolio.json");
        try {
            Portfolio p = reader.read();
            assertEquals(2, p.getHoldings().size());

            Holding msft = p.getHoldingByName("MSFT");
            Holding nvda = p.getHoldingByName("NVDA");

            checkHolding("MSFT", "Microsoft", "NASDAQ", "Technology", 330.0, 200.0, 200, msft);
            checkHolding("NVDA", "Nvdia", "NASDAQ", "Technology", 190.0, 70.0, 100, nvda);
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

}
