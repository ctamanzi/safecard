package com.example.demo;

import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class EncountersPanel extends JPanel {

    private static final Color BACKGROUND_COLOR = new Color(248, 249, 250);
    private static final Color TEXT_COLOR = new Color(108, 117, 125);
    private static final Color LIGHT_GRAY_BORDER = new Color(233, 236, 239);
    private static final Color ACCENT_GREEN = new Color(0, 150, 136);

    private static final Font MAIN_FONT = new Font("SansSerif", Font.PLAIN, 14);
    private static final Font BOLD_FONT = new Font("SansSerif", Font.BOLD, 14);

    public EncountersPanel() {
        setLayout(new BorderLayout(20, 20));
        setBackground(BACKGROUND_COLOR);
        setBorder(new EmptyBorder(20, 30, 20, 30));

        add(createSummaryCards(), BorderLayout.NORTH);
        add(createEncountersTablePanel(), BorderLayout.CENTER);
    }

    private JPanel createSummaryCards() {
        JPanel summaryPanel = new JPanel(new GridLayout(1, 4, 20, 0));
        summaryPanel.setOpaque(false);
        summaryPanel.setBorder(new EmptyBorder(0,0,20,0));

        summaryPanel.add(createSummaryCard("Today's Encounters", "5", Color.BLACK));
        summaryPanel.add(createSummaryCard("Completed", "2", new Color(40, 167, 69)));
        summaryPanel.add(createSummaryCard("In Progress", "2", new Color(23, 162, 184)));
        summaryPanel.add(createSummaryCard("Pending", "1", new Color(255, 193, 7)));

        return summaryPanel;
    }

    private JPanel createSummaryCard(String title, String value, Color color) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(new CompoundBorder(new LineBorder(LIGHT_GRAY_BORDER), new EmptyBorder(15, 20, 15, 20)));
        JLabel titleLabel = new JLabel(title);
        titleLabel.setForeground(TEXT_COLOR);
        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(new Font("SansSerif", Font.BOLD, 28));
        valueLabel.setForeground(color);

        card.add(titleLabel, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);
        return card;
    }

    private JPanel createEncountersTablePanel() {
        JPanel panel = new JPanel(new BorderLayout(0, 15));
        panel.setBackground(Color.WHITE);
        panel.setBorder(new CompoundBorder(new LineBorder(LIGHT_GRAY_BORDER), new EmptyBorder(15,15,15,15)));

        panel.add(createFilterPanel(), BorderLayout.NORTH);

        JTable encountersTable = createEncountersTable();
        JScrollPane scrollPane = new JScrollPane(encountersTable);
        scrollPane.getViewport().setBackground(Color.WHITE);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        panel.add(new JLabel("Showing 1 to 5 of 5 entries"), BorderLayout.SOUTH);

        return panel;
    }

    private JPanel createFilterPanel() {
        JPanel filterPanel = new JPanel(new BorderLayout(10, 0));
        filterPanel.setOpaque(false);

        JPanel leftPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        leftPanel.setOpaque(false);
        JTextField searchField = new JTextField("Search encounters...");
        searchField.setPreferredSize(new Dimension(300, 35));
        JComboBox<String> statusDropdown = new JComboBox<>(new String[]{"All Status", "Completed", "In Progress", "Pending"});
        JComboBox<String> typeDropdown = new JComboBox<>(new String[]{"All Types", "Outpatient", "Inpatient", "Emergency"});
        leftPanel.add(searchField);
        leftPanel.add(statusDropdown);
        leftPanel.add(typeDropdown);

        JButton newEncounterButton = new JButton("+ New Encounter");
        newEncounterButton.setBackground(ACCENT_GREEN);
        newEncounterButton.setForeground(Color.WHITE);

        filterPanel.add(leftPanel, BorderLayout.WEST);
        filterPanel.add(newEncounterButton, BorderLayout.EAST);

        return filterPanel;
    }

    private JTable createEncountersTable() {
        String[] columnNames = {"ENCOUNTER ID", "PATIENT", "TYPE", "CHIEF COMPLAINT", "DIAGNOSIS", "STATUS"};
        Object[][] data = {
            {"ENC-001", "John Doe", "Outpatient", "Fever and headache", "Malaria", "Completed"},
            {"ENC-002", "Mary Nakato", "Outpatient", "Cough and flu symptoms", "Pending", "In Progress"},
            {"ENC-003", "Peter Ochieng", "Emergency", "Severe Abdominal Pain", "Acute...", "Completed"},
            {"ENC-004", "Grace Atim", "Outpatient", "Antenatal checkup", "Pending", "Pending"},
            {"ENC-005", "James Okello", "Inpatient", "Post-operative review", "Hip...", "In Progress"},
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
}
