/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author vuvan
 */
package tools;

import java.util.*;

public class phantichthausonguyento {
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int ans=0;
        while(n-->0){
            int x = sc.nextInt();
            int cnt=0;
            ans++;
            
            System.out.print("Test "+ans+": ");
            for(int i =2 ;i<x;i++){
                while(x%i==0&&x!=0){
                    cnt++;
                    x/=i;
                }
                if(cnt!=0){
                    System.out.print(i+"("+cnt+") ");
                    cnt=0;
                    
                }
            }
            if(x!=1) System.out.print(x+"(1)");
            System.out.print("\n");
            
            
        }
        
    }
    
}
