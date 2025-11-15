package ui;

import javax.swing.JFrame;
import javax.swing.WindowConstants;

public class PortfolioAppUI extends JFrame {

    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;

    public PortfolioAppUI() {
        setTitle("Stock Portfolio Tracker");
        setSize(WIDTH, HEIGHT);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setLayout(null);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        new PortfolioAppUI();
    }

}
