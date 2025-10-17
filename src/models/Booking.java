package models;

import java.time.LocalDateTime;

public class Booking {
    private int bookingId;
    private int userId;
    private int flightId;
    private int passengerId;
    private String bookingReference;
    private String seatNumber;
    private LocalDateTime bookingDate;
    private double totalAmount;
    private String paymentStatus;
    private String bookingStatus;
    
    // Additional fields for display
    private String passengerName;
    private String flightNumber;
    private String route;
    
    // Constructor
    public Booking() {}
    
    public Booking(int userId, int flightId, int passengerId, String bookingReference,
                   String seatNumber, double totalAmount, String paymentStatus, String bookingStatus) {
        this.userId = userId;
        this.flightId = flightId;
        this.passengerId = passengerId;
        this.bookingReference = bookingReference;
        this.seatNumber = seatNumber;
        this.totalAmount = totalAmount;
        this.paymentStatus = paymentStatus;
        this.bookingStatus = bookingStatus;
    }
    
    // Getters and Setters
    public int getBookingId() { return bookingId; }
    public void setBookingId(int bookingId) { this.bookingId = bookingId; }
    
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
    
    public int getFlightId() { return flightId; }
    public void setFlightId(int flightId) { this.flightId = flightId; }
    
    public int getPassengerId() { return passengerId; }
    public void setPassengerId(int passengerId) { this.passengerId = passengerId; }
    
    public String getBookingReference() { return bookingReference; }
    public void setBookingReference(String bookingReference) { this.bookingReference = bookingReference; }
    
    public String getSeatNumber() { return seatNumber; }
    public void setSeatNumber(String seatNumber) { this.seatNumber = seatNumber; }
    
    public LocalDateTime getBookingDate() { return bookingDate; }
    public void setBookingDate(LocalDateTime bookingDate) { this.bookingDate = bookingDate; }
    
    public double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(double totalAmount) { this.totalAmount = totalAmount; }
    
    public String getPaymentStatus() { return paymentStatus; }
    public void setPaymentStatus(String paymentStatus) { this.paymentStatus = paymentStatus; }
    
    public String getBookingStatus() { return bookingStatus; }
    public void setBookingStatus(String bookingStatus) { this.bookingStatus = bookingStatus; }
    
    public String getPassengerName() { return passengerName; }
    public void setPassengerName(String passengerName) { this.passengerName = passengerName; }
    
    public String getFlightNumber() { return flightNumber; }
    public void setFlightNumber(String flightNumber) { this.flightNumber = flightNumber; }
    
    public String getRoute() { return route; }
    public void setRoute(String route) { this.route = route; }
}
    