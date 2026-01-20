package com.example.demo;

import javax.swing.*;
import java.awt.*;

public class PatientSummaryUI extends JFrame {

    private CardLayout cardLayout;
    private JPanel mainPanel;

    public PatientSummaryUI() {
        setTitle("SafeCard National EMR");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        // Create and add panels
        LoginPanel loginPanel = new LoginPanel(this);
        DoctorDashboardPanel doctorDashboard = new DoctorDashboardPanel();
        NurseDashboardPanel nurseDashboard = new NurseDashboardPanel();
        HospitalAdminDashboardPanel adminDashboard = new HospitalAdminDashboardPanel();
        SystemAdminDashboardPanel sysadminDashboard = new SystemAdminDashboardPanel();
        RecordsOfficerDashboardPanel recordsDashboard = new RecordsOfficerDashboardPanel();
        PharmacistDashboardPanel pharmacistDashboard = new PharmacistDashboardPanel();

        mainPanel.add(loginPanel, "login");
        mainPanel.add(doctorDashboard, "doctor");
        mainPanel.add(nurseDashboard, "nurse");
        mainPanel.add(adminDashboard, "admin");
        mainPanel.add(sysadminDashboard, "sysadmin");
        mainPanel.add(recordsDashboard, "records");
        mainPanel.add(pharmacistDashboard, "pharmacist");

        add(mainPanel);

        // Show login panel initially
        cardLayout.show(mainPanel, "login");
        setSize(1280, 800);
        setLocationRelativeTo(null);
    }

    public void showDashboard(String userType) {
        // Switch to the correct dashboard and maximize the window
        cardLayout.show(mainPanel, userType);
        setTitle("SafeCard EMR - " + userType.substring(0, 1).toUpperCase() + userType.substring(1) + " Dashboard");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
    }

    public static void main(String[] args) {
        if (GraphicsEnvironment.isHeadless()) {
            System.out.println("Headless environment detected. UI will not be launched.");
        } else {
            SwingUtilities.invokeLater(() -> {
                try {
                    UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
                } catch (Exception e) {
                    e.printStackTrace();
                }
                PatientSummaryUI ui = new PatientSummaryUI();
                ui.setVisible(true);
            });
        }
    }
}
