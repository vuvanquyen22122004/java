/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author vuvan
 */
import java.util.*;

public class chuanhoahoten2 {
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();
        while(n!=0){
            String s = sc.nextLine();
            String[] a = s.trim().toLowerCase().split("\\s+");
            if(a.length!=0&&!a[0].isEmpty()){
            
            String words = a[0].toUpperCase();
            
            for(int i=1;i<a.length;i++){
                String xau = a[i];
                char c = Character.toUpperCase(xau.charAt(0));
                
                a[i]= c + a[i].substring(1);
                
                
                
                
            }
            for(int i=1;i<a.length;i++){
                if(i==a.length-1) System.out.print(a[i]+","+" ");
                else System.out.print(a[i]+" ");
            }
            System.out.print(words);
            System.out.println();
            
            
            
            
        }
            else System.out.println();
            n=n-1;
    }
    
}
}
