package ui;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.AbstractAction;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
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
        addButtonPanel();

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

    private void addButtonPanel() {
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(1, 3));

        JButton addButton = new JButton("Add New Holding");
        JButton topMoverButton = new JButton("Show Top Mover");
        JButton showAllButton = new JButton("Show All Holdings");

        buttonPanel.add(addButton);
        buttonPanel.add(topMoverButton);
        buttonPanel.add(showAllButton);

        add(buttonPanel, BorderLayout.SOUTH);

        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleAddNewHolding();
            }
        });

        topMoverButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showTopMover();
            }
        });

        showAllButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                refreshHoldingsList();
            }
        });
    }

    private void handleAddNewHolding() {
        try {
            String ticker = JOptionPane.showInputDialog(
                    this,
                    "Enter ticker symbol:",
                    "New Holding",
                    JOptionPane.QUESTION_MESSAGE);
            if (ticker == null) {
                return;
            }

            if (ticker.isEmpty()) {
                return;
            }

            String name = JOptionPane.showInputDialog(
                    this,
                    "Enter company name:",
                    "New Holding",
                    JOptionPane.QUESTION_MESSAGE);

            if (name == null) {
                return;
            }

            if (name.isEmpty()) {
                return;
            }

            String sector = JOptionPane.showInputDialog(
                    this,
                    "Enter sector name:",
                    "New Holding",
                    JOptionPane.QUESTION_MESSAGE);

            if (sector == null) {
                return;
            }

            if (sector.isEmpty()) {
                return;
            }

            String exchange = JOptionPane.showInputDialog(
                    this,
                    "Enter exchange stock trades on (ex: NASDAQ)",
                    "New Holding",
                    JOptionPane.QUESTION_MESSAGE);

            if (exchange == null) {
                return;
            }

            if (exchange.isEmpty()) {
                return;
            }

            String qtyStr = JOptionPane.showInputDialog(
                    this,
                    "Enter number of shares purchased",
                    "New Holding",
                    JOptionPane.QUESTION_MESSAGE);

            if (qtyStr == null) {
                return;
            }

            if (qtyStr.isEmpty()) {
                return;
            }

            int qty = Integer.parseInt(qtyStr);

            String priceStr = JOptionPane.showInputDialog(
                    this,
                    "Enter purchase price per share",
                    "New Holding",
                    JOptionPane.QUESTION_MESSAGE);

            if (priceStr == null) {
                return;
            }

            if (priceStr.isEmpty()) {
                return;
            }

            double price = Double.parseDouble(priceStr);

            portfolio.buyNewStock(ticker, name, price, qty, sector, exchange);

            refreshHoldingsList();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please enter valid numbers for share quantity and price",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void showTopMover() {
        if (portfolio.getHoldings().isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Your portfolio is currently empty. Add a holding!",
                    "No Holdings",
                    JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        Holding top = portfolio.topMover();

        holdingsListModel.clear();
        holdingsListModel.addElement(formatHolding(top));
    }

    public static void main(String[] args) {
        new PortfolioAppUI();
    }
}
