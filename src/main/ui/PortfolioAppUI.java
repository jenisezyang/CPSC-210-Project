package ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileNotFoundException;
import java.io.IOException;

import javax.swing.Box;
import javax.swing.DefaultListModel;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.WindowConstants;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;
import model.Holding;
import model.Portfolio;
import persistence.JsonReader;
import persistence.JsonWriter;

@ExcludeFromJacocoGeneratedReport
public class PortfolioAppUI extends JFrame {

    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;

    private static final String DATA_PATH = "./data/portfolio.json";

    private Portfolio portfolio;
    private static final Font MENU_FONT = new Font("Avenir", Font.BOLD, 16);
    private static final Font LIST_FONT = new Font("Menlo", Font.PLAIN, 13);
    private static final Font BUTTON_FONT = new Font("Helvetica Neue", Font.BOLD, 14);

    private DefaultListModel<String> holdingsListModel;
    private JList<String> holdingsList;

    public PortfolioAppUI() {
        showSplashScreen();

        setTitle("Stock Portfolio Tracker");
        setSize(WIDTH, HEIGHT);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        setLayout(new BorderLayout());

        portfolio = new Portfolio();

        addMenuBar();
        addHoldingsPanel();
        addButtonPanel();

        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void addMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        menuBar.setBackground(new Color(0, 36, 90));
        menuBar.setOpaque(true);
        menuBar.setPreferredSize(new java.awt.Dimension(WIDTH, 40));

        JMenu fileMenu = new JMenu("My Portfolio");
        fileMenu.setForeground(Color.WHITE);
        fileMenu.setBackground(new Color(0, 36, 90));
        fileMenu.setOpaque(true);
        fileMenu.setFont(MENU_FONT);

        JMenuItem saveItem = new JMenuItem("Save Portfolio");
        JMenuItem loadItem = new JMenuItem("Load Portfolio");

        saveItem.setFont(MENU_FONT);
        loadItem.setFont(MENU_FONT);

        fileMenu.add(saveItem);
        fileMenu.add(loadItem);

        menuBar.add(Box.createHorizontalGlue());
        menuBar.add(fileMenu);
        menuBar.add(Box.createHorizontalGlue());

        setJMenuBar(menuBar);

        saveItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                savePortfolio();
            }

            private void savePortfolio() {
                JsonWriter writer = new JsonWriter(DATA_PATH);

                try {
                    writer.open();
                    writer.write(portfolio);
                    writer.close();

                    JOptionPane.showMessageDialog(
                            PortfolioAppUI.this,
                            "Saved portfolio to " + DATA_PATH,
                            "Saved Successful",
                            JOptionPane.INFORMATION_MESSAGE);
                } catch (FileNotFoundException e) {
                    JOptionPane.showMessageDialog(
                            PortfolioAppUI.this,
                            "Could not open " + DATA_PATH + " for writing.",
                            "Save Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        loadItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                loadPortfolio();
            }

            private void loadPortfolio() {
                JsonReader reader = new JsonReader(DATA_PATH);

                try {
                    portfolio = reader.read();
                    refreshHoldingsList();

                    JOptionPane.showMessageDialog(
                            PortfolioAppUI.this,
                            "Loaded portfolio from " + DATA_PATH,
                            "Load Successful",
                            JOptionPane.INFORMATION_MESSAGE);
                } catch (IOException e) {
                    JOptionPane.showMessageDialog(
                            PortfolioAppUI.this,
                            "Could not read from " + DATA_PATH + ".",
                            "Load Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }

    private void addHoldingsPanel() {
        holdingsListModel = new DefaultListModel<>();
        holdingsList = new JList<>(holdingsListModel);

        holdingsList.setFont(LIST_FONT);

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
        buttonPanel.setBackground(new Color(0, 36, 90));
        buttonPanel.setOpaque(true);
        buttonPanel.setPreferredSize(new java.awt.Dimension(WIDTH, 110)); 
        buttonPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 20, 10));

        JButton addButton = new JButton("Add New Holding");
        JButton buyExistingButton = new JButton("Buy Existing Holding");
        JButton topMoverButton = new JButton("Show Top Mover");
        JButton showAllButton = new JButton("Show All Holdings");
        JButton saveButton = new JButton("Save");
        JButton loadButton = new JButton("Load");

        addButton.setPreferredSize(new Dimension(200, 40));
        buyExistingButton.setPreferredSize(new Dimension(200, 40));
        topMoverButton.setPreferredSize(new Dimension(200, 40));
        showAllButton.setPreferredSize(new Dimension(200, 40));
        saveButton.setPreferredSize(new Dimension(200, 40));
        loadButton.setPreferredSize(new Dimension(200, 40));

        addButton.setFont(BUTTON_FONT);
        buyExistingButton.setFont(BUTTON_FONT);
        topMoverButton.setFont(BUTTON_FONT);
        showAllButton.setFont(BUTTON_FONT);
        saveButton.setFont(BUTTON_FONT);
        loadButton.setFont(BUTTON_FONT);

        buttonPanel.add(addButton);
        buttonPanel.add(buyExistingButton);
        buttonPanel.add(topMoverButton);
        buttonPanel.add(showAllButton);
        buttonPanel.add(saveButton);
        buttonPanel.add(loadButton);

        add(buttonPanel, BorderLayout.SOUTH);

        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleAddNewHolding();
            }
        });

        buyExistingButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleBuyExistingHolding();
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

        saveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                PortfolioAppUI.this.savePortfolio();
            }
        });

        loadButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                PortfolioAppUI.this.loadPortfolio();
            }
        }); 

        addButton.setForeground(Color.BLACK);
        buyExistingButton.setForeground(Color.BLACK);
        topMoverButton.setForeground(Color.BLACK);
        showAllButton.setForeground(Color.BLACK);
        saveButton.setForeground(Color.BLACK);
        loadButton.setForeground(Color.BLACK);

    }

    private void savePortfolio() {
        JsonWriter writer = new JsonWriter(DATA_PATH);

        try {
            writer.open();
            writer.write(portfolio);
            writer.close();

            JOptionPane.showMessageDialog(
                this,
                "Saved portfolio to " + DATA_PATH,
                "Successfully saved.",
                JOptionPane.INFORMATION_MESSAGE);
        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(
                this,
                "Could not open " + DATA_PATH + " for writing",
                "Error occurred while saving.",
                JOptionPane.ERROR_MESSAGE);
        }
    }

    private void loadPortfolio() {
        JsonReader reader = new JsonReader(DATA_PATH);

        try {
            portfolio = reader.read();
            refreshHoldingsList();

            JOptionPane.showMessageDialog(
                this,
                "Loaded portfolio from " + DATA_PATH,
                "Load successful",
                JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(
                this,
                "Could not read from " + DATA_PATH + ".",
                "Error occurred while loading.",
                JOptionPane.ERROR_MESSAGE);
        }
    }

    // MODIFIES: this, portfolio
    // EFFECTS:
    private void handleAddNewHolding() {

        String ticker = askForString("Enter ticker symbol:");
        if (ticker == null) {
            return;
        }

        String name = askForString("Enter name of stock:");
        if (name == null) {
            return;
        }

        String sector = askForString("Enter sector of the stock:");
        if (sector == null) {
            return;
        }

        String exchange = askForString("Enter exchange stock is traded on:");
        if (exchange == null) {
            return;
        }

        int qty = askForInt("Enter number of shares purchased:");
        if (qty < 0) {
            return;
        }

        double price = askForDouble("Enter purchase price of each share:");
        if (price < 0) {
            return;
        }

        portfolio.buyNewStock(ticker, name, price, qty, sector, exchange);

        refreshHoldingsList();

    }

    // MODIFIES: this
    // EFFECTS:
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
        String message = "Your current top mover:\n" + formatHolding(top);

        JOptionPane.showMessageDialog(
            this,
            message,
            "Top Mover",
            JOptionPane.INFORMATION_MESSAGE);

        holdingsListModel.clear();
        holdingsListModel.addElement(formatHolding(top));
    }

    private void handleBuyExistingHolding() {
        String ticker = askForString("Enter ticker of existing holding");
        if (ticker == null) {
            return;
        }

        ticker = ticker.trim();
        Holding h = portfolio.getHoldingByName(ticker);

        if (h == null) {
            JOptionPane.showMessageDialog(
                    PortfolioAppUI.this,
                    "No holding found within ticker " + ticker,
                    "Holding Not Found",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        int qty = askForInt("Enter number of shares purchased");
        if (qty < 0) {return;}

        double price = askForDouble("Enter price that shares were purchased");
        if (price < 0) {return;}

        portfolio.buy(ticker, price, qty);
        refreshHoldingsList();
    }

    // EFFECTS: shows an input dialog with the given message and returns the user's
    // input or null if the user cancels
    private String askForString(String message) {
        ImageIcon icon = new ImageIcon("./data/questionicon.jpg"); 

        return (String) JOptionPane.showInputDialog(
            this,
            message,
            "Buy Stock",
            JOptionPane.QUESTION_MESSAGE,
            icon,
            null,
            null
        );
    }

    // EFFECTS: shows an input dialog and returns an integer
    // or -1 if input is invalid or action was cancelled
    private int askForInt(String message) {
        String input = JOptionPane.showInputDialog(this, message);

        if (input == null) {
            return -1;
        }

        input = input.trim();

        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid number.", "Error", JOptionPane.ERROR_MESSAGE);
            return -1;
        }
    }

    // EFFECTS: shows an input dialog and returns a double
    // or -1 if input is invalid or action was cancelled
    private double askForDouble(String message) {
        String input = JOptionPane.showInputDialog(this, message);

        if (input == null) {
            return -1;
        }

        input = input.trim();

        try {
            return Double.parseDouble(input);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a vaid number",
                    "Invalid Input",
                    JOptionPane.ERROR_MESSAGE);

            return -1;
        }
    }

    private void showSplashScreen() {
        ImageIcon splash = new ImageIcon("./data/stock.png");
        JLabel splashLabel = new JLabel(splash);

        JOptionPane.showMessageDialog(
            null,
            splashLabel,
            "Welcome to your Stock Portfolio Tracker!",
            JOptionPane.PLAIN_MESSAGE);
    }
}
