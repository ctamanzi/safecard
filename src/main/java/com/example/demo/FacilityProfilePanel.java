package com.example.demo;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;

public class FacilityProfilePanel extends JPanel {

    private static final Color BACKGROUND_COLOR = new Color(248, 249, 250);
    private static final Color TEXT_COLOR = new Color(108, 117, 125);
    private static final Color LIGHT_GRAY_BORDER = new Color(233, 236, 239);
    private static final Color ACCENT_GREEN = new Color(0, 150, 136);

    private static final Font MAIN_FONT = new Font("SansSerif", Font.PLAIN, 14);
    private static final Font BOLD_FONT = new Font("SansSerif", Font.BOLD, 14);

    public FacilityProfilePanel() {
        setLayout(new BorderLayout(20, 20));
        setBackground(BACKGROUND_COLOR);
        setBorder(new EmptyBorder(20, 30, 20, 30));

        add(createHeader(), BorderLayout.NORTH);

        JScrollPane scrollPane = new JScrollPane(createMainContent());
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        add(scrollPane, BorderLayout.CENTER);
    }

    private JPanel createHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        JLabel title = new JLabel("Facility Profile");
        title.setFont(new Font("SansSerif", Font.BOLD, 24));
        JButton editButton = new JButton("Edit Profile");
        editButton.setBackground(ACCENT_GREEN);
        editButton.setForeground(Color.WHITE);

        header.add(title, BorderLayout.WEST);
        header.add(editButton, BorderLayout.EAST);
        return header;
    }

    private JPanel createMainContent() {
        JPanel mainPanel = new JPanel(new BorderLayout(30, 20));
        mainPanel.setOpaque(false);

        mainPanel.add(createLeftPanel(), BorderLayout.CENTER);
        mainPanel.add(createRightPanel(), BorderLayout.EAST);

        return mainPanel;
    }

    private JPanel createLeftPanel() {
        JPanel leftPanel = new JPanel();
        leftPanel.setOpaque(false);
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));

        leftPanel.add(createBasicInfoPanel());
        leftPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        leftPanel.add(createContactInfoPanel());
        leftPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        leftPanel.add(createServicesPanel());
        leftPanel.add(Box.createVerticalGlue());

        return leftPanel;
    }

    private JPanel createRightPanel() {
        JPanel rightPanel = new JPanel();
        rightPanel.setOpaque(false);
        rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));
        rightPanel.setPreferredSize(new Dimension(300, 0));

        rightPanel.add(createStatisticsPanel());
        rightPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        rightPanel.add(createRegistrationPanel());
        rightPanel.add(Box.createVerticalGlue());

        return rightPanel;
    }

    private JPanel createTitledSection(String title) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(new CompoundBorder(new LineBorder(LIGHT_GRAY_BORDER), 
                BorderFactory.createTitledBorder(new EmptyBorder(15,15,15,15), title, TitledBorder.LEFT, TitledBorder.TOP, BOLD_FONT, Color.BLACK)));
        return panel;
    }

    private JPanel createBasicInfoPanel() {
        JPanel panel = createTitledSection("Basic Information");
        JPanel content = new JPanel(new GridLayout(2, 2, 20, 10));
        content.setOpaque(false);
        content.setBorder(new EmptyBorder(10,5,10,5));
        content.add(createField("Facility Name", "Mbarara Regional Referral Hospital"));
        content.add(createField("Facility Type", "GOV_HOSP"));
        content.add(createField("License Number", "LIC-001-2024"));
        content.add(createField("Status", "ACTIVE"));
        panel.add(content, BorderLayout.CENTER);
        return panel;
    }

    private JPanel createContactInfoPanel() {
        JPanel panel = createTitledSection("Contact Information");
        JPanel content = new JPanel(new GridLayout(3, 2, 20, 10));
        content.setOpaque(false);
        content.setBorder(new EmptyBorder(10,5,10,5));
        content.add(createField("Address", "Plot 1 Mulago Hill Road, Kampala"));
        content.add(createField("Phone", "+256 414 541 884"));
        content.add(createField("Email", "info@mulago.go.ug"));
        content.add(createField("Website", "www.mulago.go.ug"));
        content.add(createField("Operating Hours", "24/7"));
        content.add(createField("Emergency Contact", "+256 800 100 066"));
        panel.add(content, BorderLayout.CENTER);
        return panel;
    }
    
    private JPanel createServicesPanel() {
        JPanel panel = createTitledSection("Available Services");
        JPanel content = new JPanel(new GridLayout(2, 2, 20, 10));
        content.setOpaque(false);
        content.setBorder(new EmptyBorder(10,5,10,5));
        content.add(createServiceTag("Emergency Services"));
        content.add(createServiceTag("Outpatient"));
        content.add(createServiceTag("Inpatient"));
        content.add(createServiceTag("Laboratory"));
        panel.add(content, BorderLayout.CENTER);
        return panel;
    }

    private JPanel createStatisticsPanel() {
        JPanel panel = createTitledSection("Facility Statistics");
        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setOpaque(false);
        content.setBorder(new EmptyBorder(10,5,10,5));
        content.add(createStat("Total Patients", "15,234"));
        content.add(createStat("Active Cards", "12,456"));
        content.add(createStat("Monthly Encounters", "3,421"));
        content.add(createStat("Staff Count", "156"));
        content.add(createStat("Departments", "24"));
        content.add(createStat("Bed Capacity", "1,500"));
        panel.add(content, BorderLayout.CENTER);
        return panel;
    }
    
    private JPanel createRegistrationPanel() {
        JPanel panel = createTitledSection("Registration Details");
        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setOpaque(false);
        content.setBorder(new EmptyBorder(10,5,10,5));
        content.add(createField("Registration Date", "January 15, 2024"));
        content.add(createField("License Expiry", "December 31, 2025"));
        content.add(createField("Last Inspection", "October 5, 2024"));
        panel.add(content, BorderLayout.CENTER);
        return panel;
    }
    
    private JPanel createField(String label, String value) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setOpaque(false);
        JLabel labelLabel = new JLabel(label);
        labelLabel.setForeground(TEXT_COLOR);
        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(BOLD_FONT);
        panel.add(labelLabel);
        panel.add(valueLabel);
        return panel;
    }
    
    private JLabel createServiceTag(String service) {
        JLabel tag = new JLabel(service);
        tag.setOpaque(true);
        tag.setBackground(new Color(230, 245, 240));
        tag.setForeground(ACCENT_GREEN);
        tag.setBorder(new EmptyBorder(5,8,5,8));
        return tag;
    }

    private JPanel createStat(String label, String value) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);
        panel.setBorder(new EmptyBorder(5,0,5,0));
        JLabel labelLabel = new JLabel(label);
        labelLabel.setForeground(TEXT_COLOR);
        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(BOLD_FONT);
        panel.add(labelLabel, BorderLayout.WEST);
        panel.add(valueLabel, BorderLayout.EAST);
        return panel;
    }
}
