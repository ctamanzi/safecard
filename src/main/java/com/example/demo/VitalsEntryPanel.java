package com.example.demo;

import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;

public class VitalsEntryPanel extends JPanel {

    private static final Color BACKGROUND_COLOR = new Color(248, 249, 250);
    private static final Color TEXT_COLOR = new Color(108, 117, 125);
    private static final Color LIGHT_GRAY_BORDER = new Color(233, 236, 239);
    private static final Font BOLD_FONT = new Font("SansSerif", Font.BOLD, 14);

    public VitalsEntryPanel() {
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
        leftPanel.add(createMeasurementTypePanel());
        leftPanel.add(Box.createVerticalGlue());

        return leftPanel;
    }

    private JPanel createRightPanel() {
        JPanel rightPanel = new JPanel(new GridBagLayout());
        rightPanel.setBackground(Color.WHITE);
        rightPanel.setBorder(new LineBorder(LIGHT_GRAY_BORDER));

        JLabel placeholder = new JLabel("<html><center><h2>No Patient Selected</h2><p>Scan a patient's smart card to record vital signs.</p></center></html>");
        placeholder.setHorizontalAlignment(SwingConstants.CENTER);
        placeholder.setForeground(TEXT_COLOR);
        rightPanel.add(placeholder);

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
    
    private JPanel createMeasurementTypePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createTitledBorder("Measurement Type"));
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 80));

        JComboBox<String> measurementDropdown = new JComboBox<>(new String[]{"Routine Check", "Triage", "Follow-up"});
        panel.add(measurementDropdown, BorderLayout.CENTER);
        
        return panel;
    }
}
