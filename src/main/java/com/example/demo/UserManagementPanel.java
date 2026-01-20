package com.example.demo;

import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class UserManagementPanel extends JPanel {

    private static final Color BACKGROUND_COLOR = new Color(248, 249, 250);
    private static final Color TEXT_COLOR = new Color(108, 117, 125);
    private static final Color LIGHT_GRAY_BORDER = new Color(233, 236, 239);
    private static final Color ACCENT_GREEN = new Color(0, 150, 136);

    private static final Font MAIN_FONT = new Font("SansSerif", Font.PLAIN, 14);
    private static final Font BOLD_FONT = new Font("SansSerif", Font.BOLD, 14);

    public UserManagementPanel() {
        setLayout(new BorderLayout(20, 20));
        setBackground(BACKGROUND_COLOR);
        setBorder(new EmptyBorder(20, 30, 20, 30));

        add(createHeader(), BorderLayout.NORTH);
        add(createMainContent(), BorderLayout.CENTER);
    }

    private JPanel createHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        JLabel title = new JLabel("User Management");
        title.setFont(new Font("SansSerif", Font.BOLD, 24));

        JButton addUserButton = new JButton("+ Add User");
        addUserButton.setBackground(ACCENT_GREEN);
        addUserButton.setForeground(Color.WHITE);

        header.add(title, BorderLayout.WEST);
        header.add(addUserButton, BorderLayout.EAST);
        return header;
    }

    private JPanel createMainContent() {
        JPanel mainPanel = new JPanel(new BorderLayout(0, 20));
        mainPanel.setOpaque(false);
        
        mainPanel.add(createUserTablePanel(), BorderLayout.CENTER);
        mainPanel.add(createSummaryPanel(), BorderLayout.SOUTH);

        return mainPanel;
    }

    private JPanel createUserTablePanel() {
        JPanel panel = new JPanel(new BorderLayout(0, 15));
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createTitledBorder("Manage staff accounts and permissions"));

        panel.add(createFilterPanel(), BorderLayout.NORTH);

        JTable userTable = createUserTable();
        JScrollPane scrollPane = new JScrollPane(userTable);
        scrollPane.getViewport().setBackground(Color.WHITE);
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createFilterPanel() {
        JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        filterPanel.setOpaque(false);

        JTextField searchField = new JTextField("Search by name or email...");
        searchField.setPreferredSize(new Dimension(300, 35));
        JComboBox<String> roleDropdown = new JComboBox<>(new String[]{"All Roles", "Doctor", "Nurse", "Records Officer"});
        JComboBox<String> statusDropdown = new JComboBox<>(new String[]{"All Status", "Active", "Suspended", "Locked"});

        filterPanel.add(searchField);
        filterPanel.add(roleDropdown);
        filterPanel.add(statusDropdown);

        return filterPanel;
    }

    private JTable createUserTable() {
        String[] columnNames = {"USER", "CONTACT", "ROLE", "STATUS", "LAST LOGIN", "CREATED ON"};
        Object[][] data = {
            {"Dr. Sarah Namugabo", "sarah.namugabo@hospital.ug", "DOCTOR", "Active", "2 hours ago", "2023-01-10"},
            {"Sister Joy Atwine", "joy.atwine@hospital.ug", "NURSE", "Active", "1 hour ago", "2023-02-15"},
            {"Ms. Grace Nakato", "grace.nakato@hospital.ug", "RECORDS OFFICER", "Active", "30 mins ago", "2023-03-20"},
            {"Dr. Peter Ochieng", "peter.ochieng@hospital.ug", "DOCTOR", "Suspended", "3 days ago", "2023-04-01"},
            {"Nurse Mary Atim", "mary.atim@hospital.ug", "NURSE", "Active", "4 hours ago", "2023-05-12"},
            {"Mr. John Okello", "john.okello@hospital.ug", "RECORDS OFFICER", "Locked", "1 week ago", "2023-06-18"},
        };
        
        DefaultTableModel model = new DefaultTableModel(data, columnNames) {
            public boolean isCellEditable(int row, int column) {
               return false;
            }
        };
        JTable table = new JTable(model);
        table.setRowHeight(40);
        table.setFont(MAIN_FONT);
        table.getTableHeader().setFont(BOLD_FONT);
        return table;
    }

    private JPanel createSummaryPanel() {
        JPanel summaryPanel = new JPanel(new GridLayout(1, 4, 20, 0));
        summaryPanel.setOpaque(false);
        summaryPanel.setBorder(new EmptyBorder(20, 0, 0, 0));

        summaryPanel.add(createSummaryCard("Total Users", "6"));
        summaryPanel.add(createSummaryCard("Active", "4"));
        summaryPanel.add(createSummaryCard("Suspended", "1"));
        summaryPanel.add(createSummaryCard("Locked", "1"));
        
        return summaryPanel;
    }

    private JPanel createSummaryCard(String title, String value) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(new CompoundBorder(new LineBorder(LIGHT_GRAY_BORDER), new EmptyBorder(15, 20, 15, 20)));
        JLabel titleLabel = new JLabel(title);
        titleLabel.setForeground(TEXT_COLOR);
        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(new Font("SansSerif", Font.BOLD, 28));

        card.add(titleLabel, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);
        return card;
    }
}
