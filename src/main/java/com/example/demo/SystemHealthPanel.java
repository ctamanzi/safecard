package com.example.demo;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;

public class SystemHealthPanel extends JPanel {

    private static final Color BACKGROUND_COLOR = new Color(248, 249, 250);
    private static final Color TEXT_COLOR = new Color(108, 117, 125);
    private static final Color LIGHT_GRAY_BORDER = new Color(233, 236, 239);
    private static final Color DEGRADED_ORANGE = new Color(253, 126, 20);
    private static final Color SUCCESS_GREEN = new Color(40, 167, 69);
    private static final Font MAIN_FONT = new Font("SansSerif", Font.PLAIN, 14);
    private static final Font BOLD_FONT = new Font("SansSerif", Font.BOLD, 14);

    public SystemHealthPanel() {
        setLayout(new BorderLayout(20, 20));
        setBackground(BACKGROUND_COLOR);
        setBorder(new EmptyBorder(20, 30, 20, 30));

        add(createHeader(), BorderLayout.NORTH);
        
        JScrollPane scrollPane = new JScrollPane(createMainContent());
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        add(scrollPane, BorderLayout.CENTER);
    }

    private JPanel createHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        JLabel title = new JLabel("System Health");
        title.setFont(new Font("SansSerif", Font.BOLD, 24));
        
        JPanel statusPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        statusPanel.setOpaque(false);
        JButton statusButton = new JButton("Degraded Performance");
        statusButton.setBackground(DEGRADED_ORANGE);
        statusButton.setForeground(Color.WHITE);
        JButton refreshButton = new JButton("Refresh");
        statusPanel.add(statusButton);
        statusPanel.add(refreshButton);
        
        header.add(title, BorderLayout.WEST);
        header.add(statusPanel, BorderLayout.EAST);
        return header;
    }

    private JPanel createMainContent() {
        JPanel mainContent = new JPanel();
        mainContent.setLayout(new BoxLayout(mainContent, BoxLayout.Y_AXIS));
        mainContent.setOpaque(false);

        mainContent.add(createInfrastructurePanel());
        mainContent.add(Box.createRigidArea(new Dimension(0, 20)));
        mainContent.add(createServiceStatusPanel());
        mainContent.add(Box.createRigidArea(new Dimension(0, 20)));
        mainContent.add(createAlertsAndBackupPanel());

        return mainContent;
    }

    private JPanel createInfrastructurePanel() {
        JPanel panel = new JPanel(new GridLayout(1, 4, 20, 0));
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createTitledBorder("Real-time infrastructure monitoring"));

        panel.add(createInfraCard("CPU Usage", "34%", "of 100% available"));
        panel.add(createInfraCard("Memory", "12.4GB", "of 32GB available"));
        panel.add(createInfraCard("Storage", "456GB", "of 1000GB available"));
        panel.add(createInfraCard("Network I/O", "245Mbps", "of 1000Mbps available"));

        return panel;
    }
    
    private JPanel createInfraCard(String title, String value, String subtitle) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(new CompoundBorder(new LineBorder(LIGHT_GRAY_BORDER), new EmptyBorder(15,20,15,20)));
        
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(BOLD_FONT);
        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(new Font("SansSerif", Font.BOLD, 28));
        JLabel subLabel = new JLabel(subtitle);
        subLabel.setForeground(TEXT_COLOR);
        
        card.add(titleLabel, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);
        card.add(subLabel, BorderLayout.SOUTH);
        return card;
    }

    private JPanel createServiceStatusPanel() {
        JPanel panel = new JPanel(new GridLayout(2, 4, 15, 15));
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createTitledBorder("Service Status"));

        panel.add(createServiceCard("Primary Database", "99.99%", "12ms", true));
        panel.add(createServiceCard("Replica Database", "99.98%", "18ms", true));
        panel.add(createServiceCard("Authentication Service", "99.95%", "45ms", true));
        panel.add(createServiceCard("API Gateway", "99.99%", "8ms", true));
        panel.add(createServiceCard("Smart Card Service", "98.50%", "156ms", false));
        panel.add(createServiceCard("File Storage", "99.97%", "34ms", true));
        panel.add(createServiceCard("Backup Service", "100%", "0ms", true));
        panel.add(createServiceCard("Analytics Engine", "99.90%", "89ms", true));

        return panel;
    }
    
    private JPanel createServiceCard(String name, String uptime, String latency, boolean isHealthy) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(new LineBorder(isHealthy ? SUCCESS_GREEN : DEGRADED_ORANGE, 2));
        
        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBorder(new EmptyBorder(10,15,10,15));
        content.setOpaque(false);

        JLabel nameLabel = new JLabel(name);
        nameLabel.setFont(BOLD_FONT);
        JLabel uptimeLabel = new JLabel("Uptime: " + uptime);
        uptimeLabel.setForeground(TEXT_COLOR);
        JLabel latencyLabel = new JLabel(latency);
        latencyLabel.setFont(new Font("SansSerif", Font.BOLD, 20));
        if(!isHealthy) latencyLabel.setForeground(DEGRADED_ORANGE);
        
        content.add(nameLabel);
        content.add(uptimeLabel);
        content.add(latencyLabel);
        card.add(content, BorderLayout.CENTER);
        return card;
    }

    private JPanel createAlertsAndBackupPanel() {
        JPanel panel = new JPanel(new GridLayout(1, 2, 20, 0));
        panel.setOpaque(false);

        panel.add(createRecentAlertsPanel());
        panel.add(createBackupPanel());
        return panel;
    }

    private JPanel createRecentAlertsPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createTitledBorder("Recent Alerts"));
        panel.setOpaque(false);

        panel.add(createAlertItem("Smart Card Service latency above threshold", "15 min ago", true));
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(createAlertItem("Scheduled maintenance completed successfully", "2 hours ago", false));

        return panel;
    }
    
    private JPanel createAlertItem(String message, String time, boolean isWarning) {
        JPanel item = new JPanel(new BorderLayout(10,0));
        item.setBackground(Color.WHITE);
        item.setBorder(new EmptyBorder(10,10,10,10));
        JLabel label = new JLabel(message);
        if(isWarning) label.setForeground(DEGRADED_ORANGE);
        
        JLabel timeLabel = new JLabel(time);
        timeLabel.setForeground(TEXT_COLOR);
        item.add(label, BorderLayout.CENTER);
        item.add(timeLabel, BorderLayout.EAST);
        return item;
    }

    private JPanel createBackupPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Backup & Maintenance"));
        panel.setOpaque(false);
        
        JPanel content = new JPanel(new BorderLayout());
        content.setBackground(Color.WHITE);
        content.setBorder(new EmptyBorder(10,15,10,15));
        
        JLabel title = new JLabel("Last Backup");
        JLabel details = new JLabel("2 hours ago â¢ 156 GB â¢ All databases");
        details.setForeground(TEXT_COLOR);
        JLabel status = new JLabel("Successful");
        status.setForeground(SUCCESS_GREEN);

        JPanel textPanel = new JPanel();
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
        textPanel.setOpaque(false);
        textPanel.add(title);
        textPanel.add(details);
        textPanel.add(status);
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.setOpaque(false);
        buttonPanel.add(new JButton("Download"));
        buttonPanel.add(new JButton("Run Now"));

        content.add(textPanel, BorderLayout.CENTER);
        content.add(buttonPanel, BorderLayout.SOUTH);
        panel.add(content, BorderLayout.CENTER);
        return panel;
    }
}
