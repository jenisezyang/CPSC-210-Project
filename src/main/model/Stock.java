package model;

// Represents a stock having a ticker, name, price, exchange
// on which it is traded, and industry sector 
public class Stock extends Asset {
    private String sector;

    public Stock (String ticker, String name, double currentPrice, String exchange, String sector) {
        super(ticker, name, currentPrice, exchange);
        this.sector = sector;
    }

    public String getSector() {
        return null;
    }

}
