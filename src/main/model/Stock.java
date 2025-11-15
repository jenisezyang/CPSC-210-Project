package model;

// Represents a stock having a ticker, name, price, exchange
// on which it is traded, and industry sector 

public class Stock {
    private String ticker;
    private String name;
    private double currentPrice;
    private String exchange;
    private String sector;

    public Stock(String ticker, String name, double currentPrice, String exchange, String sector) {
        this.ticker = ticker.trim();
        this.name = name.trim();
        this.currentPrice = currentPrice;
        this.exchange = exchange.trim();
        this.sector = sector;
    }

    // EFFECTS: gets the ticker of this Stock
    public String getTicker() {
        return this.ticker;
    }

    // EFFECTS: gets the name of this Stock
    public String getName() {
        return this.name;
    }

    // EFFECTS: gets the current price of this Stock
    public double getCurrentPrice() {
        return this.currentPrice;
    }

    // EFFECTS: gets the exchange on which this Stock is traded
    public String getExchange() {
        return this.exchange;
    }

    // EFFECTS: changes the current price of the Stock to the new price
    public void setCurrentPrice(double newPrice) {
        this.currentPrice = newPrice;
    }

    // EFFECTS: gets the industry that this company is in
    public String getSector() {
        return this.sector;
    }

}
