package com.example.demo;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;

public class RegisterPatientPanel extends JPanel {

    private static final Color BACKGROUND_COLOR = new Color(248, 249, 250);
    private static final Color ACCENT_GREEN = new Color(0, 150, 136);
    private static final Font BOLD_FONT = new Font("SansSerif", Font.BOLD, 14);
    private static final Color TEXT_COLOR = new Color(108, 117, 125);
    private static final Color LIGHT_GRAY_BORDER = new Color(233, 236, 239);

    public RegisterPatientPanel() {
        setLayout(new BorderLayout(0, 20));
        setBackground(BACKGROUND_COLOR);
        setBorder(new EmptyBorder(20, 30, 20, 30));

        // Header
        JLabel title = new JLabel("Register New Patient");
        title.setFont(new Font("SansSerif", Font.BOLD, 24));
        add(title, BorderLayout.NORTH);

        // Main form area
        JPanel formContainer = new JPanel(new BorderLayout(20, 20));
        formContainer.setOpaque(false);
        
        JPanel mainFormPanel = new JPanel(new GridLayout(1, 2, 20, 20));
        mainFormPanel.setOpaque(false);
        mainFormPanel.add(createLeftFormPanel());
        mainFormPanel.add(createRightFormPanel());
        
        formContainer.add(mainFormPanel, BorderLayout.CENTER);
        
        // Bottom buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.setOpaque(false);
        JButton clearButton = new JButton("Clear Form");
        JButton registerButton = new JButton("Register Patient");
        registerButton.setBackground(ACCENT_GREEN);
        registerButton.setForeground(Color.WHITE);
        buttonPanel.add(clearButton);
        buttonPanel.add(registerButton);
        
        formContainer.add(buttonPanel, BorderLayout.SOUTH);

        add(formContainer, BorderLayout.CENTER);
    }

    private JPanel createLeftFormPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setOpaque(false);
        
        panel.add(createPersonalInfoPanel());
        panel.add(Box.createRigidArea(new Dimension(0, 20)));
        panel.add(createMedicalInfoPanel());
        panel.add(Box.createVerticalGlue());

        return panel;
    }

    private JPanel createRightFormPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setOpaque(false);
        
        panel.add(createContactAddressPanel());
        panel.add(Box.createRigidArea(new Dimension(0, 20)));
        panel.add(createInsuranceInfoPanel());
        panel.add(Box.createVerticalGlue());

        return panel;
    }
    
    private JPanel createWhiteBox(LayoutManager layout) {
        JPanel panel = new JPanel(layout);
        panel.setBackground(Color.WHITE);
        panel.setBorder(new CompoundBorder(new LineBorder(LIGHT_GRAY_BORDER), new EmptyBorder(15, 15, 15, 15)));
        return panel;
    }
    
    private JPanel createField(String label, JComponent component) {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.setOpaque(false);
        panel.add(new JLabel(label), BorderLayout.NORTH);
        panel.add(component, BorderLayout.CENTER);
        return panel;
    }

    private JPanel createPersonalInfoPanel() {
        JPanel box = createWhiteBox(new BorderLayout(10, 10));
        box.setBorder(new CompoundBorder(
            BorderFactory.createTitledBorder(new EmptyBorder(0,0,0,0), "  Personal Information  ", TitledBorder.LEFT, TitledBorder.TOP, BOLD_FONT, TEXT_COLOR),
            new EmptyBorder(20, 15, 15, 15)
        ));
        
        JPanel grid = new JPanel(new GridLayout(0, 2, 10, 10));
        grid.setOpaque(false);
        grid.add(createField("First Name *", new JTextField("Enter first name")));
        grid.add(createField("Last Name *", new JTextField("Enter last name")));
        
        JPanel personalDetails = new JPanel();
        personalDetails.setLayout(new BoxLayout(personalDetails, BoxLayout.Y_AXIS));
        personalDetails.setOpaque(false);
        personalDetails.add(grid);
        personalDetails.add(Box.createRigidArea(new Dimension(0, 10)));
        personalDetails.add(createField("National ID (NIN)", new JTextField("CM12345678ABCDE")));
        personalDetails.add(Box.createRigidArea(new Dimension(0, 10)));

        JPanel grid2 = new JPanel(new GridLayout(0, 2, 10, 10));
        grid2.setOpaque(false);
        grid2.add(createField("Date of Birth", new JTextField("dd/mm/yyyy")));
        grid2.add(createField("Gender *", new JComboBox<>(new String[]{"Select gender", "Male", "Female"})));
        grid2.add(createField("Blood Group", new JComboBox<>(new String[]{"Select blood group", "O+", "O-"})));
        grid2.add(createField("Phone Number", new JTextField("+256 700 000 000")));
        
        personalDetails.add(grid2);
        personalDetails.add(Box.createRigidArea(new Dimension(0, 10)));
        personalDetails.add(createField("Email (Optional)", new JTextField("patient@email.com")));

        box.add(personalDetails, BorderLayout.CENTER);
        return box;
    }

    private JPanel createMedicalInfoPanel() {
        JPanel box = createWhiteBox(new BorderLayout(10, 10));
        box.setBorder(new CompoundBorder(
            BorderFactory.createTitledBorder(new EmptyBorder(0,0,0,0), "  Medical Information  ", TitledBorder.LEFT, TitledBorder.TOP, BOLD_FONT, TEXT_COLOR),
            new EmptyBorder(20, 15, 15, 15)
        ));
        JTextArea allergies = new JTextArea("List any known allergies (e.g., Penicillin, Sulfa drugs, Aspirin)", 4, 0);
        allergies.setLineWrap(true);
        allergies.setWrapStyleWord(true);
        box.add(new JScrollPane(allergies));
        return box;
    }

    private JPanel createContactAddressPanel() {
        JPanel box = createWhiteBox(new BorderLayout(10, 10));
        box.setBorder(new CompoundBorder(
            BorderFactory.createTitledBorder(new EmptyBorder(0,0,0,0), "  Contact & Address  ", TitledBorder.LEFT, TitledBorder.TOP, BOLD_FONT, TEXT_COLOR),
            new EmptyBorder(20, 15, 15, 15)
        ));

        JPanel fields = new JPanel();
        fields.setLayout(new BoxLayout(fields, BoxLayout.Y_AXIS));
        fields.setOpaque(false);

        fields.add(createField("Physical Address", new JTextField("Village, Parish, Sub-county...")));
        fields.add(Box.createRigidArea(new Dimension(0, 10)));
        fields.add(createField("District", new JComboBox<>(new String[]{"Select district"})));
        fields.add(Box.createRigidArea(new Dimension(0, 20)));
        
        // Emergency Contact sub-panel
        JPanel emergencyPanel = new JPanel();
        emergencyPanel.setLayout(new BoxLayout(emergencyPanel, BoxLayout.Y_AXIS));
        emergencyPanel.setOpaque(false);
        emergencyPanel.setBorder(BorderFactory.createTitledBorder("EMERGENCY CONTACT"));

        emergencyPanel.add(createField("Contact Name", new JTextField("Emergency contact name")));
        emergencyPanel.add(Box.createRigidArea(new Dimension(0, 10)));

        JPanel grid = new JPanel(new GridLayout(1, 2, 10, 10));
        grid.setOpaque(false);
        grid.add(createField("Contact Phone", new JTextField("+256...")));
        grid.add(createField("Relationship", new JComboBox<>(new String[]{"Select..."})));
        emergencyPanel.add(grid);

        fields.add(emergencyPanel);
        box.add(fields, BorderLayout.CENTER);
        return box;
    }

    private JPanel createInsuranceInfoPanel() {
        JPanel box = createWhiteBox(new BorderLayout(10, 10));
         box.setBorder(new CompoundBorder(
            BorderFactory.createTitledBorder(new EmptyBorder(0,0,0,0), "  Insurance Information (Optional)  ", TitledBorder.LEFT, TitledBorder.TOP, BOLD_FONT, TEXT_COLOR),
            new EmptyBorder(20, 15, 15, 15)
        ));
        box.add(createField("Insurance Provider", new JComboBox<>(new String[]{"Select provider"})));
        return box;
    }
}
