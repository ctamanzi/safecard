package com.example.demo;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.ActionListener;

public class LoginPanel extends JPanel {

    private static final Color PRIMARY_COLOR = new Color(34, 69, 62);
    private static final Color ACCENT_COLOR = new Color(0, 150, 136);
    private static final Color BACKGROUND_COLOR = Color.WHITE;
    private static final Color TEXT_COLOR = new Color(108, 117, 125);
    private static final Font MAIN_FONT = new Font("SansSerif", Font.PLAIN, 14);
    private static final Font BOLD_FONT = new Font("SansSerif", Font.BOLD, 14);

    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private final PatientSummaryUI mainFrame;

    public LoginPanel(PatientSummaryUI mainFrame) {
        this.mainFrame = mainFrame;

        setLayout(new GridLayout(1, 2));
        setBackground(BACKGROUND_COLOR);

        add(createLeftPanel());
        add(createRightPanel());

        addLoginActions();
    }

    private JPanel createLeftPanel() {
        JPanel leftPanel = new JPanel(new BorderLayout(0, 40));
        leftPanel.setBackground(PRIMARY_COLOR);
        leftPanel.setBorder(new EmptyBorder(50, 50, 50, 50));

        JLabel logo = new JLabel("<html><b>SafeCard EMR</b><br>National Electronic Medical Records</html>");
        logo.setFont(new Font("SansSerif", Font.PLAIN, 18));
        logo.setForeground(Color.WHITE);
        leftPanel.add(logo, BorderLayout.NORTH);

        // --- Center Content ---
        JPanel centerContent = new JPanel();
        centerContent.setLayout(new BoxLayout(centerContent, BoxLayout.Y_AXIS));
        centerContent.setOpaque(false);

        JLabel title = new JLabel("Connecting Uganda's");
        title.setFont(new Font("SansSerif", Font.BOLD, 40));
        title.setForeground(Color.WHITE);
        centerContent.add(title);

        JLabel title2 = new JLabel("Healthcare System");
        title2.setFont(new Font("SansSerif", Font.BOLD, 40));
        title2.setForeground(Color.WHITE);
        centerContent.add(title2);

        centerContent.add(Box.createRigidArea(new Dimension(0, 20)));

        JLabel subtitle = new JLabel("<html>Smart card-assisted access to centralized patient records<br>across all healthcare facilities.</html>");
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 16));
        subtitle.setForeground(new Color(200, 220, 220));
        centerContent.add(subtitle);

        centerContent.add(Box.createRigidArea(new Dimension(0, 50)));

        // --- Feature Boxes ---
        JPanel featureBoxes = new JPanel(new GridLayout(1, 2, 20, 0));
        featureBoxes.setOpaque(false);
        featureBoxes.setMaximumSize(new Dimension(Integer.MAX_VALUE, 150));
        featureBoxes.add(createFeatureBox("Secure Access", "Role-based data control"));
        featureBoxes.add(createFeatureBox("Multi-Facility", "Cross-hospital records"));
        centerContent.add(featureBoxes);

        JPanel wrapper = new JPanel(new FlowLayout(FlowLayout.LEFT));
        wrapper.setOpaque(false);
        wrapper.add(centerContent);
        leftPanel.add(wrapper, BorderLayout.CENTER);
        
        // --- Footer ---
        JLabel footer = new JLabel("© 2025 SafeCard EMR • Ministry of Health Uganda");
        footer.setFont(new Font("SansSerif", Font.PLAIN, 12));
        footer.setForeground(new Color(180, 200, 200));
        leftPanel.add(footer, BorderLayout.SOUTH);
        
        return leftPanel;
    }
    
    private JPanel createFeatureBox(String title, String description) {
        JPanel box = new JPanel(new BorderLayout());
        box.setBackground(new Color(44, 82, 75)); // Slightly lighter than PRIMARY_COLOR
        box.setBorder(new EmptyBorder(20, 20, 20, 20));
        JLabel titleLabel = new JLabel(title);
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(BOLD_FONT);
        JLabel descLabel = new JLabel(description);
        descLabel.setForeground(new Color(200, 220, 220));
        descLabel.setFont(MAIN_FONT);
        box.add(titleLabel, BorderLayout.NORTH);
        box.add(descLabel, BorderLayout.CENTER);
        return box;
    }

    private JPanel createRightPanel() {
        JPanel rightPanel = new JPanel(new GridBagLayout());
        rightPanel.setBackground(Color.WHITE);
        rightPanel.setBorder(new EmptyBorder(100, 80, 100, 80));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.insets = new Insets(0, 0, 5, 0);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

        JLabel title = new JLabel("Welcome back");
        title.setFont(new Font("SansSerif", Font.BOLD, 32));
        rightPanel.add(title, gbc);

        gbc.gridy++;
        gbc.insets = new Insets(0, 0, 30, 0);
        JLabel subtitle = new JLabel("Sign in to access the EMR system");
        subtitle.setFont(MAIN_FONT);
        subtitle.setForeground(TEXT_COLOR);
        rightPanel.add(subtitle, gbc);

        gbc.insets = new Insets(15, 0, 5, 0);

        gbc.gridy++;
        JLabel usernameLabel = new JLabel("Username");
        usernameLabel.setFont(BOLD_FONT);
        rightPanel.add(usernameLabel, gbc);

        gbc.gridy++;
        gbc.insets = new Insets(0, 0, 15, 0);
        usernameField = new JTextField();
        usernameField.setPreferredSize(new Dimension(0, 40));
        rightPanel.add(usernameField, gbc);

        gbc.gridy++;
        gbc.insets = new Insets(15, 0, 5, 0);
        JLabel passwordLabel = new JLabel("Password");
        passwordLabel.setFont(BOLD_FONT);
        rightPanel.add(passwordLabel, gbc);

        gbc.gridy++;
        gbc.insets = new Insets(0, 0, 30, 0);
        passwordField = new JPasswordField();
        passwordField.setPreferredSize(new Dimension(0, 40));
        rightPanel.add(passwordField, gbc);
        
        gbc.gridy++;
        loginButton = new JButton("Sign In");
        loginButton.setBackground(ACCENT_COLOR);
        loginButton.setForeground(Color.WHITE);
        loginButton.setFont(BOLD_FONT);
        loginButton.setPreferredSize(new Dimension(0, 45));
        rightPanel.add(loginButton, gbc);

        gbc.gridy++;
        gbc.insets = new Insets(40, 0, 10, 0);
        JLabel demoLabel = new JLabel("Demo Accounts (click to login)");
        demoLabel.setForeground(TEXT_COLOR);
        rightPanel.add(demoLabel, gbc);
        
        gbc.gridy++;
        gbc.insets = new Insets(5, 0, 5, 0);
        JPanel demoAccountsPanel = createDemoAccountsPanel();
        rightPanel.add(demoAccountsPanel, gbc);

        return rightPanel;
    }
    
    private JPanel createDemoAccountsPanel() {
        JPanel panel = new JPanel(new GridLayout(0, 2, 15, 15));
        panel.setOpaque(false);
        panel.add(createDemoButton("Doctor", "doctor.sarah", e -> mainFrame.showDashboard("doctor")));
        panel.add(createDemoButton("Nurse", "nurse.joy", e -> mainFrame.showDashboard("nurse")));
        panel.add(createDemoButton("Hospital Admin", "admin.mutesi", e -> mainFrame.showDashboard("admin")));
        panel.add(createDemoButton("Records Officer", "records.nakato", e -> mainFrame.showDashboard("records")));
        panel.add(createDemoButton("Pharmacist", "pharm.okello", e -> mainFrame.showDashboard("pharmacist")));
        panel.add(createDemoButton("System Admin", "sysadmin", e -> mainFrame.showDashboard("sysadmin")));
        return panel;
    }
    
    private JPanel createDemoButton(String role, String user, ActionListener listener) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(new LineBorder(new Color(222, 226, 230)));
        panel.setBackground(Color.WHITE);
        
        JLabel roleLabel = new JLabel(role);
        roleLabel.setFont(BOLD_FONT);
        JLabel userLabel = new JLabel(user);
        userLabel.setForeground(TEXT_COLOR);
        
        JPanel text = new JPanel();
        text.setLayout(new BoxLayout(text, BoxLayout.Y_AXIS));
        text.setBorder(new EmptyBorder(10, 10, 10, 10));
        text.setOpaque(false);
        text.add(roleLabel);
        text.add(userLabel);
        
        panel.add(text, BorderLayout.CENTER);
        panel.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        if (listener != null) {
            panel.addMouseListener(new java.awt.event.MouseAdapter() {
                public void mouseClicked(java.awt.event.MouseEvent evt) {
                    listener.actionPerformed(null);
                }
            });
        }
        
        return panel;
    }
    
    private void addLoginActions() {
        loginButton.addActionListener(e -> {
            String username = usernameField.getText();
            if (username.equals("doctor.sarah")) {
                mainFrame.showDashboard("doctor");
            } else if (username.equals("nurse.joy")) {
                mainFrame.showDashboard("nurse");
            } else if (username.equals("admin.mutesi")) {
                mainFrame.showDashboard("admin");
            } else if (username.equals("records.nakato")) {
                mainFrame.showDashboard("records");
            } else if (username.equals("pharm.okello")) {
                mainFrame.showDashboard("pharmacist");
            } else if (username.equals("sysadmin")) {
                mainFrame.showDashboard("sysadmin");
            } else {
                JOptionPane.showMessageDialog(this, "Invalid username or password", "Login Failed", JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}
