package ui;

import dao.UserDAO;
import models.User;
import utils.ValidationUtil;
import constants.AppConstants;
import javax.swing.*;
import java.awt.*;

public class RegisterFrame extends JFrame {
    private JTextField usernameField, emailField, phoneField, fullNameField;
    private JPasswordField passwordField, confirmPasswordField;
    private UserDAO userDAO;
    
    public RegisterFrame() {
        userDAO = new UserDAO();
        initializeUI();
    }
    
    private void initializeUI() {
        setTitle(AppConstants.APP_TITLE + " - Register");
        setSize(500, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(Color.WHITE);
        
        // Header
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(30, 136, 229));
        headerPanel.setPreferredSize(new Dimension(500, 100));
        JLabel titleLabel = new JLabel("Create New Account", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titleLabel.setForeground(Color.WHITE);
        headerPanel.add(titleLabel);
        
        // Form Panel
        JPanel formPanel = new JPanel();
        formPanel.setLayout(null);
        formPanel.setBackground(Color.WHITE);
        formPanel.setPreferredSize(new Dimension(500, 550));
        
        int yPos = 20;
        
        // Full Name
        JLabel nameLabel = new JLabel("Full Name:");
        nameLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        nameLabel.setBounds(50, yPos, 400, 25);
        formPanel.add(nameLabel);
        
        fullNameField = new JTextField();
        fullNameField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        fullNameField.setBounds(50, yPos + 30, 400, 35);
        fullNameField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200)),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        formPanel.add(fullNameField);
        yPos += 80;
        
        // Username
        JLabel userLabel = new JLabel("Username:");
        userLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        userLabel.setBounds(50, yPos, 400, 25);
        formPanel.add(userLabel);
        
        usernameField = new JTextField();
        usernameField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        usernameField.setBounds(50, yPos + 30, 400, 35);
        usernameField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200)),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        formPanel.add(usernameField);
        yPos += 80;
        
        // Email
        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        emailLabel.setBounds(50, yPos, 400, 25);
        formPanel.add(emailLabel);
        
        emailField = new JTextField();
        emailField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        emailField.setBounds(50, yPos + 30, 400, 35);
        emailField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200)),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        formPanel.add(emailField);
        yPos += 80;
        
        // Phone
        JLabel phoneLabel = new JLabel("Phone (10 digits):");
        phoneLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        phoneLabel.setBounds(50, yPos, 400, 25);
        formPanel.add(phoneLabel);
        
        phoneField = new JTextField();
        phoneField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        phoneField.setBounds(50, yPos + 30, 400, 35);
        phoneField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200)),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        formPanel.add(phoneField);
        yPos += 80;
        
        // Password
        JLabel passLabel = new JLabel("Password (min 6 characters):");
        passLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        passLabel.setBounds(50, yPos, 400, 25);
        formPanel.add(passLabel);
        
        passwordField = new JPasswordField();
        passwordField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        passwordField.setBounds(50, yPos + 30, 400, 35);
        passwordField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200)),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        formPanel.add(passwordField);
        yPos += 80;
        
        // Confirm Password
        JLabel confirmLabel = new JLabel("Confirm Password:");
        confirmLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        confirmLabel.setBounds(50, yPos, 400, 25);
        formPanel.add(confirmLabel);
        
        confirmPasswordField = new JPasswordField();
        confirmPasswordField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        confirmPasswordField.setBounds(50, yPos + 30, 400, 35);
        confirmPasswordField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200)),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        formPanel.add(confirmPasswordField);
        yPos += 80;
        
        // Register Button
        JButton registerButton = new JButton("REGISTER");
        registerButton.setBounds(50, yPos, 400, 40);
        registerButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        registerButton.setBackground(new Color(30, 136, 229));
        registerButton.setForeground(Color.WHITE);
        registerButton.setFocusPainted(false);
        registerButton.setBorderPainted(false);
        registerButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        registerButton.addActionListener(e -> handleRegister());
        formPanel.add(registerButton);
        
        // Back to Login
        JButton backButton = new JButton("← Back to Login");
        backButton.setBounds(150, yPos + 50, 200, 30);
        backButton.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        backButton.setForeground(new Color(30, 136, 229));
        backButton.setBorderPainted(false);
        backButton.setContentAreaFilled(false);
        backButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        backButton.addActionListener(e -> {
            dispose();
            new LoginFrame();
        });
        formPanel.add(backButton);
        
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(formPanel, BorderLayout.CENTER);
        
        add(mainPanel);
        setVisible(true);
    }
    
    private void handleRegister() {
        String fullName = fullNameField.getText().trim();
        String username = usernameField.getText().trim();
        String email = emailField.getText().trim();
        String phone = phoneField.getText().trim();
        String password = new String(passwordField.getPassword());
        String confirmPassword = new String(confirmPasswordField.getPassword());
        
        // Validation
        if (!ValidationUtil.isNotEmpty(fullName)) {
            showError("Please enter your full name!");
            return;
        }
        
        if (!ValidationUtil.isNotEmpty(username)) {
            showError("Please enter a username!");
            return;
        }
        
        if (!ValidationUtil.isValidEmail(email)) {
            showError("Please enter a valid email address!");
            return;
        }
        
        if (!ValidationUtil.isValidPhone(phone)) {
            showError("Please enter a valid 10-digit phone number!");
            return;
        }
        
        if (!ValidationUtil.isValidPassword(password)) {
            showError("Password must be at least 6 characters long!");
            return;
        }
        
        if (!password.equals(confirmPassword)) {
            showError("Passwords do not match!");
            return;
        }
        
        // Check if username exists
        if (userDAO.isUsernameExists(username)) {
            showError("Username already exists! Please choose another one.");
            return;
        }
        
        // Check if email exists
        if (userDAO.isEmailExists(email)) {
            showError("Email already registered! Please use another email.");
            return;
        }
        
        // Create user
        User user = new User(username, password, email, phone, fullName);
        
        if (userDAO.registerUser(user)) {
            JOptionPane.showMessageDialog(this,
                "Registration successful! Please login with your credentials.",
                "Success",
                JOptionPane.INFORMATION_MESSAGE);
            dispose();
            new LoginFrame();
        } else {
            showError("Registration failed! Please try again.");
        }
    }
    
    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Validation Error", JOptionPane.ERROR_MESSAGE);
    }
}
