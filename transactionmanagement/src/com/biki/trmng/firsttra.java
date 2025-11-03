
package com.biki.trmng;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;


public class firsttra 
{
   
    public static void main(String[] args) 
    {
       Connection con=null;
        try {
            
        Class.forName("com.mysql.cj.jdbc.Driver");

       
        
         con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/gmail", 
            "root",                              
            "wj28@krhpsalu"                      
        );
        //set the auocommit false 
        con.setAutoCommit(false);
        
        Statement st=con.createStatement();
        
         int rowcount1=st.executeUpdate("insert into items values(01,'tshirt',1000)");
         int rowcount2=st.executeUpdate("insert into items values(02,'jeans',1500)");
         int rowcount3=st.executeUpdate("insert into items values(03,'nafkin',100)");
         int rowcount4=st.executeUpdate("insert into items values(04,499,'banian')");
         int rowcount5=st.executeUpdate("insert into items values(05,'top',1200)");
         
         if(rowcount1>0 && rowcount2>0 && rowcount3>0 && rowcount4>0 && rowcount5>0)
         {
             con.commit();
             System.out.println("item added successfully");
         }
         else{
             
             con.rollback();
             System.out.println("failed");
         }
        } 
        catch (Exception e) 
        {
            try 
            {
                con.rollback();
            }
            catch (Exception ee)
            {
               // ee.printStackTrace();
                System.out.println(ee);
            }
            
           // e.printStackTrace();
            System.out.println(e);
        }
    }
}

    

