package com.example.demo;

import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class GlobalAuditLogPanel extends JPanel {

    private static final Color BACKGROUND_COLOR = new Color(248, 249, 250);
    private static final Color TEXT_COLOR = new Color(108, 117, 125);
    private static final Color LIGHT_GRAY_BORDER = new Color(233, 236, 239);
    private static final Color FAILED_RED = new Color(220, 53, 69);
    private static final Color SUSPICIOUS_YELLOW = new Color(255, 193, 7);

    private static final Font MAIN_FONT = new Font("SansSerif", Font.PLAIN, 14);
    private static final Font BOLD_FONT = new Font("SansSerif", Font.BOLD, 14);

    public GlobalAuditLogPanel() {
        setLayout(new BorderLayout(20, 20));
        setBackground(BACKGROUND_COLOR);
        setBorder(new EmptyBorder(20, 30, 20, 30));

        add(createHeader(), BorderLayout.NORTH);
        add(createMainContent(), BorderLayout.CENTER);
    }

    private JPanel createHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        JLabel title = new JLabel("Global Audit Log");
        title.setFont(new Font("SansSerif", Font.BOLD, 24));
        
        JButton exportButton = new JButton("Export Logs");

        header.add(title, BorderLayout.WEST);
        header.add(exportButton, BorderLayout.EAST);
        return header;
    }

    private JPanel createMainContent() {
        JPanel mainContent = new JPanel(new BorderLayout(0, 20));
        mainContent.setOpaque(false);

        mainContent.add(createSummaryCards(), BorderLayout.NORTH);
        mainContent.add(createLogTablePanel(), BorderLayout.CENTER);

        return mainContent;
    }
    
    private JPanel createSummaryCards() {
        JPanel summaryPanel = new JPanel(new GridLayout(1, 4, 20, 0));
        summaryPanel.setOpaque(false);

        summaryPanel.add(createSummaryCard("Total Events", "45,678", Color.BLACK));
        summaryPanel.add(createSummaryCard("Today's Events", "3,456", Color.BLACK));
        summaryPanel.add(createSummaryCard("Failed Attempts", "12", FAILED_RED));
        summaryPanel.add(createSummaryCard("Suspicious Activity", "3", SUSPICIOUS_YELLOW));
        
        return summaryPanel;
    }

    private JPanel createSummaryCard(String title, String value, Color valueColor) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(new CompoundBorder(new LineBorder(LIGHT_GRAY_BORDER), new EmptyBorder(15,20,15,20)));
        JLabel titleLabel = new JLabel(title);
        titleLabel.setForeground(TEXT_COLOR);
        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(new Font("SansSerif", Font.BOLD, 28));
        valueLabel.setForeground(valueColor);

        card.add(titleLabel, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);
        return card;
    }

    private JPanel createLogTablePanel() {
        JPanel panel = new JPanel(new BorderLayout(0, 15));
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createTitledBorder("System-wide activity monitoring and compliance"));

        panel.add(createFilterPanel(), BorderLayout.NORTH);
        
        JTable logTable = createLogTable();
        JScrollPane scrollPane = new JScrollPane(logTable);
        scrollPane.getViewport().setBackground(Color.WHITE);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }

    private JPanel createFilterPanel() {
        JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        filterPanel.setOpaque(false);

        JTextField searchField = new JTextField("Search by user, facility, or details...");
        searchField.setPreferredSize(new Dimension(300, 35));
        JComboBox<String> dateDropdown = new JComboBox<>(new String[]{"Today", "Yesterday", "Last 7 days"});
        JComboBox<String> actionDropdown = new JComboBox<>(new String[]{"All Actions", "CREATE", "VIEW", "UPDATE", "LOGIN"});
        JComboBox<String> statusDropdown = new JComboBox<>(new String[]{"All Status", "Success", "Failed"});
        
        filterPanel.add(searchField);
        filterPanel.add(dateDropdown);
        filterPanel.add(actionDropdown);
        filterPanel.add(statusDropdown);

        return filterPanel;
    }

    private JTable createLogTable() {
        String[] columnNames = {"Timestamp", "User", "Facility", "Action", "Resource", "Details"};
        Object[][] data = {
            {"2024-12-23 10:45:23", "Dr. Sarah Namuli (doctor)", "Mbarara RRH", "VIEW", "Patient Record", "Viewed patient P-12345"},
            {"2024-12-23 10:42:15", "Nurse Jane Akello (nurse)", "Kabale Hospital", "CREATE", "Vital Signs", "Recorded vitals for ENC-987"},
            {"2024-12-23 10:38:45", "Admin User (hospital_admin)", "Case Hospital", "UPDATE", "User Account", "Modified user permissions"},
            {"2024-12-23 10:35:12", "Unknown (unknown)", "External IP", "LOGIN", "Authentication", "Failed login attempt"},
            {"2024-12-23 10:30:00", "Records Officer (records)", "Jinja Hospital", "CREATE", "Patient", "Registered new patient P-67890"}
        };
        
        DefaultTableModel model = new DefaultTableModel(data, columnNames) {
            public boolean isCellEditable(int row, int column) {
               return false;
            }
        };
        JTable table = new JTable(model);
        table.setRowHeight(35);
        table.setFont(MAIN_FONT);
        table.getTableHeader().setFont(BOLD_FONT);
        return table;
    }
}
