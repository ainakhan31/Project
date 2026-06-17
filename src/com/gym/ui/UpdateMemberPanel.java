package com.gym.ui;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

import com.gym.model.Member;
import com.gym.service.GymManager;
import com.gym.utils.FeeCalculator;
import com.gym.utils.ValidationUtil;

/**
 * Panel used to search and update an existing gym member.
 */
public class UpdateMemberPanel extends JPanel {

    private static final long serialVersionUID = 1L;

    private static final Color BACKGROUND_COLOR = new Color(245, 247, 250);
    private static final Color PRIMARY_COLOR = new Color(36, 88, 160);
    private static final Color UPDATE_COLOR = new Color(31, 122, 73);
    private static final Color CLEAR_COLOR = new Color(105, 105, 105);
    private static final Font TITLE_FONT = new Font("Segoe UI", Font.BOLD, 24);
    private static final Font LABEL_FONT = new Font("Segoe UI", Font.BOLD, 14);
    private static final Font FIELD_FONT = new Font("Segoe UI", Font.PLAIN, 14);
    private static final Font BUTTON_FONT = new Font("Segoe UI", Font.BOLD, 13);

    private GymManager gymManager;
    private Member currentMember;

    private JTextField searchMembershipField;
    private JTextField membershipNumberField;
    private JTextField nameField;
    private JTextField phoneField;
    private JTextField addressField;
    private JPasswordField passwordField;
    private JTextField monthlyFeeField;
    private JTextField cardioFeeField;
    private JTextField paidAmountField;
    private JButton searchButton;
    private JButton updateButton;
    private JButton clearButton;

    /**
     * Creates an update panel with its own manager instance.
     */
    public UpdateMemberPanel() {
        this(new GymManager());
    }

    /**
     * Creates an update panel using the provided manager.
     *
     * @param gymManager service object used to find and update members
     */
    public UpdateMemberPanel(GymManager gymManager) {
        this.gymManager = gymManager;
        initializePanel();
        createComponents();
        setFormEnabled(false);
    }

    /**
     * Configures panel layout and appearance.
     */
    private void initializePanel() {
        setLayout(new GridBagLayout());
        setBackground(BACKGROUND_COLOR);
        setBorder(BorderFactory.createEmptyBorder(24, 36, 24, 36));
    }

    /**
     * Creates and arranges all update form components.
     */
    private void createComponents() {
        GridBagConstraints constraints = new GridBagConstraints();
        constraints.insets = new Insets(8, 8, 8, 8);
        constraints.fill = GridBagConstraints.HORIZONTAL;
        constraints.weightx = 1.0;

        JLabel titleLabel = new JLabel("Update Member Profile", SwingConstants.CENTER);
        titleLabel.setFont(TITLE_FONT);
        titleLabel.setForeground(PRIMARY_COLOR);

        constraints.gridx = 0;
        constraints.gridy = 0;
        constraints.gridwidth = 3;
        add(titleLabel, constraints);

        constraints.gridy++;
        constraints.gridwidth = 1;
        constraints.insets = new Insets(18, 8, 12, 8);

        JLabel searchLabel = createLabel("Membership Number");
        searchMembershipField = createTextField();
        searchButton = createButton("Search", PRIMARY_COLOR);
        searchButton.addActionListener(event -> searchMember());

        constraints.gridx = 0;
        constraints.weightx = 0.25;
        add(searchLabel, constraints);

        constraints.gridx = 1;
        constraints.weightx = 0.55;
        add(searchMembershipField, constraints);

        constraints.gridx = 2;
        constraints.weightx = 0.20;
        add(searchButton, constraints);

        constraints.gridy++;
        constraints.gridx = 0;
        constraints.gridwidth = 3;
        constraints.insets = new Insets(8, 8, 8, 8);
        add(createSeparatorLabel("Editable Member Details"), constraints);

        constraints.gridwidth = 1;
        constraints.gridy++;

        membershipNumberField = createTextField();
        membershipNumberField.setEditable(false);
        membershipNumberField.setBackground(new Color(235, 238, 242));
        addFormRow("Membership Number", membershipNumberField, constraints);

        nameField = createTextField();
        addFormRow("Name", nameField, constraints);

        phoneField = createTextField();
        addFormRow("Phone", phoneField, constraints);

        addressField = createTextField();
        addFormRow("Address", addressField, constraints);

        passwordField = new JPasswordField(20);
        passwordField.setFont(FIELD_FONT);
        passwordField.setBorder(createFieldBorder());
        addFormRow("Password", passwordField, constraints);

        monthlyFeeField = createTextField();
        addFormRow("Monthly Fee", monthlyFeeField, constraints);

        cardioFeeField = createTextField();
        addFormRow("Cardio Fee", cardioFeeField, constraints);

        paidAmountField = createTextField();
        addFormRow("Paid Amount", paidAmountField, constraints);

        updateButton = createButton("Save Changes", UPDATE_COLOR);
        clearButton = createButton("Clear", CLEAR_COLOR);

        updateButton.addActionListener(event -> updateMember());
        clearButton.addActionListener(event -> clearForm());

        JPanel buttonPanel = new JPanel(new GridBagLayout());
        buttonPanel.setOpaque(false);
        GridBagConstraints buttonConstraints = new GridBagConstraints();
        buttonConstraints.insets = new Insets(5, 8, 5, 8);
        buttonConstraints.fill = GridBagConstraints.HORIZONTAL;
        buttonConstraints.weightx = 1.0;

        buttonConstraints.gridx = 0;
        buttonPanel.add(updateButton, buttonConstraints);

        buttonConstraints.gridx = 1;
        buttonPanel.add(clearButton, buttonConstraints);

        constraints.gridx = 0;
        constraints.gridy++;
        constraints.gridwidth = 3;
        constraints.insets = new Insets(18, 8, 8, 8);
        add(buttonPanel, constraints);
    }

    /**
     * Adds a label and input field row to the form.
     *
     * @param labelText label text
     * @param component input component
     * @param constraints shared layout constraints
     */
    private void addFormRow(String labelText, java.awt.Component component, GridBagConstraints constraints) {
        constraints.gridx = 0;
        constraints.gridwidth = 1;
        constraints.weightx = 0.30;
        constraints.insets = new Insets(8, 8, 8, 12);
        add(createLabel(labelText), constraints);

        constraints.gridx = 1;
        constraints.gridwidth = 2;
        constraints.weightx = 0.70;
        constraints.insets = new Insets(8, 8, 8, 8);
        add(component, constraints);

        constraints.gridy++;
    }

    /**
     * Searches for a member and loads the data into editable fields.
     */
    private void searchMember() {
        String membershipNumber = searchMembershipField.getText().trim();

        if (!ValidationUtil.isNotBlank(membershipNumber)) {
            showErrorMessage("Membership number is required.");
            return;
        }

        Member member = gymManager.getMemberByNo(membershipNumber);

        if (member == null) {
            showErrorMessage("No member found with this membership number.");
            clearEditableFields();
            setFormEnabled(false);
            currentMember = null;
            return;
        }

        currentMember = member;
        loadMemberData(member);
        setFormEnabled(true);
    }

    /**
     * Loads member values into the form fields.
     *
     * @param member member to display
     */
    private void loadMemberData(Member member) {
        membershipNumberField.setText(member.getMembershipNumber());
        nameField.setText(member.getFullName());
        phoneField.setText(member.getPhone());
        addressField.setText(member.getAddress());
        passwordField.setText(member.getPassword());
        monthlyFeeField.setText(String.valueOf(member.getMonthlyFee()));
        cardioFeeField.setText(String.valueOf(member.getCardioFee()));
        paidAmountField.setText(String.valueOf(member.getPaidAmount()));
    }

    /**
     * Validates inputs and saves member changes through GymManager.
     */
    private void updateMember() {
        if (currentMember == null) {
            showErrorMessage("Please search for a member before updating.");
            return;
        }

        try {
            String name = nameField.getText().trim();
            String phone = phoneField.getText().trim();
            String address = addressField.getText().trim();
            String password = new String(passwordField.getPassword());
            String monthlyFeeText = monthlyFeeField.getText().trim();
            String cardioFeeText = cardioFeeField.getText().trim();
            String paidAmountText = paidAmountField.getText().trim();

            if (!validateInput(name, phone, address, password, monthlyFeeText, cardioFeeText,
                    paidAmountText)) {
                return;
            }

            double monthlyFee = Double.parseDouble(monthlyFeeText);
            double cardioFee = Double.parseDouble(cardioFeeText);
            double paidAmount = Double.parseDouble(paidAmountText);
            double totalFee = FeeCalculator.calculateTotal(monthlyFee, cardioFee);

            if (paidAmount > totalFee) {
                showErrorMessage("Paid amount cannot be greater than total fee.");
                return;
            }

            currentMember.setFullName(name);
            currentMember.setPhone(phone);
            currentMember.setAddress(address);
            currentMember.setPassword(password);
            currentMember.setMonthlyFee(monthlyFee);
            currentMember.setCardioFee(cardioFee);
            currentMember.setPaidAmount(paidAmount);

            boolean updated = gymManager.updateMember(currentMember);

            if (updated) {
                JOptionPane.showMessageDialog(this,
                        "Member updated successfully.",
                        "Update Successful",
                        JOptionPane.INFORMATION_MESSAGE);
                loadMemberData(currentMember);
            } else {
                showErrorMessage("Unable to update member.");
            }
        } catch (NumberFormatException exception) {
            showErrorMessage("Fee fields must contain valid numbers.");
        } catch (IllegalArgumentException exception) {
            showErrorMessage(exception.getMessage());
        } catch (Exception exception) {
            showErrorMessage("Unable to update member. Please try again.");
        }
    }

    /**
     * Validates editable input fields.
     *
     * @return true when all input fields are valid
     */
    private boolean validateInput(String name, String phone, String address, String password,
            String monthlyFeeText, String cardioFeeText, String paidAmountText) {
        if (!ValidationUtil.isNotBlank(name)) {
            showErrorMessage("Name is required.");
            return false;
        }

        if (!ValidationUtil.isValidPhone(phone)) {
            showErrorMessage("Phone must contain only digits and be 10 to 15 digits long.");
            return false;
        }

        if (!ValidationUtil.isNotBlank(address)) {
            showErrorMessage("Address is required.");
            return false;
        }

        if (!ValidationUtil.isStrongPassword(password)) {
            showErrorMessage("Password must be at least 6 characters long.");
            return false;
        }

        return validateAmountField(monthlyFeeText, "Monthly fee")
                && validateAmountField(cardioFeeText, "Cardio fee")
                && validateAmountField(paidAmountText, "Paid amount");
    }

    /**
     * Validates a fee or payment text field.
     *
     * @param amountText amount text
     * @param fieldName readable field name
     * @return true when valid
     */
    private boolean validateAmountField(String amountText, String fieldName) {
        if (!ValidationUtil.isNotBlank(amountText)) {
            showErrorMessage(fieldName + " is required.");
            return false;
        }

        try {
            double amount = Double.parseDouble(amountText);

            if (!ValidationUtil.isValidAmount(amount)) {
                showErrorMessage(fieldName + " must be a valid non-negative number.");
                return false;
            }
        } catch (NumberFormatException exception) {
            showErrorMessage(fieldName + " must be a valid number.");
            return false;
        }

        return true;
    }

    /**
     * Enables or disables editable form fields.
     *
     * @param enabled true to enable fields; false to disable fields
     */
    private void setFormEnabled(boolean enabled) {
        nameField.setEnabled(enabled);
        phoneField.setEnabled(enabled);
        addressField.setEnabled(enabled);
        passwordField.setEnabled(enabled);
        monthlyFeeField.setEnabled(enabled);
        cardioFeeField.setEnabled(enabled);
        paidAmountField.setEnabled(enabled);
        updateButton.setEnabled(enabled);
    }

    /**
     * Clears all fields and resets the panel.
     */
    private void clearForm() {
        searchMembershipField.setText("");
        clearEditableFields();
        currentMember = null;
        setFormEnabled(false);
        searchMembershipField.requestFocusInWindow();
    }

    /**
     * Clears only member detail fields.
     */
    private void clearEditableFields() {
        membershipNumberField.setText("");
        nameField.setText("");
        phoneField.setText("");
        addressField.setText("");
        passwordField.setText("");
        monthlyFeeField.setText("");
        cardioFeeField.setText("");
        paidAmountField.setText("");
    }

    /**
     * Creates a styled label.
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
     * Creates a section separator label.
     *
     * @param text section title
     * @return styled section label
     */
    private JLabel createSeparatorLabel(String text) {
        JLabel label = new JLabel(text, SwingConstants.LEFT);
        label.setFont(new Font("Segoe UI", Font.BOLD, 15));
        label.setForeground(PRIMARY_COLOR);
        return label;
    }

    /**
     * Creates a styled text field.
     *
     * @return styled text field
     */
    private JTextField createTextField() {
        JTextField textField = new JTextField(20);
        textField.setFont(FIELD_FONT);
        textField.setBorder(createFieldBorder());
        return textField;
    }

    /**
     * Creates a shared field border.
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
     * @param color background color
     * @return styled button
     */
    private JButton createButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFont(BUTTON_FONT);
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(9, 18, 9, 18));
        return button;
    }

    /**
     * Displays validation or update errors.
     *
     * @param message message to display
     */
    private void showErrorMessage(String message) {
        JOptionPane.showMessageDialog(this, message, "Update Error", JOptionPane.ERROR_MESSAGE);
    }
}
