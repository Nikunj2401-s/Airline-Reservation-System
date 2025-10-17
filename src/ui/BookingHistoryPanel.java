package ui;

import dao.BookingDAO;
import models.Booking;
import models.User;
import utils.DateUtil;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class BookingHistoryPanel extends JPanel {
    private User currentUser;
    private BookingDAO bookingDAO;
    private JTable bookingTable;
    private DefaultTableModel tableModel;
    
    public BookingHistoryPanel(User user) {
        this.currentUser = user;
        this.bookingDAO = new BookingDAO();
        initializeUI();
        loadBookings();
    }
    
    private void initializeUI() {
        setLayout(new BorderLayout(10, 10));
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Title
        JLabel titleLabel = new JLabel("My Bookings");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        add(titleLabel, BorderLayout.NORTH);
        
        // Table
        String[] columns = {"Booking Ref", "Flight", "Route", "Passenger", "Seat", "Date", "Amount (₹)", "Status"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        bookingTable = new JTable(tableModel);
        bookingTable.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        bookingTable.setRowHeight(40);
        bookingTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        bookingTable.getTableHeader().setBackground(new Color(30, 136, 229));
        bookingTable.getTableHeader().setForeground(Color.WHITE);
        bookingTable.setSelectionBackground(new Color(200, 230, 255));
        
        JScrollPane scrollPane = new JScrollPane(bookingTable);
        add(scrollPane, BorderLayout.CENTER);
        
        // Refresh Button
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.setBackground(Color.WHITE);
        
        JButton refreshButton = new JButton("🔄 Refresh");
        refreshButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        refreshButton.setBackground(new Color(30, 136, 229));
        refreshButton.setForeground(Color.WHITE);
        refreshButton.setFocusPainted(false);
        refreshButton.setBorderPainted(false);
        refreshButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        refreshButton.setPreferredSize(new Dimension(120, 35));
        refreshButton.addActionListener(e -> loadBookings());
        buttonPanel.add(refreshButton);
        
        add(buttonPanel, BorderLayout.SOUTH);
    }
    
    private void loadBookings() {
        tableModel.setRowCount(0);
        List<Booking> bookings = bookingDAO.getBookingsByUserId(currentUser.getUserId());
        
        if (bookings.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "You don't have any bookings yet!",
                "No Bookings",
                JOptionPane.INFORMATION_MESSAGE);
        } else {
            for (Booking booking : bookings) {
                Object[] row = {
                    booking.getBookingReference(),
                    booking.getFlightNumber(),
                    booking.getRoute(),
                    booking.getPassengerName(),
                    booking.getSeatNumber(),
                    DateUtil.formatDateTime(booking.getBookingDate()),
                    String.format("%.2f", booking.getTotalAmount()),
                    booking.getBookingStatus()
                };
                tableModel.addRow(row);
            }
        }
    }
}
