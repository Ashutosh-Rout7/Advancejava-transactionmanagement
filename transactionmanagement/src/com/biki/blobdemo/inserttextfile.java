
package com.biki.blobdemo;

import java.io.FileReader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class inserttextfile
{
    public static void main(String[] args)throws Exception
    {
         Class.forName("com.mysql.cj.jdbc.Driver");

        // Connect to MySQL
        Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/gmail",
                "root",
                "wj28@krhpsalu"
        );
        
        PreparedStatement ps = con.prepareStatement("insert into clobdemo values(?,?)");
        
           ps.setString(1, "ashutosh");
           //--------------------------------------
           
           FileReader fr=new FileReader("e:\\deepak.txt.txt");
           ps.setCharacterStream(2, fr);
           
           int rowcount=ps.executeUpdate();
           
           if(rowcount>0){
               System.out.println("added successfully");
           }
           else{
               System.out.println("failed");
           }
           
        
    }
    
}
