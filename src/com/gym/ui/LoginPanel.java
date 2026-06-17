package com.gym.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.time.LocalDate;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

import com.gym.model.Member;
import com.gym.service.GymManager;
import com.gym.utils.ValidationUtil;

/**
 * Login screen for the Gym Management System.
 */
public class LoginPanel extends JPanel {

    private static final long serialVersionUID = 1L;

    private static final Color BACKGROUND_COLOR = new Color(245, 247, 250);
    private static final Color PANEL_COLOR = Color.WHITE;
    private static final Color PRIMARY_COLOR = new Color(36, 88, 160);
    private static final Color LOGIN_BUTTON_COLOR = new Color(31, 122, 73);
    private static final Color EXIT_BUTTON_COLOR = new Color(120, 120, 120);
    private static final Font TITLE_FONT = new Font("Segoe UI", Font.BOLD, 28);
    private static final Font SUBTITLE_FONT = new Font("Segoe UI", Font.PLAIN, 14);
    private static final Font LABEL_FONT = new Font("Segoe UI", Font.BOLD, 14);
    private static final Font FIELD_FONT = new Font("Segoe UI", Font.PLAIN, 14);

    private GymManager gymManager;
    private LoginSuccessListener loginSuccessListener;
    private Runnable exitHandler;
    private JTextField membershipNumberField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private JButton exitButton;

    /**
     * Creates a login panel with its own manager instance.
     */
    public LoginPanel() {
        this(createDemoManager());
    }

    /**
     * Creates a login panel using the shared gym manager.
     *
     * @param gymManager service object used for authentication
     */
    public LoginPanel(GymManager gymManager) {
        this(gymManager, null, null);
    }

    /**
     * Creates a login panel using the shared gym manager and optional callbacks.
     *
     * @param gymManager service object used for authentication
     * @param loginSuccessListener callback called after successful login
     * @param exitHandler callback called when Exit is selected
     */
    public LoginPanel(GymManager gymManager, LoginSuccessListener loginSuccessListener,
            Runnable exitHandler) {
        this.gymManager = gymManager;
        this.loginSuccessListener = loginSuccessListener;
        this.exitHandler = exitHandler;
        initializePanel();
        createComponents();
    }

    /**
     * Configures the main panel.
     */
    private void initializePanel() {
        setLayout(new GridBagLayout());
        setBackground(BACKGROUND_COLOR);
        setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
    }

    /**
     * Creates the centered login form and places all controls.
     */
    private void createComponents() {
        JPanel loginCard = new JPanel(new GridBagLayout());
        loginCard.setBackground(PANEL_COLOR);
        loginCard.setPreferredSize(new Dimension(430, 360));
        loginCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 225, 232)),
                BorderFactory.createEmptyBorder(28, 34, 28, 34)));

        GridBagConstraints constraints = new GridBagConstraints();
        constraints.insets = new Insets(8, 8, 8, 8);
        constraints.fill = GridBagConstraints.HORIZONTAL;
        constraints.weightx = 1.0;

        JLabel titleLabel = new JLabel("Gym Management System", SwingConstants.CENTER);
        titleLabel.setFont(TITLE_FONT);
        titleLabel.setForeground(PRIMARY_COLOR);

        constraints.gridx = 0;
        constraints.gridy = 0;
        constraints.gridwidth = 2;
        loginCard.add(titleLabel, constraints);

        JLabel subtitleLabel = new JLabel("Member Login", SwingConstants.CENTER);
        subtitleLabel.setFont(SUBTITLE_FONT);
        subtitleLabel.setForeground(new Color(90, 90, 90));

        constraints.gridy++;
        constraints.insets = new Insets(0, 8, 22, 8);
        loginCard.add(subtitleLabel, constraints);

        constraints.gridwidth = 1;
        constraints.insets = new Insets(8, 8, 8, 8);

        membershipNumberField = createTextField();
        addFormRow(loginCard, "Membership Number", membershipNumberField, constraints);

        passwordField = new JPasswordField(20);
        passwordField.setFont(FIELD_FONT);
        passwordField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(190, 197, 205)),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)));
        addFormRow(loginCard, "Password", passwordField, constraints);

        loginButton = createButton("Login", LOGIN_BUTTON_COLOR);
        exitButton = createButton("Exit", EXIT_BUTTON_COLOR);

        loginButton.addActionListener(event -> loginMember());
        exitButton.addActionListener(event -> exitApplication());

        JPanel buttonPanel = new JPanel(new GridBagLayout());
        buttonPanel.setOpaque(false);
        GridBagConstraints buttonConstraints = new GridBagConstraints();
        buttonConstraints.insets = new Insets(5, 6, 5, 6);
        buttonConstraints.fill = GridBagConstraints.HORIZONTAL;
        buttonConstraints.weightx = 1.0;

        buttonConstraints.gridx = 0;
        buttonPanel.add(loginButton, buttonConstraints);

        buttonConstraints.gridx = 1;
        buttonPanel.add(exitButton, buttonConstraints);

        constraints.gridx = 0;
        constraints.gridy++;
        constraints.gridwidth = 2;
        constraints.insets = new Insets(20, 8, 8, 8);
        loginCard.add(buttonPanel, constraints);

        add(loginCard);
    }

    /**
     * Adds a label and field to the login form.
     *
     * @param parent panel receiving the components
     * @param labelText text for the label
     * @param component input component
     * @param constraints layout constraints
     */
    private void addFormRow(JPanel parent, String labelText, java.awt.Component component,
            GridBagConstraints constraints) {
        JLabel label = new JLabel(labelText);
        label.setFont(LABEL_FONT);
        label.setForeground(new Color(45, 45, 45));

        constraints.gridx = 0;
        constraints.weightx = 0.35;
        parent.add(label, constraints);

        constraints.gridx = 1;
        constraints.weightx = 0.65;
        parent.add(component, constraints);

        constraints.gridy++;
    }

    /**
     * Creates a consistently styled text field.
     *
     * @return styled text field
     */
    private JTextField createTextField() {
        JTextField textField = new JTextField(20);
        textField.setFont(FIELD_FONT);
        textField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(190, 197, 205)),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)));
        return textField;
    }

    /**
     * Creates a consistently styled button.
     *
     * @param text button text
     * @param color background color
     * @return styled button
     */
    private JButton createButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(10, 24, 10, 24));
        return button;
    }

    /**
     * Validates login fields and authenticates the member.
     */
    private void loginMember() {
        String membershipNumber = membershipNumberField.getText().trim();
        String password = new String(passwordField.getPassword());

        if (!ValidationUtil.isNotBlank(membershipNumber)) {
            showErrorMessage("Membership number is required.");
            return;
        }

        if (!ValidationUtil.isNotBlank(password)) {
            showErrorMessage("Password is required.");
            return;
        }

        Member loggedInMember = gymManager.login(membershipNumber, password);

        if (loggedInMember == null) {
            showErrorMessage("Invalid membership number or password.");
            return;
        }

        if (loginSuccessListener != null) {
            loginSuccessListener.onLoginSuccess(loggedInMember);
        } else {
            openDashboard(loggedInMember);
        }
    }

    /**
     * Opens the dashboard after successful login.
     *
     * @param member authenticated member
     */
    private void openDashboard(Member member) {
        JFrame dashboardFrame = new JFrame("Gym Management System - Dashboard");
        dashboardFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        dashboardFrame.setSize(700, 450);
        dashboardFrame.setLocationRelativeTo(this);
        dashboardFrame.setLayout(new BorderLayout());
        dashboardFrame.add(new DashboardPanel(member), BorderLayout.CENTER);
        dashboardFrame.setVisible(true);

        JFrame loginFrame = (JFrame) SwingUtilities.getWindowAncestor(this);
        if (loginFrame != null) {
            loginFrame.dispose();
        }
    }

    /**
     * Exits the application after user confirmation.
     */
    private void exitApplication() {
        int choice = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to exit?",
                "Exit Application",
                JOptionPane.YES_NO_OPTION);

        if (choice == JOptionPane.YES_OPTION) {
            if (exitHandler != null) {
                exitHandler.run();
            } else {
                System.exit(0);
            }
        }
    }

    /**
     * Displays an error message dialog.
     *
     * @param message message to display
     */
    private void showErrorMessage(String message) {
        JOptionPane.showMessageDialog(this, message, "Login Error", JOptionPane.ERROR_MESSAGE);
    }

    /**
     * Creates a demo manager so this panel can be run directly during development.
     *
     * @return manager containing one sample member
     */
    private static GymManager createDemoManager() {
        GymManager manager = new GymManager();
        Member demoMember = new Member("Demo Member", 25, "Male", "03001234567",
                "Demo Address", LocalDate.now(), "123456", 2500.0, 500.0, 3000.0);
        manager.register(demoMember);
        return manager;
    }

    /**
     * Runs the login screen as a standalone Swing application.
     *
     * <p>
     * Demo login credentials are printed in the window title for testing:
     * membership number is GYM1001 and password is 123456 when no other members
     * have been created in the JVM.
     * </p>
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Gym Management System - Login | Demo: GYM1001 / 123456");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(760, 520);
            frame.setLocationRelativeTo(null);
            frame.add(new LoginPanel());
            frame.setVisible(true);
        });
    }

    /**
     * Callback interface used by MainFrame to navigate after successful login.
     */
    public interface LoginSuccessListener {

        /**
         * Called when a member logs in successfully.
         *
         * @param member authenticated member
         */
        void onLoginSuccess(Member member);
    }
}
