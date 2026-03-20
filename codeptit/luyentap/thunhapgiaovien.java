/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author vuvan
 */
import java.util.*;
public class thunhapgiaovien {
    static long luong(String ma){
        String s = ma.substring(0,2);
        if(s.equals("HT")){
            return 2000000;
        }
        else if(s.equals("HP")){
            return 900000;
        }
        else{
            return 500000;
        }
    
}
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        String ma = sc.nextLine();
        String ten=sc.nextLine();
        long tien = sc.nextLong();
        long tong = tien*Integer.parseInt(ma.substring(2))+luong(ma);
        System.out.print(ma+" "+ten+" "+Integer.parseInt(ma.substring(2))+" "+luong(ma)+" "+tong);
        
    }
    
}
