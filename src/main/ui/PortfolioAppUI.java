package ui;

import java.awt.BorderLayout;

import javax.swing.DefaultListModel;
import javax.swing.JFrame;
import javax.swing.JList;
import javax.swing.JScrollPane;
import javax.swing.WindowConstants;

import model.Holding;
import model.Portfolio;

public class PortfolioAppUI extends JFrame {

    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;

    private Portfolio portfolio;

    private DefaultListModel<String> holdingsListModel;
    private JList<String> holdingsList;

    public PortfolioAppUI() {
        setTitle("Stock Portfolio Tracker");
        setSize(WIDTH, HEIGHT);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        portfolio = new Portfolio();

        addHoldingsPanel();

        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void addHoldingsPanel() {
        holdingsListModel = new DefaultListModel<>();
        holdingsList = new JList<>(holdingsListModel);

        JScrollPane scrollPane = new JScrollPane(holdingsList);
        add(scrollPane, BorderLayout.CENTER);
        refreshHoldingsList();
    }

    private void refreshHoldingsList() {
        holdingsListModel.clear();

        for (Holding h : portfolio.getHoldings()) {
            holdingsListModel.addElement(formatHolding(h));
        }
    }

    private String formatHolding(Holding h) {
        String ticker = h.getStock().getTicker();
        String name = h.getStock().getName();
        int shares = h.getShares();
        double avgCost = h.getAvgCost();
        double currentPrice = h.getStock().getCurrentPrice();
        double unrealizedPL = h.unrealizedPL(currentPrice, avgCost);
        double percentReturn = h.percentReturn(currentPrice, avgCost);

        return ticker + " -" + name
                + ", " + shares + " shares @ $" + avgCost
                + " | Current: $" + currentPrice
                + " | P/L: $" + unrealizedPL
                + " (" + percentReturn + "%)";
    }

    public static void main(String[] args) {
        new PortfolioAppUI();
    }

}
