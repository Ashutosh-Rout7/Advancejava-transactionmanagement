/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.hey.batchupdate;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

/**
 *
 * @author ASUS
 */
public class batchdem2
{
    public static void main(String[] args) throws Exception
    {
         Class.forName("com.mysql.cj.jdbc.Driver");
        
         
        Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/gmail", 
            "root",                              
            "wj28@krhpsalu"                      
        );
         PreparedStatement ps = con.prepareStatement("insert into items values(?,?,?)");
           ps.setInt(1,101);
           ps.setString(2,"jeans");
           ps.setInt(3,399);
           ps.addBatch();
           
           ps.setInt(1,102);
           ps.setString(2,"pant");
           ps.setInt(3,300);
           ps.addBatch();
           
                ps.setInt(1,103);
           ps.setString(2,"lehenga");
           ps.setInt(3,999);
           ps.addBatch();
           
                ps.setInt(1,104);
           ps.setString(2,"top");
           ps.setInt(3,599);
           ps.addBatch();
           
           
            int[]rowcount= ps.executeBatch();
      
      for(int i:rowcount)
      {
          System.out.println(i+"row manipulated");
      } 
    }
    
    
}
