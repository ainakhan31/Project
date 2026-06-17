package com.gym.ui;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

import com.gym.model.Member;
import com.gym.service.GymManager;

/**
 * Main application window for the Gym Management System.
 *
 * <p>
 * This frame controls navigation between all application screens using
 * CardLayout and keeps one shared GymManager instance for the whole application.
 * </p>
 */
public class MainFrame extends JFrame {

    private static final long serialVersionUID = 1L;

    private static final String LOGIN_CARD = "Login";
    private static final String REGISTRATION_CARD = "Registration";
    private static final String DASHBOARD_CARD = "Dashboard";
    private static final String SEARCH_CARD = "Search";
    private static final String UPDATE_CARD = "Update";
    private static final String DELETE_CARD = "Delete";

    private static final Color NAV_COLOR = new Color(28, 43, 64);
    private static final Color NAV_BUTTON_COLOR = new Color(42, 61, 88);
    private static final Color PRIMARY_COLOR = new Color(36, 88, 160);
    private static final Color BACKGROUND_COLOR = new Color(245, 247, 250);
    private static final Font NAV_FONT = new Font("Segoe UI", Font.BOLD, 13);
    private static final Font BRAND_FONT = new Font("Segoe UI", Font.BOLD, 20);

    private GymManager gymManager;
    private Member loggedInMember;
    private CardLayout cardLayout;
    private JPanel cardPanel;
    private JPanel dashboardCard;
    private JButton dashboardButton;
    private JButton searchButton;
    private JButton updateButton;
    private JButton deleteButton;

    /**
     * Creates the main application frame.
     */
    public MainFrame() {
        gymManager = new GymManager();
        initializeFrame();
        createMenuBar();
        createLayout();
        showScreen(LOGIN_CARD);
    }

    /**
     * Configures frame size, title, location, and close behavior.
     */
    private void initializeFrame() {
        setTitle("Gym Management System");
        setSize(1000, 700);
        setMinimumSize(new Dimension(900, 620));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent event) {
                closeApplicationSafely();
            }
        });
    }

    /**
     * Creates the top menu for application navigation.
     */
    private void createMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        JMenu navigationMenu = new JMenu("Navigation");
        navigationMenu.add(createMenuItem("Login", LOGIN_CARD));
        navigationMenu.add(createMenuItem("Registration", REGISTRATION_CARD));
        navigationMenu.add(createMenuItem("Dashboard", DASHBOARD_CARD));
        navigationMenu.add(createMenuItem("Search Members", SEARCH_CARD));
        navigationMenu.add(createMenuItem("Update Member", UPDATE_CARD));
        navigationMenu.add(createMenuItem("Delete Member", DELETE_CARD));

        JMenu appMenu = new JMenu("Application");
        JMenuItem logoutItem = new JMenuItem("Logout");
        logoutItem.addActionListener(event -> logout());

        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.addActionListener(event -> closeApplicationSafely());

        appMenu.add(logoutItem);
        appMenu.add(exitItem);

        menuBar.add(navigationMenu);
        menuBar.add(appMenu);
        setJMenuBar(menuBar);
    }

    /**
     * Creates a menu item that opens the requested card.
     *
     * @param title menu item title
     * @param cardName card to display
     * @return configured menu item
     */
    private JMenuItem createMenuItem(String title, String cardName) {
        JMenuItem menuItem = new JMenuItem(title);
        menuItem.addActionListener(event -> showScreen(cardName));
        return menuItem;
    }

    /**
     * Builds the frame layout with navigation and CardLayout content area.
     */
    private void createLayout() {
        setLayout(new BorderLayout());
        add(createNavigationPanel(), BorderLayout.WEST);

        cardLayout = new CardLayout();
        cardPanel = new JPanel(cardLayout);
        cardPanel.setBackground(BACKGROUND_COLOR);

        cardPanel.add(new LoginPanel(gymManager, this::handleLoginSuccess, this::closeApplicationSafely),
                LOGIN_CARD);
        cardPanel.add(new RegistrationPanel(gymManager), REGISTRATION_CARD);
        dashboardCard = createDashboardPlaceholder();
        cardPanel.add(dashboardCard, DASHBOARD_CARD);
        cardPanel.add(new SearchMemberPanel(gymManager), SEARCH_CARD);
        cardPanel.add(new UpdateMemberPanel(gymManager), UPDATE_CARD);
        cardPanel.add(new DeleteMemberPanel(gymManager), DELETE_CARD);

        add(cardPanel, BorderLayout.CENTER);
        updateNavigationState();
    }

    /**
     * Creates the left-side navigation panel.
     *
     * @return navigation panel
     */
    private JPanel createNavigationPanel() {
        JPanel navigationPanel = new JPanel(new BorderLayout(0, 20));
        navigationPanel.setPreferredSize(new Dimension(210, 0));
        navigationPanel.setBackground(NAV_COLOR);
        navigationPanel.setBorder(BorderFactory.createEmptyBorder(22, 16, 22, 16));

        JLabel brandLabel = new JLabel("<html>Gym<br>Management</html>", SwingConstants.CENTER);
        brandLabel.setFont(BRAND_FONT);
        brandLabel.setForeground(Color.WHITE);
        navigationPanel.add(brandLabel, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel(new GridLayout(0, 1, 0, 10));
        buttonPanel.setOpaque(false);

        buttonPanel.add(createNavButton("Login", LOGIN_CARD));
        buttonPanel.add(createNavButton("Registration", REGISTRATION_CARD));
        dashboardButton = createNavButton("Dashboard", DASHBOARD_CARD);
        searchButton = createNavButton("Search Members", SEARCH_CARD);
        updateButton = createNavButton("Update Member", UPDATE_CARD);
        deleteButton = createNavButton("Delete Member", DELETE_CARD);

        buttonPanel.add(dashboardButton);
        buttonPanel.add(searchButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);

        navigationPanel.add(buttonPanel, BorderLayout.CENTER);

        JButton logoutButton = createStyledButton("Logout");
        logoutButton.addActionListener(event -> logout());
        navigationPanel.add(logoutButton, BorderLayout.SOUTH);

        return navigationPanel;
    }

    /**
     * Creates a navigation button that displays a card.
     *
     * @param text button text
     * @param cardName card to display
     * @return configured button
     */
    private JButton createNavButton(String text, String cardName) {
        JButton button = createStyledButton(text);
        button.addActionListener(event -> showScreen(cardName));
        return button;
    }

    /**
     * Creates a consistently styled navigation button.
     *
     * @param text button text
     * @return styled button
     */
    private JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setFont(NAV_FONT);
        button.setBackground(NAV_BUTTON_COLOR);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(12, 14, 12, 14));
        return button;
    }

    /**
     * Handles successful login and opens the dashboard card.
     *
     * @param member authenticated member
     */
    private void handleLoginSuccess(Member member) {
        loggedInMember = member;
        refreshDashboardCard();
        updateNavigationState();
        showScreen(DASHBOARD_CARD);
    }

    /**
     * Replaces the dashboard card with fresh logged-in member information.
     */
    private void refreshDashboardCard() {
        DashboardPanel dashboardPanel = new DashboardPanel(
                loggedInMember,
                () -> showScreen(UPDATE_CARD),
                () -> showScreen(SEARCH_CARD),
                () -> showScreen(DELETE_CARD),
                this::logout);

        dashboardCard.removeAll();
        dashboardCard.setLayout(new BorderLayout());
        dashboardCard.add(dashboardPanel, BorderLayout.CENTER);
        dashboardCard.revalidate();
        dashboardCard.repaint();
    }

    /**
     * Shows the requested screen if access is allowed.
     *
     * @param cardName card to display
     */
    private void showScreen(String cardName) {
        if (isProtectedCard(cardName) && loggedInMember == null) {
            JOptionPane.showMessageDialog(this,
                    "Please login before opening this screen.",
                    "Login Required",
                    JOptionPane.INFORMATION_MESSAGE);
            cardLayout.show(cardPanel, LOGIN_CARD);
            return;
        }

        if (isProtectedCard(cardName) && !isLoggedInMemberAvailable()) {
            handleMissingLoggedInMember();
            return;
        }

        if (DASHBOARD_CARD.equals(cardName)) {
            refreshDashboardCard();
        }

        cardLayout.show(cardPanel, cardName);
    }

    /**
     * Checks whether a screen requires a logged-in member.
     *
     * @param cardName card name to check
     * @return true if login is required
     */
    private boolean isProtectedCard(String cardName) {
        return DASHBOARD_CARD.equals(cardName)
                || SEARCH_CARD.equals(cardName)
                || UPDATE_CARD.equals(cardName)
                || DELETE_CARD.equals(cardName);
    }

    /**
     * Enables full navigation only after login.
     */
    private void updateNavigationState() {
        boolean loggedIn = loggedInMember != null;
        dashboardButton.setEnabled(loggedIn);
        searchButton.setEnabled(loggedIn);
        updateButton.setEnabled(loggedIn);
        deleteButton.setEnabled(loggedIn);
    }

    /**
     * Verifies that the current logged-in member still exists in the in-memory
     * member list. This prevents stale dashboard access after a member is deleted.
     *
     * @return true if the logged-in member still exists
     */
    private boolean isLoggedInMemberAvailable() {
        return loggedInMember != null
                && gymManager.getMemberByNo(loggedInMember.getMembershipNumber()) != null;
    }

    /**
     * Resets the session when the logged-in member record has been removed.
     */
    private void handleMissingLoggedInMember() {
        loggedInMember = null;
        resetDashboardPlaceholder();
        updateNavigationState();
        JOptionPane.showMessageDialog(this,
                "The logged-in member record no longer exists. Please login again.",
                "Session Ended",
                JOptionPane.INFORMATION_MESSAGE);
        cardLayout.show(cardPanel, LOGIN_CARD);
    }

    /**
     * Logs out the current member and returns to the login screen.
     */
    private void logout() {
        if (loggedInMember == null) {
            showScreen(LOGIN_CARD);
            return;
        }

        int choice = JOptionPane.showConfirmDialog(this,
                "Do you want to logout?",
                "Logout",
                JOptionPane.YES_NO_OPTION);

        if (choice == JOptionPane.YES_OPTION) {
            loggedInMember = null;
            resetDashboardPlaceholder();
            updateNavigationState();
            showScreen(LOGIN_CARD);
        }
    }

    /**
     * Restores the dashboard card to its pre-login placeholder state.
     */
    private void resetDashboardPlaceholder() {
        dashboardCard.removeAll();
        dashboardCard.setLayout(new BorderLayout());
        dashboardCard.add(createDashboardPlaceholderContent(), BorderLayout.CENTER);
        dashboardCard.revalidate();
        dashboardCard.repaint();
    }

    /**
     * Creates a placeholder card shown before login.
     *
     * @return dashboard placeholder panel
     */
    private JPanel createDashboardPlaceholder() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(BACKGROUND_COLOR);
        panel.add(createDashboardPlaceholderContent(), BorderLayout.CENTER);

        return panel;
    }

    /**
     * Creates the placeholder content used inside the dashboard card.
     *
     * @return placeholder content panel
     */
    private JPanel createDashboardPlaceholderContent() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);
        JLabel label = new JLabel("Please login to view the dashboard.", SwingConstants.CENTER);
        label.setFont(new Font("Segoe UI", Font.BOLD, 20));
        label.setForeground(PRIMARY_COLOR);
        panel.add(label, BorderLayout.CENTER);

        return panel;
    }

    /**
     * Confirms and safely closes the application.
     */
    private void closeApplicationSafely() {
        int choice = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to exit Gym Management System?",
                "Exit Application",
                JOptionPane.YES_NO_OPTION);

        if (choice == JOptionPane.YES_OPTION) {
            dispose();
            System.exit(0);
        }
    }

    /**
     * Starts the Gym Management System application.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MainFrame mainFrame = new MainFrame();
            mainFrame.setVisible(true);
        });
    }
}
