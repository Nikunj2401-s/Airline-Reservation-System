package dao;

import models.Flight;
import utils.DatabaseUtil;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class FlightDAO {
    
    public List<Flight> searchFlights(String from, String to, LocalDateTime date) {
        List<Flight> flights = new ArrayList<>();
        String query = "SELECT * FROM flights WHERE departure_city = ? AND arrival_city = ? " +
                       "AND DATE(departure_time) = DATE(?) AND status = 'SCHEDULED' " +
                       "AND available_seats > 0 ORDER BY departure_time";
        
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setString(1, from);
            pstmt.setString(2, to);
            pstmt.setTimestamp(3, Timestamp.valueOf(date));
            
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                flights.add(extractFlightFromResultSet(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return flights;
    }
    
    public Flight getFlightById(int flightId) {
        String query = "SELECT * FROM flights WHERE flight_id = ?";
        
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setInt(1, flightId);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return extractFlightFromResultSet(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    public boolean updateAvailableSeats(int flightId, int newAvailableSeats) {
        String query = "UPDATE flights SET available_seats = ? WHERE flight_id = ?";
        
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setInt(1, newAvailableSeats);
            pstmt.setInt(2, flightId);
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    
    public List<Flight> getAllFlights() {
        List<Flight> flights = new ArrayList<>();
        String query = "SELECT * FROM flights ORDER BY departure_time";
        
        try (Connection conn = DatabaseUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            
            while (rs.next()) {
                flights.add(extractFlightFromResultSet(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return flights;
    }
    
    private Flight extractFlightFromResultSet(ResultSet rs) throws SQLException {
        Flight flight = new Flight();
        flight.setFlightId(rs.getInt("flight_id"));
        flight.setFlightNumber(rs.getString("flight_number"));
        flight.setAirlineName(rs.getString("airline_name"));
        flight.setDepartureCity(rs.getString("departure_city"));
        flight.setArrivalCity(rs.getString("arrival_city"));
        flight.setDepartureTime(rs.getTimestamp("departure_time").toLocalDateTime());
        flight.setArrivalTime(rs.getTimestamp("arrival_time").toLocalDateTime());
        flight.setDuration(rs.getString("duration"));
        flight.setPrice(rs.getDouble("price"));
        flight.setAvailableSeats(rs.getInt("available_seats"));
        flight.setTotalSeats(rs.getInt("total_seats"));
        flight.setAircraftType(rs.getString("aircraft_type"));
        flight.setStatus(rs.getString("status"));
        return flight;
    }
}
