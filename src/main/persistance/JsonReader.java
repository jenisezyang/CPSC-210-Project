package persistance;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Stream;

import org.json.JSONArray;
import org.json.JSONObject;
import org.junit.jupiter.api.DisplayNameGenerator.Standard;

import model.Holding;
import model.Portfolio;

// Referenced from the JsonSerialization Demo
// https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo

//Represents a reader that can read the portfolio from JSON data saved in file
public class JsonReader {
    private String source;

    //EFFECTS: constructs reader to read from source file
    public JsonReader(String source) {
        this.source = source; 
    }

    //EFFECTS: reads portfolio from file and returns it; 
    // throws IOException if an error occurs while reading 
    public Portfolio read() throws IOException {
        String jsonData = readFile(source);
        JSONObject jsonObject = new JSONObject(jsonData);
        return parsePortfolio(jsonObject);
    }

    //EFFECTS: reads source file as string and returns it
    private String readFile(String source) throws IOException {
        StringBuilder contentBuilder = new StringBuilder();

        try (Stream<String> stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contentBuilder.append(s));
        }
        return contentBuilder.toString();
    }

    //EFFECTS: parses portfolio from JSON object and returns it
    private Portfolio parsePortfolio(JSONObject jsonObject) {
        Portfolio p = new Portfolio();
        addHoldings(p, jsonObject);
        return p;
    }

    //MODIFIES: p 
    //EFFECTS: parses holdings from JSON object and adds to portfolio 
    private void addHoldings(Portfolio p, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("holdings");
        for (Object json : jsonArray) {
            JSONObject nextHolding = (JSONObject) json;
            addHolding(p, nextHolding);
        }
    }

    //MODIFIES: p
    //EFFECTS: parses holding from JSON object and adds to portfolio 
    private void addHolding(Portfolio p, JSONObject jsonObject) {
        String ticker = jsonObject.getString("ticker");
        String name = jsonObject.getString("name");
        String exchange = jsonObject.getString("exchange");
        String sector = jsonObject.getString("sector");
        double currentPrice = jsonObject.getDouble("currentPrice");
        double avgCost = jsonObject.getDouble("avgCost");
        int shares = jsonObject.getInt("shares");

        p.buyNewStock(ticker, name, currentPrice, shares, sector, exchange);

        Holding h = p.getHoldingByName(ticker);
        if (h != null) {
            h.getStock().setCurrentPrice(currentPrice); //makes sure the current price is true
        }
        

    }


}
