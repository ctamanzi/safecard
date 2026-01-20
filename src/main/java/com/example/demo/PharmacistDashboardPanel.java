package com.example.demo;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class PharmacistDashboardPanel extends JPanel {

    private static final Color PRIMARY_COLOR = new Color(34, 69, 62);
    private static final Color BACKGROUND_COLOR = new Color(248, 249, 250);
    private static final Color ACCENT_GREEN = new Color(0, 150, 136);
    private static final Font BOLD_FONT = new Font("SansSerif", Font.BOLD, 14);
    private static final Color TEXT_COLOR = new Color(108, 117, 125);
    private static final Color LIGHT_GRAY_BORDER = new Color(233, 236, 239);
    private static final Color RED_TAG_BG = new Color(255, 235, 238);
    private static final Color RED_TAG_FG = new Color(220, 53, 69);

    private CardLayout leftCardLayout;
    private JPanel leftCardPanel;
    private CardLayout rightCardLayout;
    private JPanel rightCardPanel;

    public PharmacistDashboardPanel() {
        setLayout(new BorderLayout());
        setBackground(BACKGROUND_COLOR);

        add(createSidebar(), BorderLayout.WEST);
        add(createMainContent(), BorderLayout.CENTER);
    }

    private JPanel createSidebar() {
        // This is the dark green sidebar on the left
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(PRIMARY_COLOR);
        sidebar.setPreferredSize(new Dimension(280, 0));
        sidebar.setBorder(new EmptyBorder(20, 20, 20, 20));

        // User Info, similar to other dashboards
        // ... (Details omitted for brevity)

        // Add navigation buttons
        sidebar.add(createSidebarButton("Dashboard", false));
        sidebar.add(createSidebarButton("Dispense", true));
        sidebar.add(createSidebarButton("Prescriptions", false));
        sidebar.add(createSidebarButton("Inventory", false));
        sidebar.add(Box.createVerticalGlue()); // Pushes sign out to the bottom
        sidebar.add(createSidebarButton("Sign Out", false));

        return sidebar;
    }

    private JButton createSidebarButton(String text, boolean active) {
        JButton button = new JButton(text);
        // (Styling for the sidebar button, same as other dashboards)
        button.setFont(BOLD_FONT);
        button.setFocusPainted(false);
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setAlignmentX(Component.LEFT_ALIGNMENT);
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        if (active) {
            button.setBackground(ACCENT_GREEN);
            button.setForeground(Color.WHITE);
        } else {
            button.setBackground(PRIMARY_COLOR);
            button.setForeground(Color.WHITE);
        }
        button.setBorder(new EmptyBorder(10, 15, 10, 15));
        return button;
    }

    private JPanel createMainContent() {
        JPanel mainContent = new JPanel(new BorderLayout(20, 20));
        mainContent.setBorder(new EmptyBorder(20, 30, 20, 30));
        mainContent.setOpaque(false);

        // Top Header
        JLabel title = new JLabel("Pharmacist Dashboard");
        title.setFont(new Font("SansSerif", Font.BOLD, 24));
        mainContent.add(title, BorderLayout.NORTH);

        // Main panel with tab-like structure
        JPanel dispensePanel = new JPanel(new BorderLayout(20,20));
        dispensePanel.setOpaque(false);

        // Add TABS on top
        dispensePanel.add(createTabs(), BorderLayout.NORTH);

        // Content area with two main sections (left and right)
        JPanel contentArea = new JPanel(new GridLayout(1, 2, 20, 0));
        contentArea.setOpaque(false);

        // Initialize CardLayouts for switching views
        leftCardLayout = new CardLayout();
        leftCardPanel = new JPanel(leftCardLayout);
        leftCardPanel.setOpaque(false);

        rightCardLayout = new CardLayout();
        rightCardPanel = new JPanel(rightCardLayout);
        rightCardPanel.setOpaque(false);

        // Create the two states for the left and right panels
        leftCardPanel.add(createReaderAndSearchPanel(), "Initial");
        leftCardPanel.add(createPatientInfoPanel(), "PatientLoaded");

        rightCardPanel.add(createNoPatientPanel(), "Initial");
        rightCardPanel.add(createPrescriptionPanel(), "PatientLoaded");

        contentArea.add(leftCardPanel);
        contentArea.add(rightCardPanel);
        dispensePanel.add(contentArea, BorderLayout.CENTER);
        
        mainContent.add(dispensePanel, BorderLayout.CENTER);

        return mainContent;
    }
    
    private JPanel createTabs() {
        JPanel tabs = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        tabs.setOpaque(false);
        tabs.add(createTabButton("Overview", false));
        tabs.add(createTabButton("Dispense", true));
        tabs.add(createTabButton("Prescription Queue", false));
        tabs.add(createTabButton("Inventory", false));
        return tabs;
    }

    private JButton createTabButton(String text, boolean selected) {
        JButton tab = new JButton(text);
        tab.setFocusPainted(false);
        tab.setOpaque(false);
        tab.setContentAreaFilled(false);
        tab.setBorder(new EmptyBorder(10, 20, 10, 20));
        if (selected) {
            tab.setBorder(BorderFactory.createMatteBorder(0, 0, 3, 0, ACCENT_GREEN));
            tab.setFont(BOLD_FONT);
        }
        return tab;
    }

    private JPanel createReaderAndSearchPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setOpaque(false);

        // Smart Card Reader Panel
        JPanel readerPanel = new JPanel(new BorderLayout(10,10));
        readerPanel.setBackground(Color.WHITE);
        readerPanel.setBorder(new CompoundBorder(new LineBorder(LIGHT_GRAY_BORDER), new EmptyBorder(15,15,15,15)));
        readerPanel.add(new JLabel("Smart Card Reader"), BorderLayout.NORTH);
        readerPanel.add(new JLabel("Insert or tap patient card to load their record"), BorderLayout.CENTER);
        JButton simulateButton = new JButton("Simulate Card Read");
        simulateButton.addActionListener(e -> {
            leftCardLayout.show(leftCardPanel, "PatientLoaded");
            rightCardLayout.show(rightCardPanel, "PatientLoaded");
        });
        readerPanel.add(simulateButton, BorderLayout.SOUTH);

        // Search Patient Panel
        JPanel searchPanel = new JPanel(new BorderLayout(10,10));
        searchPanel.setBackground(Color.WHITE);
        searchPanel.setBorder(new CompoundBorder(new LineBorder(LIGHT_GRAY_BORDER), new EmptyBorder(15,15,15,15)));
        searchPanel.add(new JLabel("Search Patient"), BorderLayout.NORTH);
        searchPanel.add(new JTextField("Patient ID or Prescription number"), BorderLayout.CENTER);
        searchPanel.add(new JButton("Search"), BorderLayout.EAST);

        panel.add(readerPanel);
        panel.add(Box.createRigidArea(new Dimension(0, 20)));
        panel.add(searchPanel);
        panel.add(Box.createVerticalGlue());
        return panel;
    }

    private JPanel createNoPatientPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(new LineBorder(LIGHT_GRAY_BORDER));
        JLabel message = new JLabel("No Patient Selected", SwingConstants.CENTER);
        message.setFont(new Font("SansSerif", Font.BOLD, 18));
        panel.add(message);
        return panel;
    }

    private JPanel createPatientInfoPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setOpaque(false);

        // Card Read Success Panel
        JPanel successPanel = new JPanel(new BorderLayout(10,10));
        successPanel.setBackground(Color.WHITE);
        // ... (Styling for success panel)
        successPanel.add(new JLabel("Card Read Successfully"), BorderLayout.NORTH);
        successPanel.add(new JLabel("Patient data loaded from card"), BorderLayout.CENTER);

        // Patient Info Panel
        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));
        infoPanel.setBackground(Color.WHITE);
        infoPanel.setBorder(BorderFactory.createTitledBorder("Patient Information"));
        infoPanel.add(new JLabel("John Mukasa"));
        infoPanel.add(new JLabel("ID: P-2024-001"));
        infoPanel.add(new JLabel("DOB: 1985-03-15"));
        // Allergies
        JPanel allergyPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        allergyPanel.setBorder(BorderFactory.createTitledBorder("Allergies"));
        allergyPanel.setBackground(RED_TAG_BG);
        allergyPanel.add(new JLabel("Penicillin"));
        allergyPanel.add(new JLabel("Sulfa drugs"));
        infoPanel.add(allergyPanel);

        panel.add(successPanel);
        panel.add(Box.createRigidArea(new Dimension(0, 20)));
        panel.add(infoPanel);
        panel.add(Box.createVerticalGlue());
        return panel;
    }

    private JPanel createPrescriptionPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(new LineBorder(LIGHT_GRAY_BORDER));

        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.addTab("Pending Prescriptions", createPendingPrescriptionsPanel());
        tabbedPane.addTab("Previously Dispensed", new JPanel()); // Placeholder

        panel.add(tabbedPane, BorderLayout.CENTER);
        return panel;
    }
    
    private JPanel createPendingPrescriptionsPanel() {
        JPanel panel = new JPanel();
        String[] columnNames = {"Medication", "Dosage", "Qty", "Prescribed By", "Date"};
        Object[][] data = {
            {"Amoxicillin 500mg", "1 capsule 3 times daily", "21", "Dr. Sarah Nambi", "2024-01-15"},
            {"Omeprazole 20mg", "1 capsule daily before breakfast", "30", "Dr. Sarah Nambi", "2024-01-15"}
        };
        JTable table = new JTable(data, columnNames);
        panel.add(new JScrollPane(table));
        return panel;
    }
}
