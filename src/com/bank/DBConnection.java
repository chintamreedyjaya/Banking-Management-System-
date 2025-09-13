package com.bank;
import java.sql.Connection;
import java.sql.DriverManager;


public class DBConnection {
	private static final String URL = "jdbc:mysql://localhost:3306/bankdb";
    private static final String USER = "root"; 
    private static final String PASS = "Alekhya@6"; 

    public static Connection getConnection() {
        Connection conn = null;
        try {
            conn = DriverManager.getConnection(URL, USER, PASS);
            System.out.println("Database connected successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return conn;
    }
	
	

}
