package com.gym.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.Window;
import java.time.format.DateTimeFormatter;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

import com.gym.model.Member;

/**
 * Dashboard screen used to display logged-in member information.
 */
public class DashboardPanel extends JPanel {

    private static final long serialVersionUID = 1L;

    private static final Color BACKGROUND_COLOR = new Color(245, 247, 250);
    private static final Color HEADER_COLOR = new Color(36, 88, 160);
    private static final Color CARD_COLOR = Color.WHITE;
    private static final Color TEXT_COLOR = new Color(40, 40, 40);
    private static final Color MUTED_TEXT_COLOR = new Color(95, 95, 95);
    private static final Color UPDATE_COLOR = new Color(31, 122, 73);
    private static final Color SEARCH_COLOR = new Color(36, 88, 160);
    private static final Color DELETE_COLOR = new Color(190, 60, 55);
    private static final Color LOGOUT_COLOR = new Color(95, 95, 95);

    private static final Font TITLE_FONT = new Font("Segoe UI", Font.BOLD, 26);
    private static final Font SUBTITLE_FONT = new Font("Segoe UI", Font.PLAIN, 15);
    private static final Font CARD_TITLE_FONT = new Font("Segoe UI", Font.BOLD, 13);
    private static final Font CARD_VALUE_FONT = new Font("Segoe UI", Font.PLAIN, 16);
    private static final Font BUTTON_FONT = new Font("Segoe UI", Font.BOLD, 13);

    private Member loggedInMember;
    private Runnable updateAction;
    private Runnable searchAction;
    private Runnable deleteAction;
    private Runnable logoutAction;

    /**
     * Creates the dashboard for the logged-in member.
     *
     * @param loggedInMember member whose information should be displayed
     */
    public DashboardPanel(Member loggedInMember) {
        this(loggedInMember, null, null, null, null);
    }

    /**
     * Creates the dashboard with callbacks for navigation buttons.
     *
     * @param loggedInMember member whose information should be displayed
     * @param updateAction action for Update Profile button
     * @param searchAction action for Search Members button
     * @param deleteAction action for Delete Member button
     * @param logoutAction action for Logout button
     */
    public DashboardPanel(Member loggedInMember, Runnable updateAction, Runnable searchAction,
            Runnable deleteAction, Runnable logoutAction) {
        this.loggedInMember = loggedInMember;
        this.updateAction = updateAction;
        this.searchAction = searchAction;
        this.deleteAction = deleteAction;
        this.logoutAction = logoutAction;
        initializePanel();
        createHeader();
        createInformationArea();
        createButtonArea();
    }

    /**
     * Sets the main panel layout and background.
     */
    private void initializePanel() {
        setLayout(new BorderLayout(0, 18));
        setBackground(BACKGROUND_COLOR);
        setBorder(BorderFactory.createEmptyBorder(22, 26, 22, 26));
    }

    /**
     * Creates the top dashboard header with gym branding and member welcome text.
     */
    private void createHeader() {
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(HEADER_COLOR);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(22, 26, 22, 26));

        JLabel titleLabel = new JLabel("Gym Management Dashboard");
        titleLabel.setFont(TITLE_FONT);
        titleLabel.setForeground(Color.WHITE);

        JLabel subtitleLabel = new JLabel("Welcome, " + getValue(getMemberName()));
        subtitleLabel.setFont(SUBTITLE_FONT);
        subtitleLabel.setForeground(new Color(225, 235, 250));

        JPanel textPanel = new JPanel(new GridLayout(2, 1, 0, 4));
        textPanel.setOpaque(false);
        textPanel.add(titleLabel);
        textPanel.add(subtitleLabel);

        headerPanel.add(textPanel, BorderLayout.CENTER);
        add(headerPanel, BorderLayout.NORTH);
    }

    /**
     * Creates responsive information cards for member details.
     */
    private void createInformationArea() {
        JPanel contentPanel = new JPanel(new GridBagLayout());
        contentPanel.setOpaque(false);

        JPanel cardGrid = new JPanel(new GridLayout(0, 2, 16, 16));
        cardGrid.setOpaque(false);

        cardGrid.add(createInfoCard("Membership Number", getValue(getMembershipNumber())));
        cardGrid.add(createInfoCard("Name", getValue(getMemberName())));
        cardGrid.add(createInfoCard("Age", getAgeText()));
        cardGrid.add(createInfoCard("Gender", getValue(getGender())));
        cardGrid.add(createInfoCard("Phone", getValue(getPhone())));
        cardGrid.add(createInfoCard("Address", getValue(getAddress())));
        cardGrid.add(createInfoCard("Join Date", getFormattedJoinDate()));
        cardGrid.add(createInfoCard("Monthly Fee", getMonthlyFeeText()));
        cardGrid.add(createInfoCard("Cardio Fee", getCardioFeeText()));
        cardGrid.add(createInfoCard("Paid Amount", getPaidAmountText()));

        GridBagConstraints constraints = new GridBagConstraints();
        constraints.gridx = 0;
        constraints.gridy = 0;
        constraints.fill = GridBagConstraints.BOTH;
        constraints.weightx = 1.0;
        constraints.weighty = 1.0;
        contentPanel.add(cardGrid, constraints);

        add(contentPanel, BorderLayout.CENTER);
    }

    /**
     * Creates a single information card.
     *
     * @param title field title
     * @param value field value
     * @return styled card panel
     */
    private JPanel createInfoCard(String title, String value) {
        JPanel card = new JPanel(new BorderLayout(0, 8));
        card.setBackground(CARD_COLOR);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(222, 226, 232)),
                BorderFactory.createEmptyBorder(16, 18, 16, 18)));
        card.setMinimumSize(new Dimension(230, 84));

        JLabel titleLabel = new JLabel(title.toUpperCase());
        titleLabel.setFont(CARD_TITLE_FONT);
        titleLabel.setForeground(MUTED_TEXT_COLOR);

        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(CARD_VALUE_FONT);
        valueLabel.setForeground(TEXT_COLOR);
        valueLabel.setToolTipText(value);

        card.add(titleLabel, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);
        return card;
    }

    /**
     * Creates the bottom action button area.
     */
    private void createButtonArea() {
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 0));
        buttonPanel.setOpaque(false);

        JButton updateButton = createButton("Update Profile", UPDATE_COLOR);
        JButton searchButton = createButton("Search Members", SEARCH_COLOR);
        JButton deleteButton = createButton("Delete Member", DELETE_COLOR);
        JButton logoutButton = createButton("Logout", LOGOUT_COLOR);

        updateButton.addActionListener(event -> runActionOrMessage(updateAction, "Update Profile"));
        searchButton.addActionListener(event -> runActionOrMessage(searchAction, "Search Members"));
        deleteButton.addActionListener(event -> runActionOrMessage(deleteAction, "Delete Member"));
        logoutButton.addActionListener(event -> logout());

        buttonPanel.add(updateButton);
        buttonPanel.add(searchButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(logoutButton);

        add(buttonPanel, BorderLayout.SOUTH);
    }

    /**
     * Creates a styled dashboard action button.
     *
     * @param text button text
     * @param color button background color
     * @return styled button
     */
    private JButton createButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFont(BUTTON_FONT);
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(10, 18, 10, 18));
        return button;
    }

    /**
     * Displays a temporary message until the related screen is implemented.
     *
     * @param featureName selected feature name
     */
    private void showFeatureMessage(String featureName) {
        JOptionPane.showMessageDialog(this,
                featureName + " screen will be implemented next.",
                featureName,
                JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Runs a navigation action when available, otherwise displays a safe fallback
     * message.
     *
     * @param action action to run
     * @param featureName feature name for fallback message
     */
    private void runActionOrMessage(Runnable action, String featureName) {
        if (action != null) {
            action.run();
        } else {
            showFeatureMessage(featureName);
        }
    }

    /**
     * Logs out by closing the dashboard window.
     */
    private void logout() {
        if (logoutAction != null) {
            logoutAction.run();
            return;
        }

        int choice = JOptionPane.showConfirmDialog(this,
                "Do you want to logout?",
                "Logout",
                JOptionPane.YES_NO_OPTION);

        if (choice == JOptionPane.YES_OPTION) {
            Window window = SwingUtilities.getWindowAncestor(this);

            if (window != null) {
                window.dispose();
            }
        }
    }

    /**
     * Formats the member join date for display.
     *
     * @return formatted join date or N/A
     */
    private String getFormattedJoinDate() {
        if (loggedInMember == null) {
            return "N/A";
        }

        if (loggedInMember.getJoinDate() == null) {
            return "N/A";
        }

        return loggedInMember.getJoinDate().format(DateTimeFormatter.ofPattern("dd MMM yyyy"));
    }

    /**
     * Formats fee amounts for display.
     *
     * @param amount fee amount
     * @return formatted amount
     */
    private String formatAmount(double amount) {
        return String.format("%.2f", amount);
    }

    /**
     * Converts blank text values to a readable placeholder.
     *
     * @param value text value
     * @return display value
     */
    private String getValue(String value) {
        if (value == null || value.trim().isEmpty()) {
            return "N/A";
        }

        return value;
    }

    private String getMembershipNumber() {
        return loggedInMember == null ? null : loggedInMember.getMembershipNumber();
    }

    private String getMemberName() {
        return loggedInMember == null ? null : loggedInMember.getFullName();
    }

    private String getAgeText() {
        return loggedInMember == null ? "N/A" : String.valueOf(loggedInMember.getAge());
    }

    private String getGender() {
        return loggedInMember == null ? null : loggedInMember.getGender();
    }

    private String getPhone() {
        return loggedInMember == null ? null : loggedInMember.getPhone();
    }

    private String getAddress() {
        return loggedInMember == null ? null : loggedInMember.getAddress();
    }

    private String getMonthlyFeeText() {
        return loggedInMember == null ? "N/A" : formatAmount(loggedInMember.getMonthlyFee());
    }

    private String getCardioFeeText() {
        return loggedInMember == null ? "N/A" : formatAmount(loggedInMember.getCardioFee());
    }

    private String getPaidAmountText() {
        return loggedInMember == null ? "N/A" : formatAmount(loggedInMember.getPaidAmount());
    }
}
