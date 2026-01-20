package com.example.demo;

import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class FacilityRegistryPanel extends JPanel {

    private static final Color BACKGROUND_COLOR = new Color(248, 249, 250);
    private static final Color TEXT_COLOR = new Color(108, 117, 125);
    private static final Color LIGHT_GRAY_BORDER = new Color(233, 236, 239);
    private static final Color ACCENT_GREEN = new Color(0, 150, 136);

    private static final Font MAIN_FONT = new Font("SansSerif", Font.PLAIN, 14);
    private static final Font BOLD_FONT = new Font("SansSerif", Font.BOLD, 14);

    public FacilityRegistryPanel() {
        setLayout(new BorderLayout(20, 20));
        setBackground(BACKGROUND_COLOR);
        setBorder(new EmptyBorder(20, 30, 20, 30));
        
        add(createHeader(), BorderLayout.NORTH);
        add(createTablePanel(), BorderLayout.CENTER);
    }

    private JPanel createHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        JLabel title = new JLabel("Facility Registry");
        title.setFont(new Font("SansSerif", Font.BOLD, 24));

        JButton addFacilityButton = new JButton("+ Add New Facility");
        addFacilityButton.setBackground(ACCENT_GREEN);
        addFacilityButton.setForeground(Color.WHITE);

        header.add(title, BorderLayout.WEST);
        header.add(addFacilityButton, BorderLayout.EAST);
        return header;
    }
    
    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout(0, 15));
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createTitledBorder("Registered Healthcare Facilities"));

        JTextField searchField = new JTextField("Search by name, district, or license...");
        searchField.setPreferredSize(new Dimension(0, 35));
        panel.add(searchField, BorderLayout.NORTH);

        JTable facilityTable = createFacilityTable();
        JScrollPane scrollPane = new JScrollPane(facilityTable);
        scrollPane.getViewport().setBackground(Color.WHITE);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }

    private JTable createFacilityTable() {
        String[] columnNames = {"Facility Name", "District", "Type", "License No.", "Status", "Date Registered"};
        Object[][] data = {
            {"Mbarara Regional Referral Hospital", "Mbarara", "Regional Referral", "LIC-001-2024", "Active", "2024-01-15"},
            {"Case Hospital Kampala", "Kampala", "Private Hospital", "LIC-2024-456", "Pending Approval", "2024-12-20"},
            {"Jinja Regional Referral Hospital", "Jinja", "Regional Referral", "LIC-002-2023", "Active", "2023-11-05"},
            {"ABC Private Clinic", "Wakiso", "Private Clinic", "LIC-2024-789", "Pending Approval", "2024-12-18"},
            {"Gulu Independent Hospital", "Gulu", "Private Hospital", "LIC-2022-112", "Active", "2022-08-21"}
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
