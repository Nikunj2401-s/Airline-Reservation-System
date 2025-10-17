package ui;

import models.User;
import constants.AppConstants;
import javax.swing.*;
import java.awt.*;

public class MainDashboard extends JFrame {
    private User currentUser;
    private JPanel contentPanel;
    private CardLayout cardLayout;
    
    public MainDashboard(User user) {
        this.currentUser = user;
        initializeUI();
    }
    
    private void initializeUI() {
        setTitle(AppConstants.APP_TITLE);
        setSize(AppConstants.WINDOW_WIDTH, AppConstants.WINDOW_HEIGHT);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // Main Layout
        setLayout(new BorderLayout());
        
        // Top Navigation Bar
        JPanel navBar = createNavigationBar();
        add(navBar, BorderLayout.NORTH);
        
        // Content Panel with CardLayout
        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);
        contentPanel.setBackground(Color.WHITE);
        
        // Add panels
        contentPanel.add(new FlightSearchPanel(this, currentUser), "search");
        contentPanel.add(new BookingHistoryPanel(currentUser), "history");
        
        add(contentPanel, BorderLayout.CENTER);
        
        setVisible(true);
    }
    
    private JPanel createNavigationBar() {
        JPanel navBar = new JPanel();
        navBar.setLayout(new BorderLayout());
        navBar.setBackground(new Color(30, 136, 229));
        navBar.setPreferredSize(new Dimension(AppConstants.WINDOW_WIDTH, 70));
        
        // Left - Logo and Title
        JPanel leftPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 15));
        leftPanel.setBackground(new Color(30, 136, 229));
        
        JLabel logoLabel = new JLabel("✈ SkyWings");
        logoLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        logoLabel.setForeground(Color.WHITE);
        leftPanel.add(logoLabel);
        
        // Center - Navigation Buttons
        JPanel centerPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 15));
        centerPanel.setBackground(new Color(30, 136, 229));
        
        JButton searchButton = createNavButton("Search Flights", "search");
        JButton historyButton = createNavButton("My Bookings", "history");
        
        centerPanel.add(searchButton);
        centerPanel.add(historyButton);
        
        // Right - User Info
        JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 15));
        rightPanel.setBackground(new Color(30, 136, 229));
        
        JLabel userLabel = new JLabel("Welcome, " + currentUser.getFullName());
        userLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        userLabel.setForeground(Color.WHITE);
        rightPanel.add(userLabel);
        
        JButton logoutButton = new JButton("Logout");
        logoutButton.setFont(new Font("Segoe UI", Font.BOLD, 12));
        logoutButton.setBackground(new Color(239, 83, 80));
        logoutButton.setForeground(Color.WHITE);
        logoutButton.setFocusPainted(false);
        logoutButton.setBorderPainted(false);
        logoutButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        logoutButton.addActionListener(e -> handleLogout());
        rightPanel.add(logoutButton);
        
        navBar.add(leftPanel, BorderLayout.WEST);
        navBar.add(centerPanel, BorderLayout.CENTER);
        navBar.add(rightPanel, BorderLayout.EAST);
        
        return navBar;
    }
    
    private JButton createNavButton(String text, String panelName) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setBackground(new Color(25, 118, 210));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(150, 35));
        button.addActionListener(e -> showPanel(panelName));
        return button;
    }
    
    public void showPanel(String panelName) {
        cardLayout.show(contentPanel, panelName);
    }
    
    public void showBookingPanel(models.Flight selectedFlight) {
        BookingPanel bookingPanel = new BookingPanel(this, currentUser, selectedFlight);
        contentPanel.add(bookingPanel, "booking");
        cardLayout.show(contentPanel, "booking");
    }
    
    private void handleLogout() {
        int confirm = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to logout?",
            "Confirm Logout",
            JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            dispose();
            new LoginFrame();
        }
    }
}
