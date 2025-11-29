package ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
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
import model.Event;
import model.EventLog;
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

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                savePortfolio();
                printEventLog();
            }
        });

        addMenuBar();
        addHoldingsPanel();
        addButtonPanel();

        setLocationRelativeTo(null);
        setVisible(true);
    }

    // MODIFIES: menuBar
    // EFFECTS: sets up basic appearance of menu bar
    private void configureBar(JMenuBar menuBar) {
        menuBar.setBackground(new Color(0, 36, 90));
        menuBar.setOpaque(true);
        menuBar.setPreferredSize(new java.awt.Dimension(WIDTH, 40));
    }

    // creates the "My Portfolio" menu with save/load options
    private JMenu createFileMenu() {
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

        addMenuActions(saveItem, loadItem);

        return fileMenu;
    }

    // EFFECTS: returns a configured menu bar with save/load options
    private JMenuBar createMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        configureBar(menuBar);

        JMenu fileMenu = createFileMenu();
        menuBar.add(Box.createHorizontalGlue());
        menuBar.add(fileMenu);
        menuBar.add(Box.createHorizontalGlue());

        return menuBar;
    }

    // MODIFIES: saveItem, loadItem
    // EFFECTS: attaches actions to save and load menu items
    private void addMenuActions(JMenuItem saveItem, JMenuItem loadItem) {
        saveItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                savePortfolio();
            }

        });

        loadItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                loadPortfolio();
            }
        });
    }

    // MODIFIES: this
    // EFFECTS: creates and installs the new bar
    private void addMenuBar() {
        JMenuBar menuBar = createMenuBar();
        setJMenuBar(menuBar);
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

        return ticker + " - " + name
                + ", " + shares + " shares @ $" + avgCost
                + " | Current: $" + currentPrice
                + " | P/L: $" + unrealizedPL
                + " (" + percentReturn + "%)";
    }

    private void addButtonPanel() {
        JPanel buttonPanel = createButtonPanel();

        buttonPanel.add(createAddButton());
        buttonPanel.add(createBuyExistButton());
        buttonPanel.add(createTopMoverButton());
        buttonPanel.add(createShowAllButton());
        buttonPanel.add(createSaveButton());
        buttonPanel.add(createLoadButton());

        add(buttonPanel, BorderLayout.SOUTH);

    }

    private JPanel createButtonPanel() {
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(0, 36, 90));
        buttonPanel.setOpaque(true);
        buttonPanel.setPreferredSize(new java.awt.Dimension(WIDTH, 150));
        buttonPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 20, 10));
        return buttonPanel;
    }

    private JButton makeButton(String text) {
        JButton button = new JButton(text);
        button.setPreferredSize(new Dimension(200, 60));
        button.setFont(BUTTON_FONT);
        button.setForeground(Color.BLACK);
        return button;
    }

    private JButton createAddButton() {
        JButton button = makeButton("Add New Holding");
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleAddNewHolding();
            }
        });
        return button;
    }

    private JButton createBuyExistButton() {
        JButton button = makeButton("Buy Existing Holding");
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleBuyExistingHolding();
            }
        });
        return button;
    }

    private JButton createTopMoverButton() {
        JButton button = makeButton("Show Top Mover");
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showTopMover();
            }
        });
        return button;
    }

    private JButton createShowAllButton() {
        JButton button = makeButton("View All Holdings");
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                refreshHoldingsList();
            }
        });
        return button;
    }

    private JButton createSaveButton() {
        JButton button = makeButton("Save Portfolio");
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                savePortfolio();
            }
        });
        return button;
    }

    private JButton createLoadButton() {
        JButton button = makeButton("Load Portfolio");
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                loadPortfolio();
            }
        });
        return button;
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
    // EFFECTS: adds a new holding
    private void handleAddNewHolding() {
        HoldingDetails hd = collectDetails();
        if (hd == null) {
            return;
        }

        portfolio.buyNewStock(hd.ticker, hd.name, hd.price, hd.qty, hd.sector, hd.exchange);

        refreshHoldingsList();

    }

    private static class HoldingDetails {
        String ticker;
        String name;
        String sector;
        String exchange;
        int qty;
        double price;
    }

    // EFFECTS: returns user inputted data if it's all valid
    private HoldingDetails collectDetails() {
        HoldingDetails hd = new HoldingDetails();

        if (!fillTicker(hd)) {
            return null;
        }

        if (!fillName(hd)) {
            return null;
        }

        if (!fillSector(hd)) {
            return null;
        }

        if (!fillExchange(hd)) {
            return null;
        }

        if (!fillQty(hd)) {
            return null;
        }

        if (!fillPrice(hd)) {
            return null;
        }

        return hd;
    }

    private boolean fillTicker(HoldingDetails hd) {
        hd.ticker = askForString("Enter ticker symbol:");
        return hd.ticker != null;
    }

    private boolean fillName(HoldingDetails hd) {
        hd.name = askForString("Enter name of stock:");
        return hd.name != null;
    }

    private boolean fillSector(HoldingDetails hd) {
        hd.sector = askForString("Enter sector of the stock:");
        return hd.sector != null;
    }

    private boolean fillExchange(HoldingDetails hd) {
        hd.exchange = askForString("Enter exchange stock is traded on:");
        return hd.exchange != null;
    }

    private boolean fillQty(HoldingDetails hd) {
        hd.qty = askForInt("Enter number of shares purchased:");
        return hd.qty >= 0;
    }

    private boolean fillPrice(HoldingDetails hd) {
        hd.price = askForDouble("Enter purchase price of each share");
        return hd.price >= 0;
    }

    // MODIFIES: this
    // EFFECTS: shows the top mover holding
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

    // MODIFIES: this
    // EFFECTS: buys more of an existing holding
    private void handleBuyExistingHolding() {
        String ticker = askForString("Enter ticker of existing holding");
        if (ticker == null) {
            return;
        }

        ticker = ticker.trim();
        Holding h = portfolio.getHoldingByName(ticker);

        if (h == null) {
            showHoldingNotFoundMessage(ticker);
            return;
        }

        buyForTicker(ticker);
    }

    private void buyForTicker(String ticker) {
        int qty = askForInt("Enter number of shares purchased");
        if (qty < 0) {
            return;
        }

        double price = askForDouble("Enter price that shares were purchased");
        if (price < 0) {
            return;
        }

        portfolio.buy(ticker, price, qty);
        refreshHoldingsList();
    }

    private void showHoldingNotFoundMessage(String ticker) {
        JOptionPane.showMessageDialog(
                PortfolioAppUI.this,
                "No holding found within ticker " + ticker,
                "Holding Not Found",
                JOptionPane.ERROR_MESSAGE);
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
                null);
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

    private void printEventLog() {
        EventLog eventLog = EventLog.getInstance();
        StringBuilder stringBuilder = new StringBuilder();
        for (Event event : eventLog) {
            stringBuilder.append(event.toString()).append("\n");
        }
        System.out.println("Event Log:");
        System.out.println(stringBuilder.toString());
    }
}
