package ui;

import dao.FlightDAO;
import models.Flight;
import models.User;
import constants.AppConstants;
import utils.DateUtil;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class FlightSearchPanel extends JPanel {
    private MainDashboard dashboard;
    private User currentUser;
    private FlightDAO flightDAO;
    
    private JComboBox<String> fromCombo, toCombo;
    private JSpinner dateSpinner;
    private JTable flightTable;
    private DefaultTableModel tableModel;
    
    public FlightSearchPanel(MainDashboard dashboard, User user) {
        this.dashboard = dashboard;
        this.currentUser = user;
        this.flightDAO = new FlightDAO();
        initializeUI();
    }
    
    private void initializeUI() {
        setLayout(new BorderLayout(10, 10));
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Search Panel
        JPanel searchPanel = createSearchPanel();
        add(searchPanel, BorderLayout.NORTH);
        
        // Results Panel
        JPanel resultsPanel = createResultsPanel();
        add(resultsPanel, BorderLayout.CENTER);
    }
    
    private JPanel createSearchPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(30, 136, 229), 2),
            "Search Flights",
            0,
            0,
            new Font("Segoe UI", Font.BOLD, 18),
            new Color(30, 136, 229)
        ));
        panel.setPreferredSize(new Dimension(1150, 120));
        
        JPanel formPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 20));
        formPanel.setBackground(Color.WHITE);
        
        // From
        JLabel fromLabel = new JLabel("From:");
        fromLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        formPanel.add(fromLabel);
        
        fromCombo = new JComboBox<>(AppConstants.CITIES);
        fromCombo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        fromCombo.setPreferredSize(new Dimension(150, 35));
        formPanel.add(fromCombo);
        
        // To
        JLabel toLabel = new JLabel("To:");
        toLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        formPanel.add(toLabel);
        
        toCombo = new JComboBox<>(AppConstants.CITIES);
        toCombo.setSelectedIndex(1);
        toCombo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        toCombo.setPreferredSize(new Dimension(150, 35));
        formPanel.add(toCombo);
        
        // Date
        JLabel dateLabel = new JLabel("Date:");
        dateLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        formPanel.add(dateLabel);
        
        SpinnerDateModel dateModel = new SpinnerDateModel();
        dateSpinner = new JSpinner(dateModel);
        JSpinner.DateEditor dateEditor = new JSpinner.DateEditor(dateSpinner, "dd-MM-yyyy");
        dateSpinner.setEditor(dateEditor);
        dateSpinner.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        dateSpinner.setPreferredSize(new Dimension(150, 35));
        formPanel.add(dateSpinner);
        
        // Search Button
        JButton searchButton = new JButton("🔍 Search Flights");
        searchButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        searchButton.setBackground(new Color(30, 136, 229));
        searchButton.setForeground(Color.WHITE);
        searchButton.setFocusPainted(false);
        searchButton.setBorderPainted(false);
        searchButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        searchButton.setPreferredSize(new Dimension(180, 40));
        searchButton.addActionListener(e -> searchFlights());
        formPanel.add(searchButton);
        
        panel.add(formPanel, BorderLayout.CENTER);
        return panel;
    }
    
    private JPanel createResultsPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(Color.WHITE);
        
        JLabel titleLabel = new JLabel("Available Flights");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        panel.add(titleLabel, BorderLayout.NORTH);
        
        // Table
        String[] columns = {"Flight No", "Airline", "Departure", "Arrival", "Duration", "Price (₹)", "Seats", "Aircraft"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        flightTable = new JTable(tableModel);
        flightTable.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        flightTable.setRowHeight(40);
        flightTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        flightTable.getTableHeader().setBackground(new Color(30, 136, 229));
        flightTable.getTableHeader().setForeground(Color.WHITE);
        flightTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        flightTable.setSelectionBackground(new Color(200, 230, 255));
        
        JScrollPane scrollPane = new JScrollPane(flightTable);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        // Book Button
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.setBackground(Color.WHITE);
        
        JButton bookButton = new JButton("Book Selected Flight →");
        bookButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        bookButton.setBackground(new Color(255, 167, 38));
        bookButton.setForeground(Color.WHITE);
        bookButton.setFocusPainted(false);
        bookButton.setBorderPainted(false);
        bookButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        bookButton.setPreferredSize(new Dimension(220, 40));
        bookButton.addActionListener(e -> bookFlight());
        buttonPanel.add(bookButton);
        
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private void searchFlights() {
        String from = (String) fromCombo.getSelectedItem();
        String to = (String) toCombo.getSelectedItem();
        
        if (from.equals(to)) {
            JOptionPane.showMessageDialog(this,
                "Departure and arrival cities cannot be the same!",
                "Validation Error",
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        java.util.Date selectedDate = (java.util.Date) dateSpinner.getValue();
        LocalDateTime searchDate = new java.sql.Timestamp(selectedDate.getTime()).toLocalDateTime();
        
        List<Flight> flights = flightDAO.searchFlights(from, to, searchDate);
        
        tableModel.setRowCount(0);
        
        if (flights.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "No flights found for the selected route and date!",
                "No Results",
                JOptionPane.INFORMATION_MESSAGE);
        } else {
            for (Flight flight : flights) {
                Object[] row = {
                    flight.getFlightNumber(),
                    flight.getAirlineName(),
                    DateUtil.formatTime(flight.getDepartureTime()),
                    DateUtil.formatTime(flight.getArrivalTime()),
                    flight.getDuration(),
                    String.format("%.2f", flight.getPrice()),
                    flight.getAvailableSeats() + "/" + flight.getTotalSeats(),
                    flight.getAircraftType()
                };
                tableModel.addRow(row);
            }
        }
    }
    
    private void bookFlight() {
        int selectedRow = flightTable.getSelectedRow();
        
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                "Please select a flight to book!",
                "No Selection",
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String flightNumber = (String) tableModel.getValueAt(selectedRow, 0);
        String from = (String) fromCombo.getSelectedItem();
        String to = (String) toCombo.getSelectedItem();
        
        java.util.Date selectedDate = (java.util.Date) dateSpinner.getValue();
        LocalDateTime searchDate = new java.sql.Timestamp(selectedDate.getTime()).toLocalDateTime();
        
        List<Flight> flights = flightDAO.searchFlights(from, to, searchDate);
        Flight selectedFlight = flights.stream()
            .filter(f -> f.getFlightNumber().equals(flightNumber))
            .findFirst()
            .orElse(null);
        
        if (selectedFlight != null) {
            dashboard.showBookingPanel(selectedFlight);
        }
    }
}
