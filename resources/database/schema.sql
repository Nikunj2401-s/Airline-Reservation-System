CREATE DATABASE IF NOT EXISTS airline_reservation;
USE airline_reservation;

-- Users Table
CREATE TABLE users (
    user_id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    phone VARCHAR(15),
    full_name VARCHAR(100),
    is_admin BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Flights Table
CREATE TABLE flights (
    flight_id INT PRIMARY KEY AUTO_INCREMENT,
    flight_number VARCHAR(10) UNIQUE NOT NULL,
    airline_name VARCHAR(50) NOT NULL,
    departure_city VARCHAR(50) NOT NULL,
    arrival_city VARCHAR(50) NOT NULL,
    departure_time DATETIME NOT NULL,
    arrival_time DATETIME NOT NULL,
    duration VARCHAR(20),
    price DECIMAL(10, 2) NOT NULL,
    available_seats INT NOT NULL,
    total_seats INT NOT NULL,
    aircraft_type VARCHAR(50),
    status VARCHAR(20) DEFAULT 'SCHEDULED'
);

-- Passengers Table
CREATE TABLE passengers (
    passenger_id INT PRIMARY KEY AUTO_INCREMENT,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    date_of_birth DATE NOT NULL,
    gender VARCHAR(10),
    nationality VARCHAR(50),
    passport_number VARCHAR(20),
    phone VARCHAR(15),
    email VARCHAR(100)
);

-- Bookings Table
CREATE TABLE bookings (
    booking_id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT,
    flight_id INT,
    passenger_id INT,
    booking_reference VARCHAR(10) UNIQUE NOT NULL,
    seat_number VARCHAR(5),
    booking_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    total_amount DECIMAL(10, 2) NOT NULL,
    payment_status VARCHAR(20) DEFAULT 'PENDING',
    booking_status VARCHAR(20) DEFAULT 'CONFIRMED',
    FOREIGN KEY (user_id) REFERENCES users(user_id),
    FOREIGN KEY (flight_id) REFERENCES flights(flight_id),
    FOREIGN KEY (passenger_id) REFERENCES passengers(passenger_id)
);

-- Insert Sample Flights
INSERT INTO flights (flight_number, airline_name, departure_city, arrival_city, departure_time, arrival_time, duration, price, available_seats, total_seats, aircraft_type) VALUES
-- Mumbai Routes
('AI101', 'Air India', 'Mumbai', 'Delhi', '2025-10-15 06:00:00', '2025-10-15 08:15:00', '2h 15m', 4500.00, 180, 180, 'Boeing 737'),
('6E201', 'IndiGo', 'Mumbai', 'Delhi', '2025-10-15 09:30:00', '2025-10-15 11:45:00', '2h 15m', 3800.00, 186, 186, 'Airbus A320'),
('SG301', 'SpiceJet', 'Mumbai', 'Delhi', '2025-10-15 14:00:00', '2025-10-15 16:20:00', '2h 20m', 3500.00, 189, 189, 'Boeing 737 MAX'),
('AI102', 'Air India', 'Mumbai', 'Delhi', '2025-10-15 18:45:00', '2025-10-15 21:00:00', '2h 15m', 4200.00, 180, 180, 'Boeing 737'),
('UK401', 'Vistara', 'Mumbai', 'Delhi', '2025-10-15 22:30:00', '2025-10-16 00:45:00', '2h 15m', 5200.00, 164, 164, 'Airbus A320neo'),

('AI103', 'Air India', 'Mumbai', 'Bangalore', '2025-10-15 07:00:00', '2025-10-15 08:40:00', '1h 40m', 3200.00, 180, 180, 'Boeing 737'),
('6E202', 'IndiGo', 'Mumbai', 'Bangalore', '2025-10-15 10:15:00', '2025-10-15 11:55:00', '1h 40m', 2900.00, 186, 186, 'Airbus A320'),
('SG302', 'SpiceJet', 'Mumbai', 'Bangalore', '2025-10-15 13:30:00', '2025-10-15 15:10:00', '1h 40m', 2700.00, 189, 189, 'Boeing 737'),
('UK402', 'Vistara', 'Mumbai', 'Bangalore', '2025-10-15 16:45:00', '2025-10-15 18:25:00', '1h 40m', 3800.00, 164, 164, 'Airbus A320neo'),
('AI104', 'Air India', 'Mumbai', 'Bangalore', '2025-10-15 20:00:00', '2025-10-15 21:40:00', '1h 40m', 3000.00, 180, 180, 'Boeing 737'),

-- Delhi Routes
('AI201', 'Air India', 'Delhi', 'Mumbai', '2025-10-15 06:30:00', '2025-10-15 08:45:00', '2h 15m', 4500.00, 180, 180, 'Boeing 737'),
('6E301', 'IndiGo', 'Delhi', 'Mumbai', '2025-10-15 11:00:00', '2025-10-15 13:15:00', '2h 15m', 3800.00, 186, 186, 'Airbus A320'),
('SG401', 'SpiceJet', 'Delhi', 'Mumbai', '2025-10-15 15:30:00', '2025-10-15 17:50:00', '2h 20m', 3500.00, 189, 189, 'Boeing 737 MAX'),
('UK501', 'Vistara', 'Delhi', 'Mumbai', '2025-10-15 19:00:00', '2025-10-15 21:15:00', '2h 15m', 5200.00, 164, 164, 'Airbus A320neo'),
('AI202', 'Air India', 'Delhi', 'Mumbai', '2025-10-15 23:00:00', '2025-10-16 01:15:00', '2h 15m', 4200.00, 180, 180, 'Boeing 737'),

('AI203', 'Air India', 'Delhi', 'Kolkata', '2025-10-15 07:15:00', '2025-10-15 09:30:00', '2h 15m', 4000.00, 180, 180, 'Boeing 737'),
('6E302', 'IndiGo', 'Delhi', 'Kolkata', '2025-10-15 12:00:00', '2025-10-15 14:15:00', '2h 15m', 3500.00, 186, 186, 'Airbus A320'),
('SG402', 'SpiceJet', 'Delhi', 'Kolkata', '2025-10-15 16:30:00', '2025-10-15 18:45:00', '2h 15m', 3300.00, 189, 189, 'Boeing 737'),
('UK502', 'Vistara', 'Delhi', 'Kolkata', '2025-10-15 20:00:00', '2025-10-15 22:15:00', '2h 15m', 4500.00, 164, 164, 'Airbus A320neo'),
('AI204', 'Air India', 'Delhi', 'Kolkata', '2025-10-15 23:45:00', '2025-10-16 02:00:00', '2h 15m', 3800.00, 180, 180, 'Boeing 737'),

-- Bangalore Routes
('AI301', 'Air India', 'Bangalore', 'Mumbai', '2025-10-15 06:45:00', '2025-10-15 08:25:00', '1h 40m', 3200.00, 180, 180, 'Boeing 737'),
('6E401', 'IndiGo', 'Bangalore', 'Mumbai', '2025-10-15 11:30:00', '2025-10-15 13:10:00', '1h 40m', 2900.00, 186, 186, 'Airbus A320'),
('SG501', 'SpiceJet', 'Bangalore', 'Mumbai', '2025-10-15 15:00:00', '2025-10-15 16:40:00', '1h 40m', 2700.00, 189, 189, 'Boeing 737'),
('UK601', 'Vistara', 'Bangalore', 'Mumbai', '2025-10-15 18:15:00', '2025-10-15 19:55:00', '1h 40m', 3800.00, 164, 164, 'Airbus A320neo'),
('AI302', 'Air India', 'Bangalore', 'Mumbai', '2025-10-15 21:30:00', '2025-10-15 23:10:00', '1h 40m', 3000.00, 180, 180, 'Boeing 737'),

('AI303', 'Air India', 'Bangalore', 'Delhi', '2025-10-15 07:30:00', '2025-10-15 10:00:00', '2h 30m', 4800.00, 180, 180, 'Boeing 737'),
('6E402', 'IndiGo', 'Bangalore', 'Delhi', '2025-10-15 12:15:00', '2025-10-15 14:45:00', '2h 30m', 4200.00, 186, 186, 'Airbus A320'),
('SG502', 'SpiceJet', 'Bangalore', 'Delhi', '2025-10-15 16:00:00', '2025-10-15 18:30:00', '2h 30m', 3900.00, 189, 189, 'Boeing 737 MAX'),
('UK602', 'Vistara', 'Bangalore', 'Delhi', '2025-10-15 19:30:00', '2025-10-15 22:00:00', '2h 30m', 5500.00, 164, 164, 'Airbus A320neo'),
('AI304', 'Air India', 'Bangalore', 'Delhi', '2025-10-15 22:45:00', '2025-10-16 01:15:00', '2h 30m', 4500.00, 180, 180, 'Boeing 737'),

-- Kolkata Routes
('AI401', 'Air India', 'Kolkata', 'Delhi', '2025-10-15 06:00:00', '2025-10-15 08:15:00', '2h 15m', 4000.00, 180, 180, 'Boeing 737'),
('6E501', 'IndiGo', 'Kolkata', 'Delhi', '2025-10-15 10:30:00', '2025-10-15 12:45:00', '2h 15m', 3500.00, 186, 186, 'Airbus A320'),
('SG601', 'SpiceJet', 'Kolkata', 'Delhi', '2025-10-15 14:45:00', '2025-10-15 17:00:00', '2h 15m', 3300.00, 189, 189, 'Boeing 737'),
('UK701', 'Vistara', 'Kolkata', 'Delhi', '2025-10-15 18:00:00', '2025-10-15 20:15:00', '2h 15m', 4500.00, 164, 164, 'Airbus A320neo'),
('AI402', 'Air India', 'Kolkata', 'Delhi', '2025-10-15 22:00:00', '2025-10-16 00:15:00', '2h 15m', 3800.00, 180, 180, 'Boeing 737'),

('AI403', 'Air India', 'Kolkata', 'Bangalore', '2025-10-15 07:00:00', '2025-10-15 09:40:00', '2h 40m', 4500.00, 180, 180, 'Boeing 737'),
('6E502', 'IndiGo', 'Kolkata', 'Bangalore', '2025-10-15 11:45:00', '2025-10-15 14:25:00', '2h 40m', 3900.00, 186, 186, 'Airbus A320'),
('SG602', 'SpiceJet', 'Kolkata', 'Bangalore', '2025-10-15 15:30:00', '2025-10-15 18:10:00', '2h 40m', 3600.00, 189, 189, 'Boeing 737'),
('UK702', 'Vistara', 'Kolkata', 'Bangalore', '2025-10-15 19:00:00', '2025-10-15 21:40:00', '2h 40m', 4800.00, 164, 164, 'Airbus A320neo'),
('AI404', 'Air India', 'Kolkata', 'Bangalore', '2025-10-15 22:30:00', '2025-10-16 01:10:00', '2h 40m', 4200.00, 180, 180, 'Boeing 737'),

-- Chennai Routes
('AI501', 'Air India', 'Chennai', 'Mumbai', '2025-10-15 06:30:00', '2025-10-15 08:30:00', '2h 00m', 3800.00, 180, 180, 'Boeing 737'),
('6E601', 'IndiGo', 'Chennai', 'Mumbai', '2025-10-15 11:00:00', '2025-10-15 13:00:00', '2h 00m', 3200.00, 186, 186, 'Airbus A320'),
('SG701', 'SpiceJet', 'Chennai', 'Mumbai', '2025-10-15 15:15:00', '2025-10-15 17:15:00', '2h 00m', 3000.00, 189, 189, 'Boeing 737'),
('UK801', 'Vistara', 'Chennai', 'Mumbai', '2025-10-15 18:45:00', '2025-10-15 20:45:00', '2h 00m', 4200.00, 164, 164, 'Airbus A320neo'),
('AI502', 'Air India', 'Chennai', 'Mumbai', '2025-10-15 21:30:00', '2025-10-15 23:30:00', '2h 00m', 3500.00, 180, 180, 'Boeing 737'),

('AI503', 'Air India', 'Chennai', 'Delhi', '2025-10-15 07:00:00', '2025-10-15 09:45:00', '2h 45m', 5000.00, 180, 180, 'Boeing 737'),
('6E602', 'IndiGo', 'Chennai', 'Delhi', '2025-10-15 12:00:00', '2025-10-15 14:45:00', '2h 45m', 4400.00, 186, 186, 'Airbus A320'),
('SG702', 'SpiceJet', 'Chennai', 'Delhi', '2025-10-15 16:30:00', '2025-10-15 19:15:00', '2h 45m', 4100.00, 189, 189, 'Boeing 737 MAX'),
('UK802', 'Vistara', 'Chennai', 'Delhi', '2025-10-15 20:00:00', '2025-10-15 22:45:00', '2h 45m', 5800.00, 164, 164, 'Airbus A320neo'),
('AI504', 'Air India', 'Chennai', 'Delhi', '2025-10-15 23:15:00', '2025-10-16 02:00:00', '2h 45m', 4700.00, 180, 180, 'Boeing 737');

-- Insert default admin user (password: admin123)
INSERT INTO users (username, password, email, full_name, is_admin) 
VALUES ('admin', 'admin123', 'admin@airline.com', 'System Administrator', TRUE);
