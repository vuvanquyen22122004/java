/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author vuvan
 */
import java.util.*;
public class chuanxauhoten {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        while(t-->0){
            String s = sc.nextLine().toLowerCase();
            String []xau= s.trim().split("[\\s]+");
            for(String x:xau){
                System.out.print(Character.toUpperCase(x.charAt(0)));
                for(int i=1;i<x.length();i++){
                    System.out.print(x.charAt(i));
            }
                System.out.print(" ");
                
            }
            System.out.println();
            
          
        }
    }
    
}
