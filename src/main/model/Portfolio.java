package model;

import java.util.ArrayList;
import java.util.List;

public class Portfolio {
    private List<Holding> holdings; 

    public Portfolio() {
        holdings = new ArrayList<> (); 
    }

    // REQUIRES: price > 0, shares > 0
    // MODIFIES: this 
    // EFFECTS: opens a new holding position in the Portfolio
    public void buyNewStock(String ticker, String name, double price, int shares, String sector, String exchange){
        // null
    }

    // REQUIRES: price > 0, shares > 0
    // MODIFIES: this 
    // EFFECTS: opens a new holding position in the Portfolio 
    public void buyNewETF(String ticker, String name, double price, int shares, String index, double merRatio){
        // null 
    }

    // REQUIRES: price > 0, shares > 0, holding with this ticker exists in Portfolio already 
    // MODIFIES: this
    // EFFECTS: updates the existing holding with the new purchase  
    public void buy(String ticker, double price, int shares){ 
        //null 
    }

    // REQUIRES: price > 0, holding shares > shares, holding with this ticker exists in Portfolio already
    // MODIFIES: this 
    // EFFECTS: updates the existing holding with the new sale 
    public void sell(String ticker, double price, int shares){ 
        //null 
    }
    // EFFECTS: returns total unrealized profit/loss across all holdings in portfolio 
    public double totalUnrealizedPL() {
        //null 
    }

    // EFFECTS: analyzes the portfolio's holdings and returns the singular top mover 
    public Holding topMover() {
        //null 
    }


}
