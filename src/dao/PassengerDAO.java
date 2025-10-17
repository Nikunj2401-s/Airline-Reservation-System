package dao;

import models.Passenger;
import utils.DatabaseUtil;
import java.sql.*;
import java.time.LocalDate;

public class PassengerDAO {
    
    public int addPassenger(Passenger passenger) {
        String query = "INSERT INTO passengers (first_name, last_name, date_of_birth, gender, " +
                       "nationality, passport_number, phone, email) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setString(1, passenger.getFirstName());
            pstmt.setString(2, passenger.getLastName());
            pstmt.setDate(3, Date.valueOf(passenger.getDateOfBirth()));
            pstmt.setString(4, passenger.getGender());
            pstmt.setString(5, passenger.getNationality());
            pstmt.setString(6, passenger.getPassportNumber());
            pstmt.setString(7, passenger.getPhone());
            pstmt.setString(8, passenger.getEmail());
            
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
    
    public Passenger getPassengerById(int passengerId) {
        String query = "SELECT * FROM passengers WHERE passenger_id = ?";
        
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setInt(1, passengerId);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return extractPassengerFromResultSet(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    private Passenger extractPassengerFromResultSet(ResultSet rs) throws SQLException {
        Passenger passenger = new Passenger();
        passenger.setPassengerId(rs.getInt("passenger_id"));
        passenger.setFirstName(rs.getString("first_name"));
        passenger.setLastName(rs.getString("last_name"));
        passenger.setDateOfBirth(rs.getDate("date_of_birth").toLocalDate());
        passenger.setGender(rs.getString("gender"));
        passenger.setNationality(rs.getString("nationality"));
        passenger.setPassportNumber(rs.getString("passport_number"));
        passenger.setPhone(rs.getString("phone"));
        passenger.setEmail(rs.getString("email"));
        return passenger;
    }
}
