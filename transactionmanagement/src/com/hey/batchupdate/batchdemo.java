
package com.hey.batchupdate;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;


public class batchdemo
{
    
    public static void main(String[] args) throws Exception
    {
        Class.forName("com.mysql.cj.jdbc.Driver");
        
         
        Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/gmail", 
            "root",                              
            "wj28@krhpsalu"                      
        );
        
        //create statement object
        Statement st=con.createStatement();
        
        st.addBatch("insert into items values(101,'jeans',399)");
        st.addBatch("insert into items values(102,'shirt',499)");
        st.addBatch("insert into items values(103,'top',359)");
        st.addBatch("insert into items values(104,'sandal',699)");
        st.addBatch("insert into items values(105,'lower',300)");
        
      int[]rowcount= st.executeBatch();
      
      for(int i:rowcount)
      {
          System.out.println(i+"row manipulated");
      } 
      
      con.close();
    }
}
