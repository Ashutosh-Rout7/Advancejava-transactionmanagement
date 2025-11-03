
package com.biki.trmng;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement ;
import java.sql.Savepoint;
public class savepointdemo
{
    public static void main(String[] args)throws Exception
    {
          Class.forName("com.mysql.cj.jdbc.Driver");
        
        Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/gmail", 
            "root",                              
            "wj28@krhpsalu"                      
        );
        
        con.setAutoCommit(false);
        
        Statement st=con.createStatement();
        st.executeUpdate("insert into items values(101,'jeans',299)");
        st.executeUpdate("insert into items values(102,'top',399)");
        
        Savepoint sp=con.setSavepoint();
        st.executeUpdate("insert into items values(103,'lower',499)");
        st.executeUpdate("insert into items values(104,'tshirt',599)");
        st.executeUpdate("insert into items values(105,'banian',199)");
        
       con.rollback(sp);
        
        
        con.commit();
        
    }
    
}
