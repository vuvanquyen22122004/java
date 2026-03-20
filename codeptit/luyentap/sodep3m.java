/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author vuvan
 */
import java.util.*;
public class sodep3m {
    static boolean nguyento(int n){
        if(n==0||n==1) return false;
        for(int i=2;i<=Math.sqrt(n);i++){
            if(n%i==0) return false;
        }
        return true;
    }
    
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        while(t-->0){
            String s = sc.nextLine();
            String re = new StringBuilder(s).reverse().toString();
            boolean ok=true;
            for(int i=0;i<re.length();i++){
                if(nguyento(re.charAt(i)-'0')==false){
                    ok = false;
                   break;
                }  
            }
            if(s.equals(re)&&ok==true){
                System.out.printf("YES%n");
            }
            else{
                System.out.printf("NO%n");
            }
            
            
            
        
            
            
        }
        sc.close();
        
    }
    
    
}
