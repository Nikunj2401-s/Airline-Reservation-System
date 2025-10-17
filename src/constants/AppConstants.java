package constants;

public class AppConstants {
    // Database Constants
    public static final String DB_URL = "jdbc:mysql://localhost:3306/airline_reservation";
    public static final String DB_USER = "YOUR_DATABASE_USERNAME";
    public static final String DB_PASSWORD = "YOUR_DATABASE_PASSWORD";
    
    // Application Constants
    public static final String APP_TITLE = "SkyWings Airlines - Reservation System";
    public static final String APP_VERSION = "1.0.0";
    
    // UI Constants
    public static final int WINDOW_WIDTH = 1200;
    public static final int WINDOW_HEIGHT = 700;
    
    // Colors
    public static final String PRIMARY_COLOR = "#1E88E5";
    public static final String SECONDARY_COLOR = "#FFA726";
    public static final String SUCCESS_COLOR = "#66BB6A";
    public static final String ERROR_COLOR = "#EF5350";
    
    // Booking Status
    public static final String BOOKING_CONFIRMED = "CONFIRMED";
    public static final String BOOKING_CANCELLED = "CANCELLED";
    public static final String BOOKING_PENDING = "PENDING";
    
    // Payment Status
    public static final String PAYMENT_COMPLETED = "COMPLETED";
    public static final String PAYMENT_PENDING = "PENDING";
    public static final String PAYMENT_FAILED = "FAILED";
    
    // Flight Status
    public static final String FLIGHT_SCHEDULED = "SCHEDULED";
    public static final String FLIGHT_DELAYED = "DELAYED";
    public static final String FLIGHT_CANCELLED = "CANCELLED";
    
    // Cities
    public static final String[] CITIES = {
        "Mumbai", "Delhi", "Bangalore", "Kolkata", 
        "Chennai", "Hyderabad", "Pune", "Ahmedabad"
    };
}
