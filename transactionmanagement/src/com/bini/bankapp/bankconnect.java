/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bini.bankapp;

import java.sql.Connection;
import java.sql.DriverManager;

/**
 *
 * @author ASUS
 */
public class bankconnect {
    static Connection con=null;
    static
    {
       
        try 
        {
              Class.forName("com.mysql.cj.jdbc.Driver");        
          con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/bankapp", 
            "root",                              
            "wj28@krhpsalu"                      
        );
            
        }
         catch (Exception e) 
        {
            System.out.println(e);
        }
        
    } 
    
    //create a method which return the connection con,and we use on different operations
     static Connection  getconnect()
    {
      return con;
    }      
}
