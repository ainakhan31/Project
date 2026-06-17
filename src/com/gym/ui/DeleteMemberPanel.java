package com.gym.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.time.format.DateTimeFormatter;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

import com.gym.model.Member;
import com.gym.service.GymManager;
import com.gym.utils.ValidationUtil;

/**
 * Panel used to search and delete an existing gym member.
 */
public class DeleteMemberPanel extends JPanel {

    private static final long serialVersionUID = 1L;

    private static final Color BACKGROUND_COLOR = new Color(245, 247, 250);
    private static final Color PRIMARY_COLOR = new Color(36, 88, 160);
    private static final Color DELETE_COLOR = new Color(190, 60, 55);
    private static final Color CLEAR_COLOR = new Color(105, 105, 105);
    private static final Font TITLE_FONT = new Font("Segoe UI", Font.BOLD, 24);
    private static final Font LABEL_FONT = new Font("Segoe UI", Font.BOLD, 14);
    private static final Font VALUE_FONT = new Font("Segoe UI", Font.PLAIN, 14);
    private static final Font BUTTON_FONT = new Font("Segoe UI", Font.BOLD, 13);

    private GymManager gymManager;
    private Member selectedMember;

    private JTextField searchMembershipField;
    private JLabel membershipNumberValue;
    private JLabel nameValue;
    private JLabel ageValue;
    private JLabel genderValue;
    private JLabel phoneValue;
    private JLabel addressValue;
    private JLabel joinDateValue;
    private JLabel monthlyFeeValue;
    private JLabel cardioFeeValue;
    private JLabel paidAmountValue;
    private JButton searchButton;
    private JButton deleteButton;
    private JButton clearButton;

    /**
     * Creates a delete panel with its own manager instance.
     */
    public DeleteMemberPanel() {
        this(new GymManager());
    }

    /**
     * Creates a delete panel using the provided manager.
     *
     * @param gymManager service object used to search and delete members
     */
    public DeleteMemberPanel(GymManager gymManager) {
        this.gymManager = gymManager;
        initializePanel();
        createComponents();
        clearMemberDetails();
        deleteButton.setEnabled(false);
    }

    /**
     * Configures main panel layout and appearance.
     */
    private void initializePanel() {
        setLayout(new BorderLayout(0, 18));
        setBackground(BACKGROUND_COLOR);
        setBorder(BorderFactory.createEmptyBorder(24, 32, 24, 32));
    }

    /**
     * Creates title, search controls, details panel, and buttons.
     */
    private void createComponents() {
        JLabel titleLabel = new JLabel("Delete Member", SwingConstants.CENTER);
        titleLabel.setFont(TITLE_FONT);
        titleLabel.setForeground(PRIMARY_COLOR);
        add(titleLabel, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new BorderLayout(0, 18));
        centerPanel.setOpaque(false);
        centerPanel.add(createSearchPanel(), BorderLayout.NORTH);
        centerPanel.add(createDetailsPanel(), BorderLayout.CENTER);
        centerPanel.add(createButtonPanel(), BorderLayout.SOUTH);

        add(centerPanel, BorderLayout.CENTER);
    }

    /**
     * Creates the membership number search controls.
     *
     * @return search panel
     */
    private JPanel createSearchPanel() {
        JPanel searchPanel = new JPanel(new GridBagLayout());
        searchPanel.setOpaque(false);

        GridBagConstraints constraints = new GridBagConstraints();
        constraints.insets = new Insets(8, 8, 8, 8);
        constraints.fill = GridBagConstraints.HORIZONTAL;

        JLabel searchLabel = createLabel("Membership Number");
        searchMembershipField = new JTextField(24);
        searchMembershipField.setFont(VALUE_FONT);
        searchMembershipField.setBorder(createFieldBorder());

        searchButton = createButton("Search", PRIMARY_COLOR);
        searchButton.addActionListener(event -> searchMember());

        constraints.gridx = 0;
        constraints.gridy = 0;
        constraints.weightx = 0.25;
        searchPanel.add(searchLabel, constraints);

        constraints.gridx = 1;
        constraints.weightx = 0.60;
        searchPanel.add(searchMembershipField, constraints);

        constraints.gridx = 2;
        constraints.weightx = 0.15;
        searchPanel.add(searchButton, constraints);

        return searchPanel;
    }

    /**
     * Creates the read-only member details display.
     *
     * @return details panel
     */
    private JPanel createDetailsPanel() {
        JPanel detailsPanel = new JPanel(new GridBagLayout());
        detailsPanel.setBackground(Color.WHITE);
        detailsPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 225, 232)),
                BorderFactory.createEmptyBorder(18, 22, 18, 22)));

        GridBagConstraints constraints = new GridBagConstraints();
        constraints.insets = new Insets(8, 8, 8, 8);
        constraints.fill = GridBagConstraints.HORIZONTAL;
        constraints.weightx = 1.0;

        membershipNumberValue = createValueLabel();
        addDetailRow(detailsPanel, "Membership Number", membershipNumberValue, constraints);

        nameValue = createValueLabel();
        addDetailRow(detailsPanel, "Name", nameValue, constraints);

        ageValue = createValueLabel();
        addDetailRow(detailsPanel, "Age", ageValue, constraints);

        genderValue = createValueLabel();
        addDetailRow(detailsPanel, "Gender", genderValue, constraints);

        phoneValue = createValueLabel();
        addDetailRow(detailsPanel, "Phone", phoneValue, constraints);

        addressValue = createValueLabel();
        addDetailRow(detailsPanel, "Address", addressValue, constraints);

        joinDateValue = createValueLabel();
        addDetailRow(detailsPanel, "Join Date", joinDateValue, constraints);

        monthlyFeeValue = createValueLabel();
        addDetailRow(detailsPanel, "Monthly Fee", monthlyFeeValue, constraints);

        cardioFeeValue = createValueLabel();
        addDetailRow(detailsPanel, "Cardio Fee", cardioFeeValue, constraints);

        paidAmountValue = createValueLabel();
        addDetailRow(detailsPanel, "Paid Amount", paidAmountValue, constraints);

        return detailsPanel;
    }

    /**
     * Adds one read-only member detail row.
     *
     * @param parent details panel
     * @param labelText field label
     * @param valueLabel value label
     * @param constraints shared layout constraints
     */
    private void addDetailRow(JPanel parent, String labelText, JLabel valueLabel,
            GridBagConstraints constraints) {
        constraints.gridx = 0;
        constraints.weightx = 0.30;
        parent.add(createLabel(labelText), constraints);

        constraints.gridx = 1;
        constraints.weightx = 0.70;
        parent.add(valueLabel, constraints);

        constraints.gridy++;
    }

    /**
     * Creates the delete and clear buttons.
     *
     * @return button panel
     */
    private JPanel createButtonPanel() {
        JPanel buttonPanel = new JPanel(new GridBagLayout());
        buttonPanel.setOpaque(false);

        GridBagConstraints constraints = new GridBagConstraints();
        constraints.insets = new Insets(8, 8, 8, 8);
        constraints.fill = GridBagConstraints.HORIZONTAL;
        constraints.weightx = 1.0;

        deleteButton = createButton("Delete Member", DELETE_COLOR);
        clearButton = createButton("Clear", CLEAR_COLOR);

        deleteButton.addActionListener(event -> deleteMember());
        clearButton.addActionListener(event -> clearScreen());

        constraints.gridx = 0;
        buttonPanel.add(deleteButton, constraints);

        constraints.gridx = 1;
        buttonPanel.add(clearButton, constraints);

        return buttonPanel;
    }

    /**
     * Searches for a member by exact membership number.
     */
    private void searchMember() {
        String membershipNumber = searchMembershipField.getText().trim();

        if (!ValidationUtil.isNotBlank(membershipNumber)) {
            showErrorMessage("Membership number is required.");
            return;
        }

        Member member = gymManager.getMemberByNo(membershipNumber);

        if (member == null) {
            selectedMember = null;
            clearMemberDetails();
            deleteButton.setEnabled(false);
            JOptionPane.showMessageDialog(this,
                    "Member not found.",
                    "Search Result",
                    JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        selectedMember = member;
        displayMemberDetails(member);
        deleteButton.setEnabled(true);
    }

    /**
     * Displays all member details on screen.
     *
     * @param member member to display
     */
    private void displayMemberDetails(Member member) {
        membershipNumberValue.setText(getValue(member.getMembershipNumber()));
        nameValue.setText(getValue(member.getFullName()));
        ageValue.setText(String.valueOf(member.getAge()));
        genderValue.setText(getValue(member.getGender()));
        phoneValue.setText(getValue(member.getPhone()));
        addressValue.setText(getValue(member.getAddress()));
        joinDateValue.setText(getJoinDateText(member));
        monthlyFeeValue.setText(formatAmount(member.getMonthlyFee()));
        cardioFeeValue.setText(formatAmount(member.getCardioFee()));
        paidAmountValue.setText(formatAmount(member.getPaidAmount()));
    }

    /**
     * Confirms and deletes the selected member from the manager ArrayList.
     */
    private void deleteMember() {
        if (selectedMember == null) {
            showErrorMessage("Please search for a member before deleting.");
            return;
        }

        int choice = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete this member?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION);

        if (choice != JOptionPane.YES_OPTION) {
            return;
        }

        boolean deleted = gymManager.deleteMember(selectedMember.getMembershipNumber());

        if (deleted) {
            JOptionPane.showMessageDialog(this,
                    "Member deleted successfully.",
                    "Delete Successful",
                    JOptionPane.INFORMATION_MESSAGE);
            clearScreen();
        } else {
            showErrorMessage("Unable to delete member. Member may no longer exist.");
        }
    }

    /**
     * Clears the complete screen after deletion or reset.
     */
    private void clearScreen() {
        searchMembershipField.setText("");
        selectedMember = null;
        clearMemberDetails();
        deleteButton.setEnabled(false);
        searchMembershipField.requestFocusInWindow();
    }

    /**
     * Clears displayed member detail labels.
     */
    private void clearMemberDetails() {
        membershipNumberValue.setText("N/A");
        nameValue.setText("N/A");
        ageValue.setText("N/A");
        genderValue.setText("N/A");
        phoneValue.setText("N/A");
        addressValue.setText("N/A");
        joinDateValue.setText("N/A");
        monthlyFeeValue.setText("N/A");
        cardioFeeValue.setText("N/A");
        paidAmountValue.setText("N/A");
    }

    /**
     * Creates a styled field label.
     *
     * @param text label text
     * @return styled label
     */
    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(LABEL_FONT);
        label.setForeground(new Color(45, 45, 45));
        return label;
    }

    /**
     * Creates a styled value label.
     *
     * @return styled value label
     */
    private JLabel createValueLabel() {
        JLabel label = new JLabel("N/A");
        label.setFont(VALUE_FONT);
        label.setForeground(new Color(55, 55, 55));
        return label;
    }

    /**
     * Creates a shared text field border.
     *
     * @return field border
     */
    private javax.swing.border.Border createFieldBorder() {
        return BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(190, 197, 205)),
                BorderFactory.createEmptyBorder(7, 10, 7, 10));
    }

    /**
     * Creates a styled button.
     *
     * @param text button text
     * @param color button color
     * @return styled button
     */
    private JButton createButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFont(BUTTON_FONT);
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        return button;
    }

    /**
     * Formats a join date for display.
     *
     * @param member member containing join date
     * @return formatted date text
     */
    private String getJoinDateText(Member member) {
        if (member.getJoinDate() == null) {
            return "N/A";
        }

        return member.getJoinDate().format(DateTimeFormatter.ofPattern("dd MMM yyyy"));
    }

    /**
     * Formats money amounts with two decimal places.
     *
     * @param amount amount to format
     * @return formatted amount
     */
    private String formatAmount(double amount) {
        return String.format("%.2f", amount);
    }

    /**
     * Converts missing text values into a readable placeholder.
     *
     * @param value value to check
     * @return display-safe value
     */
    private String getValue(String value) {
        if (value == null || value.trim().isEmpty()) {
            return "N/A";
        }

        return value;
    }

    /**
     * Displays an error dialog.
     *
     * @param message message to display
     */
    private void showErrorMessage(String message) {
        JOptionPane.showMessageDialog(this, message, "Delete Error", JOptionPane.ERROR_MESSAGE);
    }
}
