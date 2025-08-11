package com.login;

import java.sql.*;

public class BookingDao {

    private static final String URL = "jdbc:mysql://localhost:3306/Farmer_data";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "Raywadi@2412";
    
    public boolean saveBooking(String farmerName, String phone, String location, 
                              String cropType, String problemType, String description) {
        
        
        
        String sql = "INSERT INTO bookings (farmer_name, phone, location, crop_type, problem_type, description, booking_date) VALUES (?, ?, ?, ?, ?, ?, NOW())";
        
        Connection con = null;
        PreparedStatement st = null;
        
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            
            st = con.prepareStatement(sql);
            st.setString(1, farmerName);
            st.setString(2, phone);
            st.setString(3, location);
            st.setString(4, cropType);
            st.setString(5, problemType);
            st.setString(6, description);
            
            int result = st.executeUpdate();
            System.out.println("Booking saved successfully for farmer: " + farmerName);
            return result > 0;
            
        } catch (Exception e) {
            System.out.println("Error saving booking: " + e.getMessage());
            e.printStackTrace();
            return false;
        } finally {
            try {
                if (st != null) st.close();
                if (con != null) con.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
    
    private void createTableIfNotExists() {
        String createTableSQL = "CREATE TABLE IF NOT EXISTS bookings (" +
                               "id INT PRIMARY KEY AUTO_INCREMENT, " +
                               "farmer_name VARCHAR(100) NOT NULL, " +
                               "phone VARCHAR(15) NOT NULL, " +
                               "location VARCHAR(200) NOT NULL, " +
                               "crop_type VARCHAR(50) NOT NULL, " +
                               "problem_type VARCHAR(50) NOT NULL, " +
                               "description TEXT NOT NULL, " +
                               "booking_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP" +
                               ")";
        
        Connection con = null;
        PreparedStatement st = null;
        
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            st = con.prepareStatement(createTableSQL);
            st.executeUpdate();
            System.out.println("Bookings table checked/created successfully");
            
        } catch (Exception e) {
            System.out.println("Error creating bookings table: " + e.getMessage());
        } finally {
            try {
                if (st != null) st.close();
                if (con != null) con.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
