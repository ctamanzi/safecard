package com.example.demo;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class PatientCarePanel extends JPanel {

    private static final Color BACKGROUND_COLOR = new Color(248, 249, 250);
    private static final Color TEXT_COLOR = new Color(108, 117, 125);
    private static final Color LIGHT_GRAY_BORDER = new Color(233, 236, 239);
    private static final Color ACCENT_GREEN = new Color(0, 150, 136);

    private static final Font MAIN_FONT = new Font("SansSerif", Font.PLAIN, 14);
    private static final Font BOLD_FONT = new Font("SansSerif", Font.BOLD, 14);

    public PatientCarePanel() {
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
        leftPanel.add(createQuickActionsPanel());
        leftPanel.add(Box.createVerticalGlue());

        return leftPanel;
    }

    private JPanel createRightPanel() {
        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));
        rightPanel.setOpaque(false);

        rightPanel.add(createPatientListPanel());
        rightPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        rightPanel.add(createAddNotePanel());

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

    private JPanel createQuickActionsPanel() {
        JPanel panel = new JPanel(new GridLayout(2, 2, 10, 10));
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createTitledBorder("Quick Actions"));
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 200));

        panel.add(new JButton("Record Vitals"));
        panel.add(new JButton("Give Medication"));
        panel.add(new JButton("Add Note"));
        panel.add(new JButton("Report Issue"));

        return panel;
    }

    private JPanel createPatientListPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(new CompoundBorder(new LineBorder(LIGHT_GRAY_BORDER), new EmptyBorder(15, 15, 15, 15)));
        
        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.addTab("My Patients", createPatientTable());
        tabbedPane.addTab("Care Tasks", new JLabel("Care Tasks content goes here"));
        tabbedPane.addTab("Medications", new JLabel("Medications content goes here"));

        panel.add(tabbedPane, BorderLayout.CENTER);
        return panel;
    }

    private JScrollPane createPatientTable() {
        String[] columnNames = {"Patient", "Ward / Bed", "Status", "Priority", "Last Check"};
        Object[][] data = {
            {"Maria Nalwoga", "Medical Ward B12", "Vitals Pending", "High", "2 hours ago"},
            {"Joseph Okello", "Surgical Ward A05", "Medication Due", "Medium", "1 hour ago"},
            {"Sarah Namugabo", "Medical Ward B08", "Stable", "Low", "30 mins ago"},
            {"Peter Ochieng", "ICU ICU-2", "Critical", "Critical", "5 mins ago"},
            {"Grace Atim", "Maternity M03", "Stable", "Medium", "45 mins ago"}
        };

        DefaultTableModel model = new DefaultTableModel(data, columnNames) {
            public boolean isCellEditable(int row, int column) { return false; }
        };
        
        JTable table = new JTable(model);
        table.setRowHeight(35);
        table.setFont(MAIN_FONT);
        table.getTableHeader().setFont(BOLD_FONT);
        
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        return scrollPane;
    }

    private JPanel createAddNotePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(new TitledBorder(new LineBorder(LIGHT_GRAY_BORDER), "Add Care Note"));
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 200));

        JTextArea noteArea = new JTextArea("Enter care observations, patient condition updates, or handover notes...");
        noteArea.setLineWrap(true);
        noteArea.setWrapStyleWord(true);
        noteArea.setBorder(new EmptyBorder(10, 10, 10, 10));

        JButton addButton = new JButton("+ Add Note");
        addButton.setBackground(ACCENT_GREEN);
        addButton.setForeground(Color.WHITE);
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.setOpaque(false);
        buttonPanel.add(addButton);

        panel.add(new JScrollPane(noteArea), BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        return panel;
    }
}
