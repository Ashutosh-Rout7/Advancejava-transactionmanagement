package com.biki.inject;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class login {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter email id:");
        String email1 = sc.nextLine();

        System.out.println("Enter password:");
        String pass = sc.nextLine();

        Class.forName("com.mysql.cj.jdbc.Driver");

        Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/gmail",
                "root",
                "wj28@krhpsalu"
        );

        String query = "SELECT name FROM login WHERE email = ? AND password = ?";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setString(1, email1);
        ps.setString(2, pass);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            System.out.println("Hi " + rs.getString("name"));
        } else {
            System.out.println("Email and password did not match.");
        }

        // Close resources
        rs.close();
        ps.close();
        con.close();
        sc.close();
    }
}
