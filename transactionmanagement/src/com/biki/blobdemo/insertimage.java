/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.biki.blobdemo;

import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

/**
 *
 * @author ASUS
 */
public class insertimage 
{
    public static void main(String[] args) throws Exception
    {
         Class.forName("com.mysql.cj.jdbc.Driver");

        // Connect to MySQL
        Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/gmail",
                "root",
                "wj28@krhpsalu"
        );
        
        PreparedStatement ps = con.prepareStatement("INSERT INTO blobdemo VALUES (?, ?)");
        ps.setString(1, "deepak");
        //--------------------------------------
           FileInputStream fis=new FileInputStream("e:\\bini bini.png");
           ps.setBinaryStream( 2,fis );
           
           int rowcount=ps.executeUpdate();
           
           if(rowcount>0){
               System.out.println("image iserted ");
           
           }
           else{
               System.out.println("failed");
           }

        
    }
    
}
