package com.bini.bankapp;

//import com.mysql.cj.jdbc.PreparedStatementWrapper;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Scanner;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.Date;

public class bankapp {
            Scanner s;
    public static void main(String[] args) {
        bankapp ba = new bankapp();
        ba.startbankapp();
    }

    void startbankapp() {
        System.out.println("\n---------------------------------");
        System.out.println("1. Add account number");
        System.out.println("2. Fund transfer");
        System.out.println("3. Mini statement");
        System.out.println("4. Exit");
        System.out.println("\nSelect any one option");
        System.out.println("---------------------------------");

        getuserinput(); // call user input method
    }

    void getuserinput() 
    {
        
       s = new Scanner(System.in);
        int useroption = s.nextInt();

        if (useroption == 1) 
        {
            addaccount();
        } 
        else if (useroption == 2)
        {
            fundtransfer();
        } 
        else if (useroption == 3)
        {
            ministatement();
        } 
        else {
            System.out.println("Bank app closed");
            System.exit(0);
        }
    }

    void addaccount() {
       // System.out.println("Add account");
        System.out.println("enter id");
          int id=s.nextInt();
          
        System.out.println("enter name"); 
          String name=s.next();
          
        System.out.println("enter email");
         String email=s.next();
         
        System.out.println("enter phone no");
          int phone_no=s.nextInt();
          
        System.out.println("enter account no");
         int account_no=s.nextInt();
         
          Connection con=null;
         try 
         {
           con= bankconnect.getconnect();
            
            con.setAutoCommit(false);   //temporary stores values 
            
            //---------creating account----------
             
          PreparedStatement ps1 = con.prepareStatement("insert into users values(?,?,?,?,?)");
           ps1.setInt(1,id);
           ps1.setString(2,name);
           ps1.setString(3, email);
           ps1.setInt(4,phone_no);
           ps1.setInt(5,account_no);
             
            int rowcount1= ps1.executeUpdate();
            
            //------------------closed------------------
            
            //----------------deposit money in account-------------
            
                 //here we insert values inside total_amount table see.....
               
               PreparedStatement ps2 = con.prepareStatement("insert into total_amount values(?,?,?)");
                 ps2.setInt(1,id);
                  ps2.setInt(2,account_no);
                   ps2.setInt(3,50000); //bydefault
                   
              int rowcount2= ps2.executeUpdate();
              //----------closed-------------------------------------
              
             if(rowcount1>0 && rowcount2>0)
             {
                 con.commit();   //peremanently stored
                 System.out.println("amount inserted ");
             }   
             else{
                 
                 con.rollback();
                 System.out.println("failed");
             }   
         } 
         catch (Exception e) 
         {
             try {
                 con.rollback();
             } 
             catch (Exception e1) 
             {
                 System.out.println(e1);
             }
             
             System.out.println(e);
         }
         
         
        startbankapp();
    }

    void fundtransfer() {
        
        System.out.println("enter from account no:");
          int from_accno=s.nextInt();
          
        System.out.println("enter to account no:");
          int to_accno=s.nextInt();
          
        System.out.println("enter amount:");  
           int deposit_amount=s.nextInt();   
         
        
                                                         /*
                                                              WE WRITE CODE WHEN WE OPEN THE ACCOUNT
                                                               (USER TABLE)THEN AMOUNT ADD AUTOMATICALLY
                                                                 ON BOTH ACCOUNT IN (TOTAL_AMOUNT)TABLE.
                                                                    so use one more try-catch in addacount 
                                                                   function. 
           */
           //we get the balance from the database:                                              
          int from_bal=0,to_bal=0;
          
          try 
          {
           Connection con= bankconnect.getconnect();
            
            PreparedStatement ps11 = con.prepareStatement("select balance from total_amount where account_no=?");
             ps11.setInt(1, from_accno);
             
              ResultSet rs1=ps11.executeQuery();
             while(rs1.next())
             {
               from_bal=rs1.getInt(1);
             }
             
              PreparedStatement ps22 = con.prepareStatement("select balance from total_amount where account_no=?");
             ps22.setInt(1, to_accno);
             
             ResultSet rs2=ps22.executeQuery();
             while(rs2.next())
             {
               to_bal=rs2.getInt(1);
             }
             
             //lastly substract the values
             int new_from_bal=from_bal-deposit_amount;
             int new_to_bal=to_bal+deposit_amount;
             
               PreparedStatement psy1 = con.prepareStatement("update total_amount set balance=? where account_no=?");
                 psy1.setInt(1,new_from_bal);
                  psy1.setInt(2,from_accno);                  
                  int rowcountt1=psy1.executeUpdate();
                  
                     PreparedStatement psy2 = con.prepareStatement("update total_amount set balance=? where account_no=?");
                   psy2.setInt(1,new_to_bal);
                   psy2.setInt(2,to_accno);                  
                  int rowcountt2=psy2.executeUpdate();   
                  
                  
                     //now provide the ministatement,--------get system current date and time-------------
          
          Date d=new Date();
          SimpleDateFormat sdf1=new SimpleDateFormat("dd/mm/yyyy");
          String date1=sdf1.format(d);
          
           SimpleDateFormat sdf2=new SimpleDateFormat("HH:mm:ss");
           String time1=sdf2.format(d);
           
           //------------------------------------------------------------------------
           // Connection con= bankconnect.getconnect();
            
           PreparedStatement pstt1 = con.prepareStatement("insert into mini_statement values(?,?,?,?,?)");
                 pstt1.setInt(1,from_accno);
                 pstt1.setInt(2,deposit_amount);
                 pstt1.setString(3,"d");
                 pstt1.setString(4,date1);
                 pstt1.setString(5,time1);
               int rowcountt3=pstt1.executeUpdate();
               
               
             PreparedStatement pstt2 = con.prepareStatement("insert into mini_statement values(?,?,?,?,?)");
                 pstt2.setInt(1,to_accno);
                 pstt2.setInt(2,deposit_amount);
                 pstt2.setString(3,"c");
                 pstt2.setString(4,date1);
                 pstt2.setString(5,time1);
               int rowcountt4=pstt2.executeUpdate();
               
               
               if(rowcountt1>0 && rowcountt2>0 && rowcountt3>0 && rowcountt4>0){
                   System.out.println("amount deposit successfully");
               }
               else{
                   System.out.println("transaction failed");
               }
               
                  
                  
          }
          catch (Exception e) 
          {
              System.out.println(e);
          }
          
       
          
        startbankapp();
    }

    void ministatement() {
        System.out.println("Mini statement");
        startbankapp();
    }
}
