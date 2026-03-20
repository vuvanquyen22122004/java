/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author vuvan
 */
import java.util.*;
public class bai1 {
   static int tienthuong(int ngay,int luong){
       if(ngay>=25){
           return luong/5;
           
       }
       else if(ngay>=22&&ngay<=25){
           return luong/10;
       }
       return 0;
   }
 static int phucap(String s){
      if(s.compareTo("GD")==0){
          return 250000;
          
      }
      else if(s.compareTo("PGD")==0){
          return 200000;
      }
      else if(s.compareTo("TP")==0){
          return 180000;
      }
      
      return 150000;
  }
   
   
    
  
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        
        int luong= sc.nextInt();
        int ngay = sc.nextInt();
        sc.nextLine();
        String chuc = sc.nextLine();
        System.out.printf("NV01 %s",s);
        System.out.printf(" %d %d %d %d",ngay*luong,bai1.tienthuong(ngay,ngay*luong),bai1.phucap(chuc),ngay*luong+tienthuong(ngay,ngay*luong)+phucap(chuc));
    }
    
    
}
