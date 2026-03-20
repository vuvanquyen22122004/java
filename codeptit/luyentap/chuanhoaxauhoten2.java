/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author vuvan
 */
import java.util.*;
public class chuanhoaxauhoten2 {
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        while(t-->0){
            String s= sc.nextLine();
            String [] xau = s.toLowerCase().trim().split("[\\s]+");
            String ho = xau[0].toUpperCase();
            for(int i =1 ;i<xau.length;i++){
               if(i!=xau.length-1){
               System.out.print(Character.toUpperCase(xau[i].charAt(0))+xau[i].substring(1)+" ");
            }
               else{
                   System.out.print(Character.toUpperCase(xau[i].charAt(0))+xau[i].substring(1)+", "); 
               }
        }
        System.out.print(ho);
        System.out.println();
       
    }
    
}
}
