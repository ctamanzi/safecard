package com.example.demo;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;

public class PatientSearchPanel extends JPanel {

    private static final Color BACKGROUND_COLOR = new Color(248, 249, 250);
    private static final Font BOLD_FONT = new Font("SansSerif", Font.BOLD, 12);
    private static final Color TEXT_COLOR = new Color(108, 117, 125);
    private static final Color LIGHT_GRAY_BORDER = new Color(233, 236, 239);
    private static final Color GREEN_TAG_BG = new Color(227, 242, 233);
    private static final Color GREEN_TAG_FG = new Color(22, 163, 74);
    private static final Color RED_TAG_BG = new Color(255, 235, 238);
    private static final Color RED_TAG_FG = new Color(220, 53, 69);

    public PatientSearchPanel() {
        setLayout(new BorderLayout(0, 20));
        setBackground(BACKGROUND_COLOR);
        setBorder(new EmptyBorder(20, 30, 20, 30));

        // Header
        JLabel title = new JLabel("Patient Search");
        title.setFont(new Font("SansSerif", Font.BOLD, 24));
        add(title, BorderLayout.NORTH);
        
        // Search & Table
        JPanel contentPanel = new JPanel(new BorderLayout(0, 15));
        contentPanel.setOpaque(false);
        contentPanel.add(createSearchBars(), BorderLayout.NORTH);
        contentPanel.add(createSearchResultsTable(), BorderLayout.CENTER);
        add(contentPanel, BorderLayout.CENTER);
    }

    private JPanel createSearchBars() {
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 0));
        searchPanel.setOpaque(false);
        
        JTextField mainSearch = new JTextField("Search patients...", 30);
        JComboBox<String> fieldFilter = new JComboBox<>(new String[]{"All Fields", "Name", "National ID"});
        JComboBox<String> statusFilter = new JComboBox<>(new String[]{"All Patients", "Has Card", "No Card"});
        
        searchPanel.add(mainSearch);
        searchPanel.add(fieldFilter);
        searchPanel.add(statusFilter);
        
        return searchPanel;
    }

    private JScrollPane createSearchResultsTable() {
        String[] columnNames = {"PATIENT", "NATIONAL ID", "AGE / GENDER", "CONTACT", "CARD STATUS", "ALERTS", "ACTIONS"};
        Object[][] data = {
            {"John Doe", "CM12345678ABCD", "45 yrs / M", "+256 701 234 567", "CARD-001", "2", ""},
            {"Mary Nakato", "CM23456789BCDE", "33 yrs / F", "+256 702 345 678", "CARD-002", "", ""},
            {"Peter Okello", "CM34567890CDEF", "50 yrs / M", "+256 703 456 789", "No Card", "1", ""},
            {"Grace Atim", "Not provided", "37 yrs / F", "+256 704 567 890", "No Card", "", ""},
            {"James Ochieng", "CM45678901DEFG", "60 yrs / M", "+256 705 678 901", "CARD-005", "1", ""},
            {"Sarah Namugabo", "CM56789012EFGH", "30 yrs / F", "+256 706 789 012", "CARD-006", "", ""}
        };

        DefaultTableModel model = new DefaultTableModel(data, columnNames) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Make table cells non-editable
            }
        };

        JTable table = new JTable(model);
        table.setRowHeight(40);
        table.setIntercellSpacing(new Dimension(0, 1));
        table.setShowGrid(false);
        
        // Style Header
        JTableHeader header = table.getTableHeader();
        header.setFont(BOLD_FONT);
        header.setOpaque(false);
        header.setBackground(new Color(241, 243, 245));
        header.setForeground(TEXT_COLOR);
        
        return new JScrollPane(table);
    }
}
