package com.example.demo;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;

public class PatientLookupPanel extends JPanel {

    private static final Color BACKGROUND_COLOR = new Color(248, 249, 250);
    private static final Color TEXT_COLOR = new Color(108, 117, 125);
    private static final Color LIGHT_GRAY_BORDER = new Color(233, 236, 239);
    private static final Color ACCENT_GREEN = new Color(0, 150, 136);
    private static final Color ALERT_RED = new Color(220, 53, 69);

    private static final Font MAIN_FONT = new Font("SansSerif", Font.PLAIN, 14);
    private static final Font BOLD_FONT = new Font("SansSerif", Font.BOLD, 14);

    public PatientLookupPanel() {
        setLayout(new BorderLayout(20, 20));
        setBackground(BACKGROUND_COLOR);
        setBorder(new EmptyBorder(20, 20, 20, 20));

        add(createLeftPanel(), BorderLayout.WEST);
        add(createRightPanel(), BorderLayout.CENTER);
    }

    private JPanel createLeftPanel() {
        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.setOpaque(false);
        leftPanel.setPreferredSize(new Dimension(320, 0));

        leftPanel.add(createSmartCardReaderPanel());
        leftPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        leftPanel.add(createSearchPatientPanel());
        leftPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        leftPanel.add(createRecentSearchesPanel());
        leftPanel.add(Box.createVerticalGlue());

        return leftPanel;
    }

    private JPanel createRightPanel() {
        JPanel rightPanel = new JPanel(new BorderLayout());
        rightPanel.setOpaque(false);
        rightPanel.setBorder(BorderFactory.createTitledBorder("Search Results"));
        
        // This will hold the list of patients
        JPanel resultsPanel = new JPanel();
        resultsPanel.setLayout(new BoxLayout(resultsPanel, BoxLayout.Y_AXIS));
        resultsPanel.setOpaque(false);
        
        resultsPanel.add(createPatientResultCard("John Doe", "+256701234567", "UG-1234-5678-910", "45 yrs / M", "O+", "1 allergy"));
        resultsPanel.add(createPatientResultCard("Mary Nakato", "+256702345678", "UG-2345-6789-012", "33 yrs / F", "A+", null));
        resultsPanel.add(createPatientResultCard("Peter Ochieng", "+256703456789", "UG-3456-7890-123", "50 yrs / M", "B-", "2 allergies"));
        resultsPanel.add(createPatientResultCard("Grace Atim", "+256704567890", "UG-4567-8901-234", "37 yrs / F", "AB+", null));

        JScrollPane scrollPane = new JScrollPane(resultsPanel);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        
        rightPanel.add(new JLabel("4 patients found"), BorderLayout.NORTH);
        rightPanel.add(scrollPane, BorderLayout.CENTER);
        
        return rightPanel;
    }

    private JPanel createSmartCardReaderPanel() {
        JPanel panel = new JPanel(new BorderLayout(0, 15));
        panel.setBackground(Color.WHITE);
        panel.setBorder(new CompoundBorder(new LineBorder(LIGHT_GRAY_BORDER), new EmptyBorder(20, 20, 20, 20)));
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 200));

        JLabel title = new JLabel("Smart Card Reader", SwingConstants.CENTER);
        title.setFont(BOLD_FONT);
        JLabel subtitle = new JLabel("Insert or tap patient card to load their record", SwingConstants.CENTER);
        subtitle.setForeground(TEXT_COLOR);
        JButton simulateButton = new JButton("Simulate Card Read");

        JPanel textPanel = new JPanel();
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
        textPanel.setOpaque(false);
        textPanel.add(title);
        textPanel.add(subtitle);
        
        panel.add(textPanel, BorderLayout.CENTER);
        panel.add(simulateButton, BorderLayout.SOUTH);
        return panel;
    }
    
    private JPanel createSearchPatientPanel() {
        JPanel panel = new JPanel(new BorderLayout(0,10));
        panel.setBackground(Color.WHITE);
        panel.setBorder(new TitledBorder(new LineBorder(LIGHT_GRAY_BORDER), "Search Patient"));
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 200));

        JComboBox<String> searchType = new JComboBox<>(new String[]{"National ID (NIN)", "Patient ID", "Phone Number"});
        JTextField searchField = new JTextField("Enter NIN...");
        JButton searchButton = new JButton("Search National EMR");
        searchButton.setBackground(ACCENT_GREEN);
        searchButton.setForeground(Color.WHITE);
        
        panel.add(searchType, BorderLayout.NORTH);
        panel.add(searchField, BorderLayout.CENTER);
        panel.add(searchButton, BorderLayout.SOUTH);

        return panel;
    }
    
    private JPanel createRecentSearchesPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.WHITE);
        panel.setBorder(new TitledBorder(new LineBorder(LIGHT_GRAY_BORDER), "Recent Searches"));

        panel.add(createRecentSearchItem("UG-1234-5678-910", "10 mins ago"));
        panel.add(createRecentSearchItem("Mary Nakato", "25 mins ago"));
        panel.add(createRecentSearchItem("+256701234567", "1 hour ago"));
        
        return panel;
    }

    private JPanel createRecentSearchItem(String term, String time) {
        JPanel item = new JPanel(new BorderLayout());
        item.setOpaque(false);
        item.setBorder(new EmptyBorder(5, 10, 5, 10));
        item.add(new JLabel(term), BorderLayout.WEST);
        item.add(new JLabel(time), BorderLayout.EAST);
        return item;
    }
    
    private JPanel createPatientResultCard(String name, String phone, String nin, String ageGender, String blood, String alerts) {
        JPanel card = new JPanel(new BorderLayout(15,0));
        card.setBackground(Color.WHITE);
        card.setBorder(new CompoundBorder(new LineBorder(LIGHT_GRAY_BORDER), new EmptyBorder(10,15,10,15)));
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 80));

        // Left side: Name and Phone
        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));
        infoPanel.setOpaque(false);
        JLabel nameLabel = new JLabel(name);
        nameLabel.setFont(BOLD_FONT);
        JLabel phoneLabel = new JLabel(phone);
        phoneLabel.setForeground(TEXT_COLOR);
        infoPanel.add(nameLabel);
        infoPanel.add(phoneLabel);
        
        // Right side: Details grid
        JPanel detailsPanel = new JPanel(new GridLayout(1, 4, 15, 0));
        detailsPanel.setOpaque(false);
        detailsPanel.add(createDetail("NIN", nin));
        detailsPanel.add(createDetail("AGE/GENDER", ageGender));
        detailsPanel.add(createDetail("BLOOD GROUP", blood));
        
        if (alerts != null) {
            JLabel alertLabel = new JLabel(alerts);
            alertLabel.setOpaque(true);
            alertLabel.setBackground(ALERT_RED);
            alertLabel.setForeground(Color.WHITE);
            alertLabel.setBorder(new EmptyBorder(2, 5, 2, 5));
            detailsPanel.add(alertLabel);
        } else {
            detailsPanel.add(new JLabel("")); // empty placeholder
        }
        
        card.add(infoPanel, BorderLayout.WEST);
        card.add(detailsPanel, BorderLayout.CENTER);

        return card;
    }

    private JPanel createDetail(String label, String value) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setOpaque(false);
        JLabel labelLabel = new JLabel(label);
        labelLabel.setForeground(TEXT_COLOR);
        JLabel valueLabel = new JLabel(value);
        panel.add(labelLabel);
        panel.add(valueLabel);
        return panel;
    }
}
