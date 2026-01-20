package com.example.demo;

import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class AuditLogsPanel extends JPanel {

    private static final Color BACKGROUND_COLOR = new Color(248, 249, 250);
    private static final Color TEXT_COLOR = new Color(108, 117, 125);
    private static final Color LIGHT_GRAY_BORDER = new Color(233, 236, 239);
    private static final Color WARNING_YELLOW = new Color(255, 193, 7);
    private static final Color ERROR_RED = new Color(220, 53, 69);
    private static final Color SUCCESS_GREEN = new Color(40, 167, 69);

    private static final Font MAIN_FONT = new Font("SansSerif", Font.PLAIN, 14);
    private static final Font BOLD_FONT = new Font("SansSerif", Font.BOLD, 14);

    public AuditLogsPanel() {
        setLayout(new BorderLayout(20, 20));
        setBackground(BACKGROUND_COLOR);
        setBorder(new EmptyBorder(20, 30, 20, 30));

        add(createHeader(), BorderLayout.NORTH);
        add(createMainContent(), BorderLayout.CENTER);
    }

    private JPanel createHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        JLabel title = new JLabel("Audit Logs");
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
        summaryPanel.add(createSummaryCard("Success", "6", SUCCESS_GREEN));
        summaryPanel.add(createSummaryCard("Warnings", "2", WARNING_YELLOW));
        summaryPanel.add(createSummaryCard("Errors", "1", ERROR_RED));
        summaryPanel.add(createSummaryCard("Total Events", "10", Color.BLACK));
        return summaryPanel;
    }

    private JPanel createSummaryCard(String title, String value, Color color) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(new CompoundBorder(new LineBorder(LIGHT_GRAY_BORDER), new EmptyBorder(15,20,15,20)));
        JLabel titleLabel = new JLabel(title);
        titleLabel.setForeground(TEXT_COLOR);
        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(new Font("SansSerif", Font.BOLD, 28));
        valueLabel.setForeground(color);

        card.add(titleLabel, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);
        return card;
    }

    private JPanel createLogTablePanel() {
        JPanel panel = new JPanel(new BorderLayout(0, 15));
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createTitledBorder("Track all system activities and user actions"));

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

        JTextField searchField = new JTextField("Search by user, action, or resource...");
        searchField.setPreferredSize(new Dimension(300, 35));
        JComboBox<String> dateDropdown = new JComboBox<>(new String[]{"Today", "Yesterday", "Last 7 days"});
        JComboBox<String> actionDropdown = new JComboBox<>(new String[]{"All Actions", "CARD_READ", "LOGIN_FAILED", "USER_SUSPENDED"});
        JComboBox<String> statusDropdown = new JComboBox<>(new String[]{"All Status", "Success", "Warning", "Error"});
        
        filterPanel.add(searchField);
        filterPanel.add(dateDropdown);
        filterPanel.add(actionDropdown);
        filterPanel.add(statusDropdown);

        return filterPanel;
    }

    private JTable createLogTable() {
        String[] columnNames = {"TIMESTAMP", "USER", "ACTION", "RESOURCE", "STATUS", "IP ADDRESS"};
        Object[][] data = {
            {"2024-12-23 10:45:32", "Dr. Sarah Namuli", "CARD_READ", "Patient (PAT-12345)", "Success", "192.168.1.45"},
            {"2024-12-23 10:42:15", "Nurse Joy Atwine", "VITALS_RECORDED", "Encounter (ENC-456)", "Success", "192.168.1.52"},
            {"2024-12-23 10:38:00", "Ms. Grace Nakato", "CARD_ISSUED", "Smart Card (CARD-789)", "Success", "192.168.1.68"},
            {"2024-12-23 10:35:20", "Dr. Sarah Namuli", "ENCOUNTER_CREATED", "Encounter (ENC-455)", "Success", "192.168.1.45"},
            {"2024-12-23 10:30:00", "System", "SYNC_COMPLETED", "System (SYNC-001)", "Success", "127.0.0.1"},
            {"2024-12-23 10:25:45", "Dr. Peter Ochieng", "LOGIN_FAILED", "Authentication (AUTH-123)", "Warning", "192.168.1.78"},
            {"2024-12-23 10:25:00", "Admin User", "USER_SUSPENDED", "User (U004)", "Warning", "192.168.1.10"},
            {"2024-12-23 10:20:00", "System", "BACKUP_FAILED", "System (BKP-234)", "Error", "127.0.0.1"}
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
