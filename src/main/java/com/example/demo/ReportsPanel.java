package com.example.demo;

import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;

public class ReportsPanel extends JPanel {

    private static final Color BACKGROUND_COLOR = new Color(248, 249, 250);
    private static final Color TEXT_COLOR = new Color(108, 117, 125);
    private static final Color LIGHT_GRAY_BORDER = new Color(233, 236, 239);

    public ReportsPanel() {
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
        JLabel title = new JLabel("Reports & Analytics");
        title.setFont(new Font("SansSerif", Font.BOLD, 24));
        
        JComboBox<String> timeDropdown = new JComboBox<>(new String[]{"This Month", "Last Month", "This Year"});
        
        header.add(title, BorderLayout.WEST);
        header.add(timeDropdown, BorderLayout.EAST);
        return header;
    }

    private JPanel createMainContent() {
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setOpaque(false);
        
        mainPanel.add(createSummaryCards());
        mainPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        mainPanel.add(createChartsPanel());
        mainPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        mainPanel.add(createCardIssuancePanel());
        mainPanel.add(Box.createVerticalGlue());

        return mainPanel;
    }

    private JPanel createSummaryCards() {
        JPanel summaryPanel = new JPanel(new GridLayout(1, 4, 20, 0));
        summaryPanel.setOpaque(false);
        summaryPanel.add(createSummaryCard("Total Encounters", "2,019", "+12.5% from last month"));
        summaryPanel.add(createSummaryCard("New Patients", "435", "+8.2% from last month"));
        summaryPanel.add(createSummaryCard("Cards Issued", "196", "+15.3% from last month"));
        summaryPanel.add(createSummaryCard("Avg. Daily Visits", "67", "Across all departments"));
        return summaryPanel;
    }

    private JPanel createSummaryCard(String title, String value, String subtitle) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(new CompoundBorder(new LineBorder(LIGHT_GRAY_BORDER), new EmptyBorder(15, 20, 15, 20)));
        JLabel titleLabel = new JLabel(title);
        titleLabel.setForeground(TEXT_COLOR);
        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(new Font("SansSerif", Font.BOLD, 28));
        JLabel subLabel = new JLabel(subtitle);
        subLabel.setForeground(TEXT_COLOR);

        card.add(titleLabel, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);
        card.add(subLabel, BorderLayout.SOUTH);
        return card;
    }

    private JPanel createChartsPanel() {
        JPanel chartsPanel = new JPanel(new GridLayout(1, 2, 20, 0));
        chartsPanel.setOpaque(false);
        chartsPanel.add(createChartPlaceholder("Encounters & Patients Trend"));
        chartsPanel.add(createChartPlaceholder("Visits by Department"));
        return chartsPanel;
    }
    
    private JPanel createCardIssuancePanel() {
        return createChartPlaceholder("Card Issuance & Renewals");
    }
    
    private JPanel createChartPlaceholder(String title) {
        JPanel placeholder = new JPanel(new GridBagLayout());
        placeholder.setBackground(Color.WHITE);
        placeholder.setBorder(BorderFactory.createTitledBorder(new LineBorder(LIGHT_GRAY_BORDER), title, TitledBorder.LEFT, TitledBorder.TOP, new Font("SansSerif", Font.BOLD, 16), Color.BLACK));
        placeholder.add(new JLabel("[" + title + " Chart]"));
        placeholder.setPreferredSize(new Dimension(0, 300));
        return placeholder;
    }
}
