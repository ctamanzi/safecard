package com.example.demo;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;

public class ConfigurationPanel extends JPanel {

    private static final Color BACKGROUND_COLOR = new Color(248, 249, 250);
    private static final Font BOLD_FONT = new Font("SansSerif", Font.BOLD, 14);

    public ConfigurationPanel() {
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
        JLabel title = new JLabel("System Configuration");
        title.setFont(new Font("SansSerif", Font.BOLD, 24));
        header.add(title, BorderLayout.WEST);
        return header;
    }

    private JPanel createMainContent() {
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setOpaque(false);
        mainPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        mainPanel.add(createSection("API & Integration Settings"));
        mainPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        mainPanel.add(createSection("Security & Compliance"));
        mainPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        mainPanel.add(createSection("Notification Settings"));
        mainPanel.add(Box.createVerticalGlue());

        return mainPanel;
    }

    private JPanel createSection(String title) {
        JPanel section = new JPanel();
        section.setLayout(new BoxLayout(section, BoxLayout.Y_AXIS));
        section.setOpaque(false);
        section.setBorder(BorderFactory.createTitledBorder(title));
        section.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Add some dummy fields for now
        if (title.equals("API & Integration Settings")) {
            section.add(createConfigField("API Endpoint URL:", "https://api.safecard.ug/v1"));
            section.add(createConfigField("Analytics Webhook:", ""));
        } else if (title.equals("Security & Compliance")) {
            section.add(createConfigField("Session Timeout (minutes):", "30"));
            section.add(createConfigField("Password Expiration (days):", "90"));
        } else {
            section.add(createConfigField("Admin Email for Alerts:", "tech@health.go.ug"));
        }

        return section;
    }

    private JPanel createConfigField(String label, String value) {
        JPanel fieldPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        fieldPanel.setOpaque(false);
        fieldPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JLabel fieldLabel = new JLabel(label);
        fieldLabel.setFont(BOLD_FONT);
        JTextField fieldValue = new JTextField(value, 30);

        fieldPanel.add(fieldLabel);
        fieldPanel.add(fieldValue);
        return fieldPanel;
    }
}
