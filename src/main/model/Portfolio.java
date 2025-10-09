package model;

import java.util.ArrayList;
import java.util.List;

public class Portfolio {
    protected List<Holding> holdings; 

    public Portfolio() {
        this.holdings = new ArrayList<> (); 
    }

    // REQUIRES: price > 0, shares > 0
    // MODIFIES: this 
    // EFFECTS: opens a new holding position in the Portfolio
    public void buyNewStock(String ticker, String name, double price, int shares, String sector, String exchange){
        // null
    }

    // REQUIRES: price > 0, shares > 0, holding with this ticker exists in Portfolio already 
    // MODIFIES: this
    // EFFECTS: updates the existing holding with the new purchase  
    public void buy(Stock nVDA, double price, int shares){ 
        //null 
    }

    // EFFECTS: takes in a ticker name and returns the holding
    public Holding getHoldingByName(String ticker) {
        return null; //stub
    }

    // REQUIRES: price > 0, holding shares > shares, holding with this ticker exists in Portfolio already
    // MODIFIES: this 
    // EFFECTS: updates the existing holding with the new sale 
    public void sell(Stock nVDA, double price, int shares){ 
        //null 
    }

    // EFFECTS: returns total unrealized profit/loss across all holdings in portfolio 
    public double totalUnrealizedPL() {
        return 0; //null 
    }

    // REQUIRES: holdings must have size >= 1
    // EFFECTS: analyzes the portfolio's holdings and returns the singular top mover 
    public Holding topMover() {
        return null; //null 
    }


}
