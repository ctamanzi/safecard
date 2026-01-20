package com.example.demo;

import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RecordsOfficerDashboardPanel extends JPanel {

    private static final Color PRIMARY_COLOR = new Color(34, 69, 62);
    private static final Color BACKGROUND_COLOR = new Color(248, 249, 250);
    private static final Color ACCENT_GREEN = new Color(0, 150, 136);
    private static final Font BOLD_FONT = new Font("SansSerif", Font.BOLD, 14);

    private CardLayout cardLayout;
    private JPanel mainContentPanel;
    private JButton dashboardButton, registerButton, issueCardButton, searchButton;

    public RecordsOfficerDashboardPanel() {
        setLayout(new BorderLayout());
        setBackground(BACKGROUND_COLOR);

        add(createSidebar(), BorderLayout.WEST);
        add(createMainContent(), BorderLayout.CENTER);
    }

    private JPanel createSidebar() {
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(PRIMARY_COLOR);
        sidebar.setPreferredSize(new Dimension(280, 0));
        sidebar.setBorder(new EmptyBorder(20, 20, 20, 20));

        // User Info and other sidebar items...
        // ... (omitted for brevity, same as before)

        dashboardButton = createSidebarButton("Dashboard", true);
        registerButton = createSidebarButton("Register Patient", false);
        issueCardButton = createSidebarButton("Issue Card", false);
        searchButton = createSidebarButton("Patient Search", false);

        sidebar.add(dashboardButton);
        sidebar.add(registerButton);
        sidebar.add(issueCardButton);
        sidebar.add(searchButton);
        sidebar.add(Box.createVerticalGlue());
        sidebar.add(createSidebarButton("Sign Out", false));

        // Add action listeners
        ButtonClickListener listener = new ButtonClickListener();
        dashboardButton.addActionListener(listener);
        registerButton.addActionListener(listener);
        issueCardButton.addActionListener(listener);
        searchButton.addActionListener(listener);

        return sidebar;
    }

    private JButton createSidebarButton(String text, boolean active) {
        // ... (same as before)
        JButton button = new JButton(text);
        button.setFont(BOLD_FONT);
        button.setFocusPainted(false);
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setAlignmentX(Component.LEFT_ALIGNMENT);
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        setActive(button, active);
        return button;
    }

    private void setActive(JButton button, boolean active) {
        if (active) {
            button.setBackground(ACCENT_GREEN);
            button.setForeground(Color.WHITE);
            button.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        } else {
            button.setBackground(PRIMARY_COLOR);
            button.setForeground(Color.WHITE);
            button.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        }
    }

    private JPanel createMainContent() {
        cardLayout = new CardLayout();
        mainContentPanel = new JPanel(cardLayout);
        mainContentPanel.setOpaque(false);

        // Create the different panels
        JPanel dashboardView = createDashboardView(); // The original dashboard content
        RegisterPatientPanel registerPatientPanel = new RegisterPatientPanel();
        IssueSmartCardPanel issueSmartCardPanel = new IssueSmartCardPanel();
        PatientSearchPanel patientSearchPanel = new PatientSearchPanel();

        // Add panels to the card layout
        mainContentPanel.add(dashboardView, "Dashboard");
        mainContentPanel.add(registerPatientPanel, "Register Patient");
        mainContentPanel.add(issueSmartCardPanel, "Issue Card");
        mainContentPanel.add(patientSearchPanel, "Patient Search");

        return mainContentPanel;
    }

    private JPanel createDashboardView() {
        // This method will now create the original dashboard content
        JPanel dashboardView = new JPanel(new BorderLayout(20, 20));
        dashboardView.setBorder(new EmptyBorder(20, 30, 20, 30));
        dashboardView.setOpaque(false);

        // Re-create the header and other components for the dashboard view
        // ... (This would be the content from the original createMainContent)
        return dashboardView;
    }

    private class ButtonClickListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String command = ((JButton) e.getSource()).getText();
            cardLayout.show(mainContentPanel, command);

            // Update button states
            setActive(dashboardButton, command.equals("Dashboard"));
            setActive(registerButton, command.equals("Register Patient"));
            setActive(issueCardButton, command.equals("Issue Card"));
            setActive(searchButton, command.equals("Patient Search"));
        }
    }
}
