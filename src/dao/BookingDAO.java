package dao;

import models.Booking;
import utils.DatabaseUtil;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class BookingDAO {
    
    public String generateBookingReference() {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        Random random = new Random();
        StringBuilder sb = new StringBuilder(6);
        for (int i = 0; i < 6; i++) {
            sb.append(chars.charAt(random.nextInt(chars.length())));
        }
        return sb.toString();
    }
    
    public int createBooking(Booking booking) {
        String query = "INSERT INTO bookings (user_id, flight_id, passenger_id, booking_reference, " +
                       "seat_number, total_amount, payment_status, booking_status) " +
                       "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setInt(1, booking.getUserId());
            pstmt.setInt(2, booking.getFlightId());
            pstmt.setInt(3, booking.getPassengerId());
            pstmt.setString(4, booking.getBookingReference());
            pstmt.setString(5, booking.getSeatNumber());
            pstmt.setDouble(6, booking.getTotalAmount());
            pstmt.setString(7, booking.getPaymentStatus());
            pstmt.setString(8, booking.getBookingStatus());
            
            int affectedRows = pstmt.executeUpdate();
            if (affectedRows > 0) {
                ResultSet rs = pstmt.getGeneratedKeys();
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }
    
    public List<Booking> getBookingsByUserId(int userId) {
        List<Booking> bookings = new ArrayList<>();
        String query = "SELECT b.*, p.first_name, p.last_name, f.flight_number, " +
                       "f.departure_city, f.arrival_city " +
                       "FROM bookings b " +
                       "JOIN passengers p ON b.passenger_id = p.passenger_id " +
                       "JOIN flights f ON b.flight_id = f.flight_id " +
                       "WHERE b.user_id = ? ORDER BY b.booking_date DESC";
        
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setInt(1, userId);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Booking booking = new Booking();
                booking.setBookingId(rs.getInt("booking_id"));
                booking.setUserId(rs.getInt("user_id"));
                booking.setFlightId(rs.getInt("flight_id"));
                booking.setPassengerId(rs.getInt("passenger_id"));
                booking.setBookingReference(rs.getString("booking_reference"));
                booking.setSeatNumber(rs.getString("seat_number"));
                booking.setBookingDate(rs.getTimestamp("booking_date").toLocalDateTime());
                booking.setTotalAmount(rs.getDouble("total_amount"));
                booking.setPaymentStatus(rs.getString("payment_status"));
                booking.setBookingStatus(rs.getString("booking_status"));
                booking.setPassengerName(rs.getString("first_name") + " " + rs.getString("last_name"));
                booking.setFlightNumber(rs.getString("flight_number"));
                booking.setRoute(rs.getString("departure_city") + " → " + rs.getString("arrival_city"));
                bookings.add(booking);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return bookings;
    }
    
    public boolean cancelBooking(int bookingId) {
        String query = "UPDATE bookings SET booking_status = 'CANCELLED' WHERE booking_id = ?";
        
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setInt(1, bookingId);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
