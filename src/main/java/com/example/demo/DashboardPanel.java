package com.example.demo;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;

public class DashboardPanel extends JPanel {

    private static final Color PRIMARY_COLOR = new Color(0, 102, 102);
    private static final Color BACKGROUND_COLOR = new Color(248, 249, 250);
    private static final Color TEXT_COLOR = new Color(108, 117, 125);
    private static final Font MAIN_FONT = new Font("SansSerif", Font.PLAIN, 14);
    private static final Font BOLD_FONT = new Font("SansSerif", Font.BOLD, 14);

    public DashboardPanel() {
        setLayout(new BorderLayout());
        setBackground(BACKGROUND_COLOR);

        add(createSidebar(), BorderLayout.WEST);
        add(createMainContentPanel(), BorderLayout.CENTER);
    }

    private JPanel createSidebar() {
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(PRIMARY_COLOR);
        sidebar.setPreferredSize(new Dimension(280, 0));
        sidebar.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel logo = new JLabel("SafeCard NATIONAL EMR", SwingConstants.CENTER);
        logo.setFont(new Font("SansSerif", Font.BOLD, 20));
        logo.setForeground(Color.WHITE);
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel doctorInfoPanel = createDoctorInfoPanel();

        sidebar.add(logo);
        sidebar.add(Box.createRigidArea(new Dimension(0, 40)));
        sidebar.add(doctorInfoPanel);
        sidebar.add(Box.createRigidArea(new Dimension(0, 40)));
        sidebar.add(createSidebarButton("Dashboard", true));
        sidebar.add(Box.createRigidArea(new Dimension(0, 15)));
        sidebar.add(createSidebarButton("Patient Lookup", false));
        sidebar.add(Box.createRigidArea(new Dimension(0, 15)));
        sidebar.add(createSidebarButton("Encounters", false));
        sidebar.add(Box.createVerticalGlue());
        sidebar.add(createSidebarButton("Sign Out", false));

        return sidebar;
    }

    private JPanel createDoctorInfoPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 0));
        panel.setBackground(PRIMARY_COLOR);
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 100));

        JLabel icon = new JLabel("[Avatar]"); // Placeholder for an icon
        icon.setForeground(Color.WHITE);
        icon.setFont(new Font("SansSerif", Font.BOLD, 18));

        JPanel textPanel = new JPanel();
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
        textPanel.setBackground(PRIMARY_COLOR);
        JLabel name = new JLabel("Dr. Sarah Namugabo");
        name.setForeground(Color.WHITE);
        name.setFont(new Font("SansSerif", Font.BOLD, 16));
        JLabel title = new JLabel("DOCTOR");
        title.setForeground(new Color(200, 200, 200));
        title.setFont(MAIN_FONT);

        textPanel.add(name);
        textPanel.add(title);
        
        panel.add(icon, BorderLayout.WEST);
        panel.add(textPanel, BorderLayout.CENTER);

        JPanel facilityPanel = new JPanel(new BorderLayout());
        facilityPanel.setBackground(new Color(45, 121, 101));
        facilityPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        JLabel facilityLabel = new JLabel("<html><b>FACILITY</b><br>Mbarara Regional Referral Hospital</html>");
        facilityLabel.setForeground(Color.WHITE);
        panel.add(facilityPanel, BorderLayout.SOUTH);
        facilityPanel.add(facilityLabel);
        
        return panel;
    }

    private JButton createSidebarButton(String text, boolean active) {
        JButton button = new JButton(text);
        button.setFont(BOLD_FONT);
        button.setFocusPainted(false);
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        if (active) {
            button.setBackground(Color.WHITE);
            button.setForeground(PRIMARY_COLOR);
            button.setBorder(new EmptyBorder(10, 15, 10, 15));
        } else {
            button.setBackground(PRIMARY_COLOR);
            button.setForeground(Color.WHITE);
            button.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        }
        return button;
    }

    private JPanel createMainContentPanel() {
        JPanel mainPanel = new JPanel(new BorderLayout(20, 20));
        mainPanel.setBorder(new EmptyBorder(20, 30, 20, 30));
        mainPanel.setBackground(BACKGROUND_COLOR);

        mainPanel.add(createHeaderPanel(), BorderLayout.NORTH);
        mainPanel.add(createDashboardContent(), BorderLayout.CENTER);

        return mainPanel;
    }

    private JPanel createHeaderPanel() {
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(BACKGROUND_COLOR);

        JLabel welcomeLabel = new JLabel("<html><b>Doctor Dashboard</b><br>Welcome back, Dr. Sarah Namugabo</html>");
        welcomeLabel.setFont(MAIN_FONT);

        JPanel rightPanel = new JPanel();
        rightPanel.setBackground(BACKGROUND_COLOR);
        JTextField searchField = new JTextField("Quick search...");
        searchField.setPreferredSize(new Dimension(200, 30));
        JLabel status = new JLabel("â¢ Online   Last sync: 1 min ago");
        status.setForeground(TEXT_COLOR);
        JLabel alerts = new JLabel("[Bell]"); // Placeholder
        alerts.setFont(BOLD_FONT);

        rightPanel.add(searchField);
        rightPanel.add(status);
        rightPanel.add(alerts);

        headerPanel.add(welcomeLabel, BorderLayout.WEST);
        headerPanel.add(rightPanel, BorderLayout.EAST);

        return headerPanel;
    }
    
    private JPanel createDashboardContent() {
        JPanel dashboardContent = new JPanel(new BorderLayout(20, 20));
        dashboardContent.setBackground(BACKGROUND_COLOR);
        
        dashboardContent.add(createSummaryCardsPanel(), BorderLayout.NORTH);
        dashboardContent.add(createLowerPanel(), BorderLayout.CENTER);
        
        return dashboardContent;
    }

    private JPanel createSummaryCardsPanel() {
        JPanel summaryPanel = new JPanel(new GridLayout(1, 4, 20, 20));
        summaryPanel.setBackground(BACKGROUND_COLOR);
        summaryPanel.setBorder(new EmptyBorder(20, 0, 20, 0));

        summaryPanel.add(createSummaryCard("Today's Patients", "12", "+15% from last week", new Color(224, 240, 255)));
        summaryPanel.add(createSummaryCard("Pending Encounters", "3", "", new Color(255, 244, 224)));
        summaryPanel.add(createSummaryCard("Cards Read Today", "8", "", new Color(230, 230, 255)));
        summaryPanel.add(createSummaryCard("Active Alerts", "2", "", new Color(255, 224, 224)));

        return summaryPanel;
    }

    private JPanel createSummaryCard(String title, String value, String subtitle, Color iconBgColor) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(new CompoundBorder(new LineBorder(new Color(222, 226, 230)), new EmptyBorder(15, 20, 15, 20)));
        
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(MAIN_FONT);
        titleLabel.setForeground(TEXT_COLOR);

        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(new Font("SansSerif", Font.BOLD, 36));

        JLabel subtitleLabel = new JLabel(subtitle);
        subtitleLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
        subtitleLabel.setForeground(new Color(38, 166, 154));

        JPanel textPanel = new JPanel();
        textPanel.setBackground(Color.WHITE);
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
        textPanel.add(valueLabel);
        textPanel.add(subtitleLabel);
        
        card.add(titleLabel, BorderLayout.NORTH);
        card.add(textPanel, BorderLayout.CENTER);
        
        return card;
    }
    
    private JPanel createLowerPanel() {
        JPanel lowerPanel = new JPanel(new GridLayout(1, 2, 30, 0));
        lowerPanel.setBackground(BACKGROUND_COLOR);

        // Left column
        JPanel leftColumn = new JPanel();
        leftColumn.setBackground(BACKGROUND_COLOR);
        leftColumn.setLayout(new BoxLayout(leftColumn, BoxLayout.Y_AXIS));
        leftColumn.add(createSmartCardReaderPanel());
        leftColumn.add(Box.createRigidArea(new Dimension(0, 20)));
        leftColumn.add(createPatientLookupPanel());
        leftColumn.add(Box.createRigidArea(new Dimension(0, 20)));
        leftColumn.add(createRecentPatientsPanel());
        
        // Right column
        JPanel rightColumn = new JPanel(new GridBagLayout());
        rightColumn.setBackground(Color.WHITE);
        rightColumn.setBorder(new LineBorder(new Color(222, 226, 230)));
        JLabel noPatientLabel = new JLabel("<html><center><b>No Patient Selected</b><br><br>Insert a smart card or search for a patient to view their<br>medical history and record a new encounter.</center></html>", SwingConstants.CENTER);
        noPatientLabel.setForeground(TEXT_COLOR);
        rightColumn.add(noPatientLabel);

        lowerPanel.add(leftColumn);
        lowerPanel.add(rightColumn);
        return lowerPanel;
    }

    private JPanel createSmartCardReaderPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(createTitledBorder("Smart Card Reader"));
        
        JLabel message = new JLabel("Insert or tap patient card to load their record", SwingConstants.CENTER);
        message.setForeground(TEXT_COLOR);
        
        JButton button = new JButton("Simulate Card Read");
        button.setBackground(PRIMARY_COLOR);
        button.setForeground(Color.WHITE);
        button.setFont(BOLD_FONT);

        JPanel centerPanel = new JPanel(new GridLayout(2, 1, 0, 10));
        centerPanel.setBackground(Color.WHITE);
        centerPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        centerPanel.add(message);
        centerPanel.add(button);
        
        panel.add(centerPanel, BorderLayout.CENTER);
        return panel;
    }

    private JPanel createPatientLookupPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(createTitledBorder("Patient Lookup"));

        JTextField searchField = new JTextField("Search by NIN or name...");
        JButton searchButton = new JButton("Search National EMR");
        searchButton.setBackground(PRIMARY_COLOR);
        searchButton.setForeground(Color.WHITE);
        searchButton.setFont(BOLD_FONT);
        
        JPanel innerPanel = new JPanel(new BorderLayout(0, 10));
        innerPanel.setBackground(Color.WHITE);
        innerPanel.setBorder(new EmptyBorder(15, 15, 15, 15));
        innerPanel.add(searchField, BorderLayout.CENTER);
        innerPanel.add(searchButton, BorderLayout.SOUTH);

        panel.add(innerPanel, BorderLayout.CENTER);
        return panel;
    }

    private JPanel createRecentPatientsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(createTitledBorder("Recent Patients"));
        
        // This would be populated dynamically
        JList<String> recentList = new JList<>(new String[]{"John Doe (UG-1234-5678-910)", "Mary Nak... (PAT-002)"});
        panel.add(new JScrollPane(recentList), BorderLayout.CENTER);
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 200));

        return panel;
    }

    private Border createTitledBorder(String title) {
        Border line = new LineBorder(new Color(222, 226, 230));
        Border empty = new EmptyBorder(15, 15, 15, 15);
        Border titled = BorderFactory.createTitledBorder(line, title, 
            javax.swing.border.TitledBorder.LEFT, javax.swing.border.TitledBorder.TOP, BOLD_FONT, TEXT_COLOR);
        return new CompoundBorder(titled, empty);
    }
}
