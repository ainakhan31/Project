package com.gym.ui;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.time.LocalDate;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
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
 * Registration screen used to add new gym members.
 */
public class RegistrationPanel extends JPanel {

    private static final long serialVersionUID = 1L;

    private static final Color BACKGROUND_COLOR = new Color(245, 247, 250);
    private static final Color PRIMARY_COLOR = new Color(36, 88, 160);
    private static final Color BUTTON_COLOR = new Color(31, 122, 73);
    private static final Font TITLE_FONT = new Font("Segoe UI", Font.BOLD, 26);
    private static final Font LABEL_FONT = new Font("Segoe UI", Font.BOLD, 14);
    private static final Font FIELD_FONT = new Font("Segoe UI", Font.PLAIN, 14);

    private GymManager gymManager;

    private JTextField fullNameField;
    private JTextField ageField;
    private JComboBox<String> genderComboBox;
    private JTextField phoneField;
    private JTextField addressField;
    private JPasswordField passwordField;
    private JTextField monthlyFeeField;
    private JTextField cardioFeeField;
    private JTextField paidAmountField;
    private JButton registerButton;
    private JButton clearButton;

    /**
     * Creates a registration panel with its own manager instance.
     */
    public RegistrationPanel() {
        this(new GymManager());
    }

    /**
     * Creates a registration panel that saves members using the provided manager.
     *
     * @param gymManager service object used to store registered members
     */
    public RegistrationPanel(GymManager gymManager) {
        this.gymManager = gymManager;
        initializePanel();
        createComponents();
    }

    /**
     * Configures the main panel layout and appearance.
     */
    private void initializePanel() {
        setLayout(new GridBagLayout());
        setBackground(BACKGROUND_COLOR);
        setBorder(BorderFactory.createEmptyBorder(25, 40, 25, 40));
    }

    /**
     * Creates and places all Swing components using GridBagLayout.
     */
    private void createComponents() {
        GridBagConstraints constraints = new GridBagConstraints();
        constraints.insets = new Insets(8, 8, 8, 8);
        constraints.fill = GridBagConstraints.HORIZONTAL;

        JLabel titleLabel = new JLabel("Gym Member Registration", SwingConstants.CENTER);
        titleLabel.setFont(TITLE_FONT);
        titleLabel.setForeground(PRIMARY_COLOR);

        constraints.gridx = 0;
        constraints.gridy = 0;
        constraints.gridwidth = 2;
        constraints.weightx = 1.0;
        add(titleLabel, constraints);

        constraints.gridwidth = 1;
        constraints.gridy++;

        fullNameField = createTextField();
        addFormRow("Full Name", fullNameField, constraints);

        ageField = createTextField();
        addFormRow("Age", ageField, constraints);

        genderComboBox = new JComboBox<>(new String[] { "Select Gender", "Male", "Female", "Other" });
        genderComboBox.setFont(FIELD_FONT);
        addFormRow("Gender", genderComboBox, constraints);

        phoneField = createTextField();
        addFormRow("Phone", phoneField, constraints);

        addressField = createTextField();
        addFormRow("Address", addressField, constraints);

        passwordField = new JPasswordField(20);
        passwordField.setFont(FIELD_FONT);
        addFormRow("Password", passwordField, constraints);

        monthlyFeeField = createTextField();
        addFormRow("Monthly Fee", monthlyFeeField, constraints);

        cardioFeeField = createTextField();
        addFormRow("Cardio Fee", cardioFeeField, constraints);

        paidAmountField = createTextField();
        addFormRow("Paid Amount", paidAmountField, constraints);

        registerButton = createButton("Register", BUTTON_COLOR);
        clearButton = createButton("Clear", new Color(105, 105, 105));

        registerButton.addActionListener(event -> registerMember());
        clearButton.addActionListener(event -> clearForm());

        JPanel buttonPanel = new JPanel(new GridBagLayout());
        buttonPanel.setOpaque(false);
        GridBagConstraints buttonConstraints = new GridBagConstraints();
        buttonConstraints.insets = new Insets(5, 8, 5, 8);
        buttonConstraints.fill = GridBagConstraints.HORIZONTAL;
        buttonConstraints.weightx = 1.0;

        buttonConstraints.gridx = 0;
        buttonPanel.add(registerButton, buttonConstraints);

        buttonConstraints.gridx = 1;
        buttonPanel.add(clearButton, buttonConstraints);

        constraints.gridx = 0;
        constraints.gridy++;
        constraints.gridwidth = 2;
        constraints.insets = new Insets(18, 8, 8, 8);
        add(buttonPanel, constraints);
    }

    /**
     * Adds a label and input component pair to the form.
     *
     * @param labelText text displayed beside the input component
     * @param component Swing input component
     * @param constraints shared GridBagConstraints object
     */
    private void addFormRow(String labelText, java.awt.Component component, GridBagConstraints constraints) {
        JLabel label = new JLabel(labelText);
        label.setFont(LABEL_FONT);
        label.setForeground(new Color(45, 45, 45));

        constraints.gridx = 0;
        constraints.weightx = 0.25;
        constraints.insets = new Insets(8, 8, 8, 12);
        add(label, constraints);

        constraints.gridx = 1;
        constraints.weightx = 0.75;
        constraints.insets = new Insets(8, 8, 8, 8);
        add(component, constraints);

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
                BorderFactory.createEmptyBorder(7, 10, 7, 10)));
        return textField;
    }

    /**
     * Creates a consistently styled button.
     *
     * @param text button text
     * @param color button background color
     * @return styled button
     */
    private JButton createButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(10, 22, 10, 22));
        return button;
    }

    /**
     * Validates input fields, creates a member object, and stores it in the manager.
     */
    private void registerMember() {
        try {
            String fullName = fullNameField.getText().trim();
            String ageText = ageField.getText().trim();
            String gender = (String) genderComboBox.getSelectedItem();
            String phone = phoneField.getText().trim();
            String address = addressField.getText().trim();
            String password = new String(passwordField.getPassword());
            String monthlyFeeText = monthlyFeeField.getText().trim();
            String cardioFeeText = cardioFeeField.getText().trim();
            String paidAmountText = paidAmountField.getText().trim();

            if (!validateInput(fullName, ageText, gender, phone, address, password,
                    monthlyFeeText, cardioFeeText, paidAmountText)) {
                return;
            }

            int age = Integer.parseInt(ageText);
            double monthlyFee = Double.parseDouble(monthlyFeeText);
            double cardioFee = Double.parseDouble(cardioFeeText);
            double paidAmount = Double.parseDouble(paidAmountText);
            double totalFee = FeeCalculator.calculateTotal(monthlyFee, cardioFee);

            if (paidAmount > totalFee) {
                showErrorMessage("Paid amount cannot be greater than total fee.");
                return;
            }

            Member member = new Member(fullName, age, gender, phone, address, LocalDate.now(),
                    password, monthlyFee, cardioFee, paidAmount);

            gymManager.register(member);

            JOptionPane.showMessageDialog(this,
                    "Member registered successfully.\nMembership Number: "
                            + member.getMembershipNumber(),
                    "Registration Successful",
                    JOptionPane.INFORMATION_MESSAGE);

            clearForm();
        } catch (NumberFormatException exception) {
            showErrorMessage("Age and fee fields must contain valid numbers.");
        } catch (IllegalArgumentException exception) {
            showErrorMessage(exception.getMessage());
        } catch (Exception exception) {
            showErrorMessage("Unable to register member. Please check the form and try again.");
        }
    }

    /**
     * Validates all form values before creating a member object.
     *
     * @return true when all fields are valid; otherwise false
     */
    private boolean validateInput(String fullName, String ageText, String gender, String phone,
            String address, String password, String monthlyFeeText, String cardioFeeText,
            String paidAmountText) {
        if (!ValidationUtil.isNotBlank(fullName)) {
            showErrorMessage("Full name is required.");
            return false;
        }

        if (!ValidationUtil.isNotBlank(ageText)) {
            showErrorMessage("Age is required.");
            return false;
        }

        int age;
        try {
            age = Integer.parseInt(ageText);
        } catch (NumberFormatException exception) {
            showErrorMessage("Age must be a valid whole number.");
            return false;
        }

        if (!ValidationUtil.isValidAge(age)) {
            showErrorMessage("Age must be between 12 and 100.");
            return false;
        }

        if (gender == null || "Select Gender".equals(gender)) {
            showErrorMessage("Please select a gender.");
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

        return validateFeeText(monthlyFeeText, "Monthly fee")
                && validateFeeText(cardioFeeText, "Cardio fee")
                && validateFeeText(paidAmountText, "Paid amount");
    }

    /**
     * Validates that a fee field contains a non-negative number.
     *
     * @param feeText entered fee text
     * @param fieldName readable field name for dialog messages
     * @return true when the field is valid; otherwise false
     */
    private boolean validateFeeText(String feeText, String fieldName) {
        if (!ValidationUtil.isNotBlank(feeText)) {
            showErrorMessage(fieldName + " is required.");
            return false;
        }

        try {
            double amount = Double.parseDouble(feeText);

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
     * Clears all registration form fields.
     */
    private void clearForm() {
        fullNameField.setText("");
        ageField.setText("");
        genderComboBox.setSelectedIndex(0);
        phoneField.setText("");
        addressField.setText("");
        passwordField.setText("");
        monthlyFeeField.setText("");
        cardioFeeField.setText("");
        paidAmountField.setText("");
        fullNameField.requestFocusInWindow();
    }

    /**
     * Displays an error dialog with a consistent title.
     *
     * @param message message to display
     */
    private void showErrorMessage(String message) {
        JOptionPane.showMessageDialog(this, message, "Validation Error", JOptionPane.ERROR_MESSAGE);
    }
}
