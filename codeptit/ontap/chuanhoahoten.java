/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author vuvan
 */
import java.util.*;

public class chuanhoahoten {
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();
        while(n>0){
            String s = sc.nextLine();
          
            String []a = s.strip().split("\\s+");
            for(int i=0;i<a.length;i++){
                
                String word = a[i];
                
                char f = Character.toUpperCase(word.charAt(0));
                String xau = word.substring(1).toLowerCase();
                a[i]= f + xau;
            
            }
            for(int i=0;i<a.length;i++){
                System.out.print(a[i]+" ");
            }
            System.out.println();
            n--;
        
        
        
        
                
    }
        }
}
    

