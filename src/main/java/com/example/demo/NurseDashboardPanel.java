package com.example.demo;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class NurseDashboardPanel extends JPanel {

    private static final Color PRIMARY_COLOR = new Color(34, 69, 62);
    private static final Color BACKGROUND_COLOR = new Color(248, 249, 250);
    private static final Color ACCENT_GREEN = new Color(0, 150, 136);
    private static final Font BOLD_FONT = new Font("SansSerif", Font.BOLD, 14);

    public NurseDashboardPanel() {
        setLayout(new BorderLayout());
        setBackground(BACKGROUND_COLOR);

        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.addTab("Patient Care", new PatientCarePanel());
        tabbedPane.addTab("Vitals Entry", new VitalsEntryPanel());

        // We are not using the default tabs, but the sidebar will control the view.
        // For a real implementation, the sidebar buttons would switch the visible panel.
        // To keep it simple, we'll just show the PatientCarePanel by default.

        add(createSidebar(), BorderLayout.WEST);
        
        // A wrapper for the main content to have a unified header
        JPanel mainContentWrapper = new JPanel(new BorderLayout());
        mainContentWrapper.setOpaque(false);
        mainContentWrapper.add(createDashboardHeader(), BorderLayout.NORTH);
        mainContentWrapper.add(tabbedPane, BorderLayout.CENTER);

        add(mainContentWrapper, BorderLayout.CENTER);
    }
    
    private JPanel createDashboardHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        header.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        JLabel breadcrumbs = new JLabel("Ward: Infectious Diseases \u2022 Mbarara Regional Referral Hospital");
        
        // Top right components
        JPanel topRightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 0));
        topRightPanel.setOpaque(false);
        JTextField searchField = new JTextField("Quick search...");
        searchField.setPreferredSize(new Dimension(200, 30));
        JLabel onlineStatus = new JLabel("\u25CF Online");
        onlineStatus.setForeground(new Color(40, 167, 69));

        topRightPanel.add(searchField);
        topRightPanel.add(onlineStatus);
        topRightPanel.add(new JLabel("Last sync: Just now"));

        header.add(breadcrumbs, BorderLayout.WEST);
        header.add(topRightPanel, BorderLayout.EAST);
        return header;
    }

    private JPanel createSidebar() {
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(PRIMARY_COLOR);
        sidebar.setPreferredSize(new Dimension(280, 0));
        sidebar.setBorder(new EmptyBorder(20, 20, 20, 20));

        // User Info
        JPanel userPanel = new JPanel();
        userPanel.setLayout(new BoxLayout(userPanel, BoxLayout.Y_AXIS));
        userPanel.setOpaque(false);
        userPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 120));

        JLabel name = new JLabel("Sister Joy Atwine");
        name.setForeground(Color.WHITE);
        name.setFont(new Font("SansSerif", Font.BOLD, 16));
        JLabel title = new JLabel("NURSE");
        title.setForeground(new Color(200, 220, 220));

        JPanel facilityPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        facilityPanel.setOpaque(false);
        facilityPanel.setBorder(new EmptyBorder(5,0,0,0));
        JLabel facilityLabel = new JLabel("<html><b>FACILITY</b><br>Mbarara Regional Referral Hospital</html>");
        facilityLabel.setForeground(Color.WHITE);

        userPanel.add(name);
        userPanel.add(title);
        userPanel.add(facilityPanel);

        sidebar.add(userPanel);
        sidebar.add(Box.createRigidArea(new Dimension(0, 30)));
        sidebar.add(createSidebarButton("Dashboard", true));
        sidebar.add(createSidebarButton("Patient Care", false));
        sidebar.add(createSidebarButton("Vitals Entry", false));
        sidebar.add(Box.createVerticalGlue());
        sidebar.add(createSidebarButton("Sign Out", false));

        return sidebar;
    }

    private JButton createSidebarButton(String text, boolean active) {
        JButton button = new JButton(text);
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
            button.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        }
        return button;
    }
}
