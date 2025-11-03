package com.biki.datetime;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Timestamp;
import java.sql.Time;
import java.sql.Date;

public class dbtimedemo {
    public static void main(String[] args) throws Exception {
        
        // Get current date/time
        java.util.Date d = new java.util.Date();

        // Convert to SQL types
        Date dd = new Date(d.getTime());
       // System.out.println("SQL Date: " + dd);

        Time tt = new Time(d.getTime());
        //System.out.println("SQL Time: " + tt);

        Timestamp ts = new Timestamp(d.getTime());
        //System.out.println("SQL Timestamp: " + ts);

        // Load MySQL driver
        Class.forName("com.mysql.cj.jdbc.Driver");

        // Connect to MySQL
        Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/gmail",
                "root",
                "wj28@krhpsalu"
        );

        // Prepare insert
        PreparedStatement ps = con.prepareStatement("INSERT INTO demo VALUES (?, ?, ?, ?)");
        ps.setString(1, "deepak");
        ps.setDate(2, dd);
        ps.setTime(3, tt);
        ps.setTimestamp(4, ts);

        // Execute update
        int rowcount = ps.executeUpdate();

        if (rowcount > 0) {
            System.out.println("Values inserted.");
        } else {
            System.out.println("Insert failed.");
        }

        // Close connection
        ps.close();
        con.close();
    }
}
