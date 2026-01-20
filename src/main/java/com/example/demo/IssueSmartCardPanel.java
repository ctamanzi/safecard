package com.example.demo;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;

public class IssueSmartCardPanel extends JPanel {

    private static final Color BACKGROUND_COLOR = new Color(248, 249, 250);
    private static final Font BOLD_FONT = new Font("SansSerif", Font.BOLD, 14);
    private static final Color TEXT_COLOR = new Color(108, 117, 125);
    private static final Color LIGHT_GRAY_BORDER = new Color(233, 236, 239);
    private static final Color GREEN_ACCENT = new Color(22, 163, 74);

    public IssueSmartCardPanel() {
        setLayout(new BorderLayout(20, 20));
        setBackground(BACKGROUND_COLOR);
        setBorder(new EmptyBorder(20, 30, 20, 30));

        // Header
        JLabel title = new JLabel("Issue Smart Card");
        title.setFont(new Font("SansSerif", Font.BOLD, 24));
        add(title, BorderLayout.NORTH);

        // Main Content
        JPanel mainContent = new JPanel(new GridLayout(1, 2, 20, 0));
        mainContent.setOpaque(false);
        mainContent.add(createPatientSelectionPanel());
        mainContent.add(createCardIssuancePanel());

        add(mainContent, BorderLayout.CENTER);
    }

    private JPanel createPatientSelectionPanel() {
        JPanel panel = new JPanel(new BorderLayout(0, 10));
        panel.setBackground(Color.WHITE);
        panel.setBorder(new CompoundBorder(new LineBorder(LIGHT_GRAY_BORDER), new EmptyBorder(15, 15, 15, 15)));
        
        JLabel title = new JLabel("Select Patient");
        title.setFont(BOLD_FONT);
        panel.add(title, BorderLayout.NORTH);

        JTextField searchField = new JTextField("Search by name, ID, or NIN...");
        panel.add(searchField, BorderLayout.CENTER);

        // Patient List
        JList<JPanel> patientList = new JList<>();
        DefaultListModel<JPanel> model = new DefaultListModel<>();
        model.addElement(createPatientListItem("John Doe", "PAT-001", "1980-05-15", false));
        model.addElement(createPatientListItem("Mary Nakato", "PAT-002", "1992-08-22", true));
        model.addElement(createPatientListItem("Peter Okello", "PAT-003", "1975-03-10", false));
        model.addElement(createPatientListItem("Grace Atim", "PAT-004", "1988-11-28", false));
        model.addElement(createPatientListItem("James Ochieng", "PAT-005", "1965-07-03", true));
        patientList.setModel(model);
        patientList.setCellRenderer(new PanelListCellRenderer());

        panel.add(new JScrollPane(patientList), BorderLayout.SOUTH);

        return panel;
    }

    private JPanel createPatientListItem(String name, String patId, String dob, boolean issued) {
        JPanel item = new JPanel(new BorderLayout(10, 0));
        item.setBackground(Color.WHITE);
        item.setBorder(new EmptyBorder(10,5,10,10));

        JLabel nameLabel = new JLabel(String.format("<html><b>%s</b><br>%s</html>", name, patId));
        JLabel dobLabel = new JLabel(dob);
        dobLabel.setForeground(TEXT_COLOR);
        
        JLabel status = new JLabel(issued ? "Issued" : "No Card");
        status.setForeground(issued ? GREEN_ACCENT : Color.RED);
        if (issued) {
            status.setFont(BOLD_FONT);
        }

        item.add(nameLabel, BorderLayout.CENTER);
        item.add(dobLabel, BorderLayout.EAST);
        item.add(status, BorderLayout.SOUTH);
        return item;
    }

    private JPanel createCardIssuancePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(new CompoundBorder(new LineBorder(LIGHT_GRAY_BORDER), new EmptyBorder(15, 15, 15, 15)));
        
        JLabel title = new JLabel("Card Issuance");
        title.setFont(BOLD_FONT);
        panel.add(title, BorderLayout.NORTH);

        JPanel centerMessage = new JPanel(new GridLayout(2,1));
        centerMessage.setOpaque(false);
        JLabel message = new JLabel("No Patient Selected", SwingConstants.CENTER);
        message.setFont(new Font("SansSerif", Font.PLAIN, 16));
        JLabel subMessage = new JLabel("Select a patient from the list on the left to start the smart card issuance process.", SwingConstants.CENTER);
        subMessage.setForeground(TEXT_COLOR);
        centerMessage.add(message);
        centerMessage.add(subMessage);

        panel.add(centerMessage, BorderLayout.CENTER);
        return panel;
    }

    // Custom cell renderer to display JPanels in a JList
    class PanelListCellRenderer implements ListCellRenderer<JPanel> {
        @Override
        public Component getListCellRendererComponent(JList<? extends JPanel> list, JPanel value, int index, boolean isSelected, boolean cellHasFocus) {
            if (isSelected) {
                value.setBackground(list.getSelectionBackground());
                value.setForeground(list.getSelectionForeground());
            } else {
                value.setBackground(list.getBackground());
                value.setForeground(list.getForeground());
            }
            return value;
        }
    }
}
