package ui;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import java.util.Scanner;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;
import model.Holding;
import model.Portfolio;

// Portfolio Application
@ExcludeFromJacocoGeneratedReport
public class PortfolioApp {
    private static final String DATA_PATH = "./data/portfolio.json";
    private Portfolio portfolio;
    private Scanner scanner;
    private boolean isAppRunning;

    // EFFECTS: creates an instance of the PortfolioApp console ui application
    public PortfolioApp() {
        init();

        printDivider();
        System.out.println("Welcome to your Stock Portfolio Tracker!");
        printDivider();

        while (this.isAppRunning) {
            handleMenu();
        }
    }

    // MODIFIES: this
    // EFFECTS: initializes the application with starting values
    public void init() {
        this.portfolio = new Portfolio();
        this.scanner = new Scanner(System.in);
        this.isAppRunning = true;
    }

    // EFFECTS: displays and processes keyboard inputs for the main menu
    public void handleMenu() {
        displayMenu();
        String input = this.scanner.nextLine();
        handleViewCommands(input);
    }

    public void displayMenu() {
        System.out.println("Please select what action you want to take");
        System.out.println("b: buy an additional amount of a holding (holding must already exist!)");
        System.out.println("nb: buy a new holding (holding must not already exist)");
        System.out.println("s: sells a number of shares from a holding");
        System.out.println("v: view all holdings in Portfolio");
        System.out.println("t: show top mover, regardless of if negative or positive");
        System.out.println("save: save portfolio to ./data/portfolio.json");
        System.out.println("load: loard portfolio from ./data/portfolio.json");
        System.out.println("q: exits the application");
        printDivider();
    }

    public void handleViewCommands(String input) {
        printDivider();
        switch (input) {
            case "b":
                buyExistingOnly();
                break;
            case "nb":
                newBuyOnly();
                break;
            case "s":
                sellExistingOnly();
                break;
            case "v":
                viewHoldings();
                break;
            case "t":
                revealTopMover();
                break;
            case "save": 
                savePortfolio();
            case "load": 
                loadPortfolio();
            case "q":
                System.out.println("Returning to the menu...");
                break;
        }
        printDivider();

    }

    // REQUIRES: Stock that is attempting to be bought must already have a holding
    // MODIFIES: Portfolio
    // EFFECTS: updates shares and avgCost of a holding already in the portfolio
    public void buyExistingOnly() {
        System.out.println("Please enter the ticker symbol of the stock you bought");
        String ticker = this.scanner.nextLine();

        System.out.println("Please enter the number of shares purchased of this stock");
        int qty = this.scanner.nextInt();
        scanner.nextLine();

        System.out.println("Please enter the price you purchased these shares for");
        double price = this.scanner.nextDouble();
        scanner.nextLine();

        portfolio.buy(ticker, price, qty);

        System.out.println(qty + " shares of " + ticker + " purchased at $" + price);

    }

    // REQUIRES: Stock does not already exist as a holding in the current portfolio
    // MODIFIES: Portfolio
    // EFFECTS: creates a new holding in the Portfolio's holdings
    public void newBuyOnly() {
        System.out.println("Please enter the ticker symbol of the new stock you bought");
        String ticker = this.scanner.nextLine();

        System.out.println("Please enter the name of the new stock you bought");
        String name = this.scanner.nextLine();

        System.out.println("Please enter the sector this new stock belongs to");
        String sector = this.scanner.nextLine();

        System.out.println("Please enter the exchange this stock is traded on");
        String exchange = this.scanner.nextLine();

        System.out.println("Please enter the number of shares you purchased");
        int qty = this.scanner.nextInt();
        scanner.nextLine();

        System.out.println("Please enter the price you purchased these shares for");
        double price = this.scanner.nextDouble();
        scanner.nextLine();

        portfolio.buyNewStock(ticker, name, price, qty, sector, exchange);

    }

    // REQUIRES: the Stock being sold must exist in the portfolio as a holding
    // MODIFIES: Portfolio
    // EFFECTS: Reduces the number of shares in the stock holding
    public void sellExistingOnly() {
        System.out.println("Please enter the ticker of the stock you sold");
        String ticker = this.scanner.nextLine();

        System.out.println("Please enter the number of shares you sold");
        int qty = this.scanner.nextInt();
        scanner.nextLine();

        System.out.println("Please enter the price you sold at");
        double price = this.scanner.nextDouble();
        scanner.nextLine();

        portfolio.sell(ticker, price, qty);
    }

    // EFFECTS: Prints the list of current holdings in the portfolio
    public void viewHoldings() {
        List<Holding> holdings = this.portfolio.getHoldings();

        if (holdings == null) {
            System.out.println("Your portfolio is currently empty. Invest your money!");
            return;
        }

        System.out.println("Here are your current holdings in your portfolio!");

        for (Holding holding : holdings) {
            String ticker = holding.getStock().getTicker();
            String name = holding.getStock().getName();
            int shares = holding.getShares();
            double avgCost = holding.getAvgCost();
            double currentPrice = holding.getStock().getCurrentPrice();
            double unrealizedPL = holding.unrealizedPL(currentPrice, avgCost);
            double percentReturn = holding.percentReturn(currentPrice, avgCost);

            System.out.println(ticker + " - " + name + ", " + shares + " shares with an average cost of $" + avgCost
                    + ", unrealized Profit/Losses of $" + unrealizedPL + " and % return of " + percentReturn
                    + "%");
        }

    }

    public void revealTopMover() {
        Holding top = this.portfolio.topMover();
        System.out.println("Top mover: " + top.getStock().getTicker());
    }

    private void savePortfolio() {
        persistence.JsonWriter writer = new persistence.JsonWriter(DATA_PATH);
        try {
            writer.open();
            writer.write(this.portfolio);
            writer.close();
            System.out.println("Saved to " + DATA_PATH);
        } catch (FileNotFoundException e) {
            System.out.println("ERROR: could not open " + DATA_PATH + " for updating.");
        }
    }

    private void loadPortfolio() {
        persistence.JsonReader reader = new persistence.JsonReader(DATA_PATH);
        try {
            this.portfolio = reader.read();
            System.out.println("Loaded in from " + DATA_PATH);
        } catch (IOException e) {
            System.out.println("ERROR: could not read " + DATA_PATH + ".");
        }
    }

    private void printDivider() {
        System.out.println("------------------------------------");
    }

}
