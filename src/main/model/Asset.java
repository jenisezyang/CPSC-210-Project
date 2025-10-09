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

    public String getTicker() {
        return null; //stub
    }

    public String getName() {
        return null; //stub
    }

    public double getCurrentPrice() {
        return 0; //stub
    }

    public String getExchange() {
        return null; //stub
    }

    public void setCurrentPrice (double newPrice) {
        //stub
    }
}
