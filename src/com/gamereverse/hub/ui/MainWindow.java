package com.gamereverse.hub.ui;

import com.gamereverse.hub.services.AuthenticationService;
import com.gamereverse.hub.utils.ColorUtils;

import javax.swing.*;
import java.awt.*;

/**
 * MainWindow - Main application window that manages screen transitions
 * Demonstrates window lifecycle management and component switching
 */
public class MainWindow extends JFrame {
    private CardLayout cardLayout;
    private JPanel mainPanel;
    private LoginPanel loginPanel;
    private DashboardPanel dashboardPanel;
    private static final String LOGIN_CARD = "LOGIN";
    private static final String DASHBOARD_CARD = "DASHBOARD";

    public MainWindow() {
        super("GameVerse Hub");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 700);
        setLocationRelativeTo(null);
        setResizable(false);

        // Set window icon color (using a solid color as fallback)
        setBackground(ColorUtils.DARK_BG);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
        mainPanel.setBackground(ColorUtils.DARK_BG);

        // Create login panel
        loginPanel = new LoginPanel(this::showDashboard);
        mainPanel.add(loginPanel, LOGIN_CARD);

        add(mainPanel);

        setVisible(true);
        cardLayout.show(mainPanel, LOGIN_CARD);
    }

    /**
     * Show dashboard after successful login
     */
    private void showDashboard() {
        loginPanel.cleanup(); // Clean up login panel resources

        // Create dashboard panel
        dashboardPanel = new DashboardPanel(this::showLogin);
        mainPanel.add(dashboardPanel, DASHBOARD_CARD);
        cardLayout.show(mainPanel, DASHBOARD_CARD);
    }

    /**
     * Show login screen (for logout)
     */
    private void showLogin() {
        if (dashboardPanel != null) {
            dashboardPanel.cleanup(); // Clean up dashboard resources
            mainPanel.remove(dashboardPanel);
            dashboardPanel = null;
        }

        // Create new login panel
        loginPanel = new LoginPanel(this::showDashboard);
        mainPanel.removeAll();
        mainPanel.add(loginPanel, LOGIN_CARD);
        cardLayout.show(mainPanel, LOGIN_CARD);
        mainPanel.revalidate();
    }

    /**
     * Get main panel for debugging
     */
    public JPanel getMainPanel() {
        return mainPanel;
    }
}
