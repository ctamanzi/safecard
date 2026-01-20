package com.example.demo;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class HospitalAdminDashboardPanel extends JPanel {

    private static final Color PRIMARY_COLOR = new Color(34, 69, 62);
    private static final Color BACKGROUND_COLOR = new Color(248, 249, 250);
    private static final Color ACCENT_GREEN = new Color(0, 150, 136);
    private static final Font BOLD_FONT = new Font("SansSerif", Font.BOLD, 14);

    public HospitalAdminDashboardPanel() {
        setLayout(new BorderLayout());
        setBackground(BACKGROUND_COLOR);

        // Main content area with tabs
        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setTabPlacement(JTabbedPane.LEFT);

        // Add the previously created panels as tabs
        tabbedPane.addTab("Dashboard", new HospitalDashboardHomePanel()); // A simple home panel
        tabbedPane.addTab("User Management", new UserManagementPanel());
        tabbedPane.addTab("Facility Profile", new FacilityProfilePanel());
        tabbedPane.addTab("Audit Logs", new AuditLogsPanel());
        tabbedPane.addTab("Reports", new ReportsPanel());
        
        add(createSidebar(), BorderLayout.WEST);
        add(tabbedPane, BorderLayout.CENTER);
    }

    private JPanel createSidebar() {
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(PRIMARY_COLOR);
        sidebar.setPreferredSize(new Dimension(280, 0));
        sidebar.setBorder(new EmptyBorder(20, 20, 20, 20));

        // Admin Info
        JPanel adminPanel = new JPanel();
        adminPanel.setLayout(new BoxLayout(adminPanel, BoxLayout.Y_AXIS));
        adminPanel.setOpaque(false);
        adminPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 120));
        
        JLabel name = new JLabel("Mr. Peter Mutesi");
        name.setForeground(Color.WHITE);
        name.setFont(new Font("SansSerif", Font.BOLD, 16));
        JLabel title = new JLabel("HOSPITAL ADMIN");
        title.setForeground(new Color(200, 220, 220));

        JPanel facilityPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        facilityPanel.setOpaque(false);
        facilityPanel.setBorder(new EmptyBorder(5,0,0,0));
        JLabel facilityLabel = new JLabel("<html><b>FACILITY</b><br>Mbarara Regional Referral Hospital</html>");
        facilityLabel.setForeground(Color.WHITE);

        adminPanel.add(name);
        adminPanel.add(title);
        adminPanel.add(facilityPanel);

        sidebar.add(adminPanel);
        sidebar.add(Box.createRigidArea(new Dimension(0, 30)));
        sidebar.add(createSidebarButton("Dashboard", true));
        sidebar.add(createSidebarButton("User Management", false));
        sidebar.add(createSidebarButton("Facility Profile", false));
        sidebar.add(createSidebarButton("Audit Logs", false));
        sidebar.add(createSidebarButton("Reports", false));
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

    // A simple placeholder for the main dashboard content
    class HospitalDashboardHomePanel extends JPanel {
        public HospitalDashboardHomePanel() {
            setBackground(BACKGROUND_COLOR);
            add(new JLabel("Hospital Administration Overview - Content goes here."));
        }
    }
}
