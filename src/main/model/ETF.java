package model;

// Represents an ETF having a ticker, name, price, exchange
// on which it is traded, index it tracks and its MER ratio 
public class ETF extends Asset {
    private String index;
    private double merRatio;

    public ETF(String ticker, String name, double currentPrice, String exchange, String index, double merRatio) {
        super(ticker, name, currentPrice, exchange); 
        this.index = index;
        this.merRatio = merRatio; 
    }

    // EFFECTS: gets the index that this ETF aims to track
    public String getIndex() {
        return null;
    }
    // EFFECTS: gets the MER ratio that a person pays to hold this ETF 
    public String getMerRatio() {
        return null;
    }

}
