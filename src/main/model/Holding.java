package model;

// Represents a collection of a particular stock with the quantity 
// of shares purchased, as well as their average cost

import org.json.JSONObject;

import persistence.Writable;

// Referenced from the JsonSerialization Demo
// https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo

public class Holding implements Writable {
    private final Stock stock;
    private int shares;
    private double avgCost;

    // REQUIRES: initPrice must be greater than 0, initShares must be greater than 0
    // EFFECTS: constructs a holding of an asset, the initial purchased price
    // and the initial number of shares purchased
    public Holding(Stock stock, double initPrice, int initShares) {
        this.stock = stock;
        this.avgCost = initPrice;
        this.shares = initShares;

        EventLog.getInstance().logEvent(
                new Event("Created holding for " + stock.getTicker()
                        + " with " + initShares + " shares @ " + initPrice));
    }

    // EFFECTS: gets the asset that this holding is a part of
    public Stock getStock() {
        return this.stock;
    }

    // EFFECTS: gets the initial price of the holding
    public double getAvgCost() {
        return this.avgCost;
    }

    // EFFECTS: gets the initial number of shares purchased
    public int getShares() {
        return this.shares;
    }

    public void setAvgCost(double avgCost) {
        this.avgCost = avgCost;
    }

    public void setShares(int shares) {
        this.shares = shares;
    }

    // REQUIRES: price > 0, qty > 0 and qty must be integer
    // MODIFIES: this
    // EFFECTS: updates the holding to reflect this additional purchase
    // and recalculates the average price
    public void buy(double price, int qty) {
        int oldShares = this.shares;
        double oldAvgCost = this.avgCost;

        int newTotal = this.shares + qty;
        this.avgCost = ((this.avgCost * this.shares) + (price * qty)) / newTotal;
        this.shares = newTotal;

        EventLog.getInstance().logEvent(
                new Event("Bought " + qty + " shares of" + stock.getTicker()
                        + " at price " + price
                        + ". Previous shares: " + oldShares
                        + ", New shares: " + this.shares
                        + ". Previous average cost: " + oldAvgCost
                        + ", New average cost: " + this.avgCost));
    }

    // REQUIRES: price > 0, shares held > qty and qty must be integer
    // MODIFIES: this
    // EFFECTS: updates the holding to reflect the shares sold
    public void sell(double price, int qty) {
        int oldShares = this.shares;
        this.shares -= qty;
        stock.setCurrentPrice(price);

        EventLog.getInstance().logEvent(
                new Event("Sold " + qty + " shares of" + stock.getTicker()
                        + " at price " + price
                        + ". Previous shares: " + oldShares
                        + ", New shares: " + this.shares));
    }

    // EFFECTS: calculates the market value of the holding based on the current
    // price not the average cost of the shares
    public double marketValue(double recentPrice) {
        double marketValue = recentPrice * this.shares;
        return marketValue;
    }

    // EFFECTS: calculates the dollars lost or gained based on current price and
    // average cost
    public double unrealizedPL(double recentPrice, double avgCost) {
        double unrealizedPL = (recentPrice * this.shares) - (avgCost * this.shares);
        return unrealizedPL;
    }

    // EFFECTS: calculate the percentage of return on this holding (could be
    // negative or positive)
    public double percentReturn(double recentPrice, double avgCost) {
        double unrealizedPL = unrealizedPL(recentPrice, avgCost);
        double percentReturn = ((unrealizedPL / (this.avgCost * this.shares)) * 100);
        return percentReturn;
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("ticker", stock.getTicker());
        json.put("name", stock.getName());
        json.put("exchange", stock.getExchange());
        json.put("sector", stock.getSector());
        json.put("currentPrice", stock.getCurrentPrice());
        json.put("avgCost", getAvgCost());
        json.put("shares", getShares());

        return json; // stub
    }

}
