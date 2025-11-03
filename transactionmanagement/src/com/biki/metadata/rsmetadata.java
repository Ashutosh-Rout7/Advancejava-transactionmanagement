
package com.biki.metadata;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;

public class rsmetadata
{
    public static void main(String[] args) throws Exception
    {
         Class.forName("com.mysql.cj.jdbc.Driver");

        Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/gmail",
                "root",
                "wj28@krhpsalu"
        );

         PreparedStatement ps = con.prepareStatement("select * from register");
         
         ResultSet rs = ps.executeQuery();
        ResultSetMetaData md = rs.getMetaData();
        
       int count= md.getColumnCount();
       
       
        System.out.println(count);
        
        for(int i=1;i<=count;i++){
            System.out.println(md.getColumnName(i));
            System.out.println(md.getColumnTypeName(i));
        }
      }
    }
    

