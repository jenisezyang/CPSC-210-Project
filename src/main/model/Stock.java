package model;

// Represents a stock having a ticker, name, price, exchange
// on which it is traded, and industry sector 
public class Stock {
    private String ticker;
    private String name;
    private double currentPrice;
    private String exchange;
    private String sector;

    public Stock (String ticker, String name, double currentPrice, String exchange, String sector) {
        this.ticker = ticker;
        this.name = name; 
        this.currentPrice = currentPrice;
        this.exchange = exchange;
        this.sector = sector;
    }

    // EFFECTS: gets the ticker of this Stock 
    public String getTicker() {
        return null; //stub
    }

    // EFFECTS: gets the name of this Stock
    public String getName() {
        return null; //stub
    }

    // EFFECTS: gets the current price of this Stock
    public double getCurrentPrice() {
        return 0; //stub
    }

    // EFFECTS: gets the exchange on which this Stock is traded
    public String getExchange() {
        return null; //stub
    }

    // EFFECTS: changes the current price of the Stock to the new price 
    public void setCurrentPrice (double newPrice) {
        //stub
    }

    // EFFECTS: gets the industry that this company is in 
    public String getSector() {
        return null;
    }

}
