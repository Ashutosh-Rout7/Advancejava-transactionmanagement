/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.biki.datetime;

import java.text.SimpleDateFormat;
import java.util.Date;

/**
 *
 * @author ASUS
 */
public class utildate {
    public static void main(String[] args) {
        
        Date d=new Date();
        
        //
       // System.out.println(d.getDate());
        //System.out.println(d.getTime());
        
        SimpleDateFormat sdf1=new SimpleDateFormat("dd//MM//yyyy");        
           System.out.println(sdf1.format(d));
           
            SimpleDateFormat sdf2=new SimpleDateFormat("HH::mm:ss");        
           System.out.println(sdf2.format(d));
           
           
          long l= System.currentTimeMillis();
          Date dd=new Date(l);
          System.out.println(dd);
          
         
    }
}
