package model;

// Represents a collection of holdings

import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.Writable;

// Referenced from the JsonSerialization Demo
// https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo

public class Portfolio implements Writable {
    private List<Holding> holdings;

    public Portfolio() {
        this.holdings = new ArrayList<>();
    }

    // EFFECTS: returns the complete list of holdings in this portfolio
    public List<Holding> getHoldings() {
        return new ArrayList<>(holdings);
    }

    // REQUIRES: price > 0, shares > 0
    // MODIFIES: this
    // EFFECTS: opens a new holding position in the Portfolio
    public void buyNewStock(String ticker, String name, double price, int shares, String sector, String exchange) {
        ticker = ticker.trim();
        name = ticker.trim();
        Stock newStock = new Stock(ticker, name, price, exchange, sector);
        Holding newHolding = new Holding(newStock, price, shares);
        holdings.add(newHolding);
    }

    // REQUIRES: price > 0, shares > 0, holding with this ticker exists in Portfolio
    // already
    // MODIFIES: this
    // EFFECTS: updates the existing holding with the new purchase
    public void buy(String ticker, double price, int shares) {
        Holding holding = getHoldingByName(ticker);
        holding.buy(price, shares);
        holding.getStock().setCurrentPrice(price);
    }

    // EFFECTS: takes in a ticker name and returns the holding
    public Holding getHoldingByName(String ticker) {
        if (ticker == null) {
            return null;
        }

        ticker = ticker.trim();
        
        for (Holding h : holdings) {
            if (h.getStock().getTicker().equals(ticker)) {
                return h;
            }
        }
        return null;
    }

    // REQUIRES: price > 0, holding shares > shares, holding with this ticker exists
    // in Portfolio already
    // MODIFIES: this
    // EFFECTS: updates the existing holding with the new sale
    public void sell(String name, double price, int shares) {
        Holding holding = getHoldingByName(name);
        holding.sell(price, shares);
    }

    // EFFECTS: returns total unrealized profit/loss across all holdings in
    // portfolio
    public double totalUnrealizedPL() {
        double sum = 0;

        for (Holding h : holdings) {
            double current = h.getStock().getCurrentPrice();
            sum += (current - h.getAvgCost()) * h.getShares();
        }
        return sum;
    }

    // REQUIRES: holdings must have size >= 1
    // EFFECTS: analyzes the portfolio's holdings and returns the singular top mover
    public Holding topMover() {
        Holding topMover = holdings.get(0);
        double unrealizedPL = (topMover.getStock().getCurrentPrice() / topMover.getAvgCost()) - 1;
        double absValue = unrealizedPL * unrealizedPL;

        for (int i = 1; i < holdings.size(); i++) {
            Holding current = holdings.get(i);
            double unrealizedPLCurrent = (current.getStock().getCurrentPrice() / current.getAvgCost()) - 1;
            double absValueCurrent = unrealizedPLCurrent * unrealizedPLCurrent;
            if (absValueCurrent > absValue) {
                absValue = absValueCurrent;
                topMover = current;
            }
        }

        return topMover;
    }


    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        JSONArray jsonArray = new JSONArray();

        for (Holding h : getHoldings()) {
            jsonArray.put(h.toJson());
        }
        json.put("Current Holdings", jsonArray);
        return json;
    }
}
