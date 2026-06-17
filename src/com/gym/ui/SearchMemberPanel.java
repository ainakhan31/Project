package com.gym.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

import com.gym.model.Member;
import com.gym.service.GymManager;
import com.gym.utils.ValidationUtil;

/**
 * Panel used to search gym members by membership number or member name.
 */
public class SearchMemberPanel extends JPanel {

    private static final long serialVersionUID = 1L;

    private static final Color BACKGROUND_COLOR = new Color(245, 247, 250);
    private static final Color PRIMARY_COLOR = new Color(36, 88, 160);
    private static final Color CLEAR_COLOR = new Color(105, 105, 105);
    private static final Font TITLE_FONT = new Font("Segoe UI", Font.BOLD, 24);
    private static final Font CONTROL_FONT = new Font("Segoe UI", Font.PLAIN, 14);
    private static final Font BUTTON_FONT = new Font("Segoe UI", Font.BOLD, 13);

    private GymManager gymManager;
    private JComboBox<String> searchTypeComboBox;
    private JTextField searchField;
    private JButton searchButton;
    private JButton clearButton;
    private JTable resultTable;
    private DefaultTableModel tableModel;

    /**
     * Creates a search panel with its own manager instance.
     */
    public SearchMemberPanel() {
        this(new GymManager());
    }

    /**
     * Creates a search panel using the provided manager.
     *
     * @param gymManager service object used to search members
     */
    public SearchMemberPanel(GymManager gymManager) {
        this.gymManager = gymManager;
        initializePanel();
        createComponents();
    }

    /**
     * Configures the main panel layout.
     */
    private void initializePanel() {
        setLayout(new BorderLayout(0, 18));
        setBackground(BACKGROUND_COLOR);
        setBorder(BorderFactory.createEmptyBorder(24, 28, 24, 28));
    }

    /**
     * Creates title, search controls, and result table.
     */
    private void createComponents() {
        JLabel titleLabel = new JLabel("Search Members");
        titleLabel.setFont(TITLE_FONT);
        titleLabel.setForeground(PRIMARY_COLOR);
        add(titleLabel, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new BorderLayout(0, 16));
        centerPanel.setOpaque(false);
        centerPanel.add(createSearchPanel(), BorderLayout.NORTH);
        centerPanel.add(createTableScrollPane(), BorderLayout.CENTER);

        add(centerPanel, BorderLayout.CENTER);
    }

    /**
     * Creates search controls.
     *
     * @return search control panel
     */
    private JPanel createSearchPanel() {
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        searchPanel.setOpaque(false);

        searchTypeComboBox = new JComboBox<>(new String[] { "Membership Number", "Member Name" });
        searchTypeComboBox.setFont(CONTROL_FONT);

        searchField = new JTextField(24);
        searchField.setFont(CONTROL_FONT);
        searchField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(190, 197, 205)),
                BorderFactory.createEmptyBorder(7, 10, 7, 10)));

        searchButton = createButton("Search", PRIMARY_COLOR);
        clearButton = createButton("Clear", CLEAR_COLOR);

        searchButton.addActionListener(event -> searchMembers());
        clearButton.addActionListener(event -> clearSearch());

        searchPanel.add(new JLabel("Search By"));
        searchPanel.add(searchTypeComboBox);
        searchPanel.add(searchField);
        searchPanel.add(searchButton);
        searchPanel.add(clearButton);

        return searchPanel;
    }

    /**
     * Creates table and scroll pane for search results.
     *
     * @return scroll pane containing result table
     */
    private JScrollPane createTableScrollPane() {
        String[] columns = {
                "Membership No",
                "Name",
                "Age",
                "Gender",
                "Phone",
                "Address",
                "Join Date",
                "Monthly Fee",
                "Cardio Fee",
                "Paid Amount"
        };

        tableModel = new DefaultTableModel(columns, 0) {
            private static final long serialVersionUID = 1L;

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        resultTable = new JTable(tableModel);
        resultTable.setFont(CONTROL_FONT);
        resultTable.setRowHeight(26);
        resultTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        resultTable.getTableHeader().setBackground(PRIMARY_COLOR);
        resultTable.getTableHeader().setForeground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(resultTable);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(220, 225, 232)));
        return scrollPane;
    }

    /**
     * Creates a styled button.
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
        button.setBorder(BorderFactory.createEmptyBorder(9, 18, 9, 18));
        return button;
    }

    /**
     * Searches members according to the selected search type.
     */
    private void searchMembers() {
        String searchText = searchField.getText().trim();

        if (!ValidationUtil.isNotBlank(searchText)) {
            JOptionPane.showMessageDialog(this,
                    "Please enter a membership number or member name.",
                    "Search Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        List<Member> results = new ArrayList<>();
        String searchType = (String) searchTypeComboBox.getSelectedItem();

        if ("Membership Number".equals(searchType)) {
            Member member = gymManager.getMemberByNo(searchText);

            if (member != null) {
                results.add(member);
            }
        } else {
            results = gymManager.searchByName(searchText);
        }

        populateTable(results);

        if (results.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "No members found.",
                    "Search Result",
                    JOptionPane.INFORMATION_MESSAGE);
        }
    }

    /**
     * Displays search results in the table.
     *
     * @param members members to display
     */
    private void populateTable(List<Member> members) {
        tableModel.setRowCount(0);

        for (Member member : members) {
            tableModel.addRow(new Object[] {
                    member.getMembershipNumber(),
                    member.getFullName(),
                    member.getAge(),
                    member.getGender(),
                    member.getPhone(),
                    member.getAddress(),
                    member.getJoinDate(),
                    member.getMonthlyFee(),
                    member.getCardioFee(),
                    member.getPaidAmount()
            });
        }
    }

    /**
     * Clears the search field and table results.
     */
    private void clearSearch() {
        searchField.setText("");
        tableModel.setRowCount(0);
        searchTypeComboBox.setSelectedIndex(0);
        searchField.requestFocusInWindow();
    }
}
