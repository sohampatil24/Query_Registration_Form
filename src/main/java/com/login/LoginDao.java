package com.login;

import java.sql.*;

public class LoginDao {

    private static final String SQL = "SELECT * FROM login WHERE uname = ? AND pass = ?";
    private static final String URL = "jdbc:mysql://localhost:3306/Farmer_data";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "Raywadi@2412";
    

    public boolean check(String uname, String pass) {
//        System.out.println("Inside LoginDao.check()");
        System.out.println("Username: " + uname);
        System.out.println("Password: " + pass);
//        System.out.println("Database URL: " + URL);

        Connection con = null;
        PreparedStatement st = null;
        ResultSet rs = null;

        try {
            
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("JDBC driver loaded successfully.");
            
            
            con = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            System.out.println("Database connection established.");
            
           
            st = con.prepareStatement(SQL);
            st.setString(1, uname);
            st.setString(2, pass);

            rs = st.executeQuery();
            boolean result = rs.next();
            System.out.println("Query executed. Result found: " + result);
            
            if (result) {
                System.out.println("User found in database!");
            } else {
                System.out.println("User NOT found in database!");
            }
            
            return result;

        } catch (ClassNotFoundException e) {
            System.out.println("JDBC driver not found!");
            e.printStackTrace();
            return false;
        } catch (SQLException e) {
            System.out.println("Database error occurred!");
            e.printStackTrace();
            return false;
        } finally {
         
            try {
                if (rs != null) 
                	rs.close();
                if (st != null)
                	st.close();
                if (con != null)
                	con.close();
                
                System.out.println("Database resources closed.");
            } catch (SQLException e) {
                System.out.println("Error closing database resources!");
                e.printStackTrace();
            }
        }
        
        
    }

}
