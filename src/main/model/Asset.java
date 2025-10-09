package model;

// Represents a general Asset in the stock market that people can purchase
public abstract class Asset {
    protected String ticker;
    protected String name;
    protected double currentPrice;
    protected String exchange;

    public Asset (String ticker, String name, double currentPrice, String exchange) {
        this.ticker = ticker;
        this.name = name; 
        this.currentPrice = currentPrice;
        this.exchange = exchange;
    }

    // EFFECTS: gets the ticker of this Asset 
    public String getTicker() {
        return null; //stub
    }

    // EFFECTS: gets the name of this Asset
    public String getName() {
        return null; //stub
    }

    // EFFECTS: gets the current price of this Asset
    public double getCurrentPrice() {
        return 0; //stub
    }

    // EFFECTS: gets the exchange on which this Asset is traded
    public String getExchange() {
        return null; //stub
    }

    // EFFECTS: changes the current price of the Asset to the new price 
    public void setCurrentPrice (double newPrice) {
        //stub
    }
}
