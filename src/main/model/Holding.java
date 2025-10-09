package model;

public class Holding {
    private final Stock stock; 
    private int shares; 
    private double avgCost; 

// REQUIRES: initPrice must be greater than 0, initShares must be greater than 0
// EFFECTS: constructs a holding of an asset, the initial purchased price
//          and the initial number of shares purchased 
public Holding(Stock stock, double initPrice, int initShares) {
    this.stock = stock;
    this.avgCost = initPrice;
    this.shares = initShares;
}

// EFFECTS: gets the asset that this holding is a part of 
public Stock getStock() {
    return null;
}

// EFFECTS: gets the initial price of the holding 
public double getAvgCost() {
    return 0; 
}

// EFFECTS: gets the initial number of shares purchased
public int getShares() {
    return 0;
}
public void setAvgCost(double avgCost) {
    //null 
}

public void setShares(int shares) {
    //null
}

// REQUIRES: price > 0, qty > 0 and qty must be integer
// MODIFIES: this 
// EFFECTS: updates the holding to reflect this additional purchase
//          and recalculates the average price
public void buy(double price, int qty) {
    //null
}

// REQUIRES: price > 0, shares held > qty and qty must be integer 
// MODIFIES: this
// EFFECTS: updates the holding to reflect the shares sold 
public void sell(double price, int qty) {
    //null 
}

// EFFECTS: calculates the market value of the holding based on the current price
//          not the average cost of the shares 
public double marketValue(double recentPrice) {
    //null 
}

// EFFECTS: calculates the dollars lost or gained based on current price and average cost 
public double unrealizedPL(double recentPrice, double avgCost) {
    //null 
}

// EFFECTS: calculate the percentage of return on this holding (could be negative or positive)
public double percentReturn() {
    //null 
}

}


