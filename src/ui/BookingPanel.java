package ui;

import dao.PassengerDAO;
import dao.BookingDAO;
import dao.FlightDAO;
import models.Flight;
import models.Passenger;
import models.Booking;
import models.User;
import utils.ValidationUtil;
import utils.DateUtil;
import constants.AppConstants;
import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;

public class BookingPanel extends JPanel {
    private MainDashboard dashboard;
    private User currentUser;
    private Flight selectedFlight;
    private PassengerDAO passengerDAO;
    private BookingDAO bookingDAO;
    private FlightDAO flightDAO;
    
    private JTextField firstNameField, lastNameField, passportField, phoneField, emailField;
    private JComboBox<String> genderCombo, nationalityCombo;
    private JSpinner dobSpinner;
    
    public BookingPanel(MainDashboard dashboard, User user, Flight flight) {
        this.dashboard = dashboard;
        this.currentUser = user;
        this.selectedFlight = flight;
        this.passengerDAO = new PassengerDAO();
        this.bookingDAO = new BookingDAO();
        this.flightDAO = new FlightDAO();
        initializeUI();
    }
    
    private void initializeUI() {
        setLayout(new BorderLayout(10, 10));
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Flight Details Panel
        JPanel flightPanel = createFlightDetailsPanel();
        add(flightPanel, BorderLayout.NORTH);
        
        // Passenger Form Panel
        JPanel passengerPanel = createPassengerFormPanel();
        add(passengerPanel, BorderLayout.CENTER);
        
        // Payment and Action Panel
        JPanel actionPanel = createActionPanel();
        add(actionPanel, BorderLayout.SOUTH);
    }
    
    private JPanel createFlightDetailsPanel() {
        JPanel panel = new JPanel(new GridLayout(3, 2, 15, 10));
        panel.setBackground(new Color(230, 245, 255));
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(30, 136, 229), 2),
                "Selected Flight Details",
                0, 0,
                new Font("Segoe UI", Font.BOLD, 18),
                new Color(30, 136, 229)
            ),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        panel.setPreferredSize(new Dimension(1150, 140));
        
        addDetailLabel(panel, "Flight:", selectedFlight.getFlightNumber() + " - " + selectedFlight.getAirlineName());
        addDetailLabel(panel, "Route:", selectedFlight.getDepartureCity() + " → " + selectedFlight.getArrivalCity());
        addDetailLabel(panel, "Departure:", DateUtil.formatDateTime(selectedFlight.getDepartureTime()));
        addDetailLabel(panel, "Arrival:", DateUtil.formatDateTime(selectedFlight.getArrivalTime()));
        addDetailLabel(panel, "Duration:", selectedFlight.getDuration());
        addDetailLabel(panel, "Price:", "₹" + String.format("%.2f", selectedFlight.getPrice()));
        
        return panel;
    }
    
    private void addDetailLabel(JPanel panel, String label, String value) {
        JLabel lblLabel = new JLabel(label);
        lblLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        panel.add(lblLabel);
        
        JLabel lblValue = new JLabel(value);
        lblValue.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        panel.add(lblValue);
    }
    
    private JPanel createPassengerFormPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(100, 100, 100)),
            "Passenger Details",
            0, 0,
            new Font("Segoe UI", Font.BOLD, 16)
        ));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 10, 10, 10);
        
        // First Name
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("First Name:"), gbc);
        gbc.gridx = 1;
        firstNameField = new JTextField(20);
        panel.add(firstNameField, gbc);
        
        // Last Name
        gbc.gridx = 2; gbc.gridy = 0;
        panel.add(new JLabel("Last Name:"), gbc);
        gbc.gridx = 3;
        lastNameField = new JTextField(20);
        panel.add(lastNameField, gbc);
        
        // Date of Birth
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(new JLabel("Date of Birth:"), gbc);
        gbc.gridx = 1;
        SpinnerDateModel dobModel = new SpinnerDateModel();
        dobSpinner = new JSpinner(dobModel);
        JSpinner.DateEditor dobEditor = new JSpinner.DateEditor(dobSpinner, "dd-MM-yyyy");
        dobSpinner.setEditor(dobEditor);
        panel.add(dobSpinner, gbc);
        
        // Gender
        gbc.gridx = 2; gbc.gridy = 1;
        panel.add(new JLabel("Gender:"), gbc);
        gbc.gridx = 3;
        genderCombo = new JComboBox<>(new String[]{"Male", "Female", "Other"});
        panel.add(genderCombo, gbc);
        
        // Nationality
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(new JLabel("Nationality:"), gbc);
        gbc.gridx = 1;
        nationalityCombo = new JComboBox<>(new String[]{"Indian", "American", "British", "Canadian", "Other"});
        panel.add(nationalityCombo, gbc);
        
        // Passport
        gbc.gridx = 2; gbc.gridy = 2;
        panel.add(new JLabel("Passport (e.g., P1234567):"), gbc);
        gbc.gridx = 3;
        passportField = new JTextField(20);
        panel.add(passportField, gbc);
        
        // Phone
        gbc.gridx = 0; gbc.gridy = 3;
        panel.add(new JLabel("Phone:"), gbc);
        gbc.gridx = 1;
        phoneField = new JTextField(20);
        panel.add(phoneField, gbc);
        
        // Email
        gbc.gridx = 2; gbc.gridy = 3;
        panel.add(new JLabel("Email:"), gbc);
        gbc.gridx = 3;
        emailField = new JTextField(20);
        panel.add(emailField, gbc);
        
        return panel;
    }
    
    private JPanel createActionPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 10));
        panel.setBackground(Color.WHITE);
        
        JButton backButton = new JButton("← Back to Search");
        backButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        backButton.setBackground(new Color(150, 150, 150));
        backButton.setForeground(Color.WHITE);
        backButton.setFocusPainted(false);
        backButton.setBorderPainted(false);
        backButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        backButton.setPreferredSize(new Dimension(180, 40));
        backButton.addActionListener(e -> dashboard.showPanel("search"));
        panel.add(backButton);
        
        JButton confirmButton = new JButton("Confirm & Pay ₹" + String.format("%.2f", selectedFlight.getPrice()));
        confirmButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        confirmButton.setBackground(new Color(76, 175, 80));
        confirmButton.setForeground(Color.WHITE);
        confirmButton.setFocusPainted(false);
        confirmButton.setBorderPainted(false);
        confirmButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        confirmButton.setPreferredSize(new Dimension(250, 40));
        confirmButton.addActionListener(e -> processBooking());
        panel.add(confirmButton);
        
        return panel;
    }
    
    private void processBooking() {
        // Validate inputs
        if (!validateInputs()) {
            return;
        }
        
        // Create passenger
        java.util.Date dob = (java.util.Date) dobSpinner.getValue();
        LocalDate dobLocal = new java.sql.Date(dob.getTime()).toLocalDate();
        
        Passenger passenger = new Passenger(
            firstNameField.getText().trim(),
            lastNameField.getText().trim(),
            dobLocal,
            (String) genderCombo.getSelectedItem(),
            (String) nationalityCombo.getSelectedItem(),
            passportField.getText().trim().toUpperCase(),
            phoneField.getText().trim(),
            emailField.getText().trim()
        );
        
        int passengerId = passengerDAO.addPassenger(passenger);
        
        if (passengerId == -1) {
            JOptionPane.showMessageDialog(this,
                "Failed to save passenger details!",
                "Error",
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Create booking
        String bookingRef = bookingDAO.generateBookingReference();
        String seatNumber = generateSeatNumber();
        
        Booking booking = new Booking(
            currentUser.getUserId(),
            selectedFlight.getFlightId(),
            passengerId,
            bookingRef,
            seatNumber,
            selectedFlight.getPrice(),
            AppConstants.PAYMENT_COMPLETED,
            AppConstants.BOOKING_CONFIRMED
        );
        
        int bookingId = bookingDAO.createBooking(booking);
        
        if (bookingId > 0) {
            // Update available seats
            flightDAO.updateAvailableSeats(
                selectedFlight.getFlightId(),
                selectedFlight.getAvailableSeats() - 1
            );
            
            JOptionPane.showMessageDialog(this,
                "Booking Successful!\n\n" +
                "Booking Reference: " + bookingRef + "\n" +
                "Seat Number: " + seatNumber + "\n" +
                "Passenger: " + passenger.getFullName() + "\n\n" +
                "Your e-ticket has been sent to " + passenger.getEmail(),
                "Booking Confirmed",
                JOptionPane.INFORMATION_MESSAGE);
            
            dashboard.showPanel("history");
        } else {
            JOptionPane.showMessageDialog(this,
                "Booking failed! Please try again.",
                "Error",
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private boolean validateInputs() {
        if (!ValidationUtil.isNotEmpty(firstNameField.getText())) {
            showError("Please enter first name!");
            return false;
        }
        
        if (!ValidationUtil.isNotEmpty(lastNameField.getText())) {
            showError("Please enter last name!");
            return false;
        }
        
        if (!ValidationUtil.isValidPassport(passportField.getText().trim())) {
            showError("Invalid passport number! Format: P1234567");
            return false;
        }
        
        if (!ValidationUtil.isValidPhone(phoneField.getText().trim())) {
            showError("Invalid phone number! Enter 10 digits.");
            return false;
        }
        
        if (!ValidationUtil.isValidEmail(emailField.getText().trim())) {
            showError("Invalid email address!");
            return false;
        }
        
        return true;
    }
    
    private String generateSeatNumber() {
        int row = (int) (Math.random() * 30) + 1;
        char seat = (char) ('A' + (int) (Math.random() * 6));
        return row + "" + seat;
    }
    
    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Validation Error", JOptionPane.ERROR_MESSAGE);
    }
}
