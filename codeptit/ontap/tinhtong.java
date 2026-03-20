/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author vuvan
 */
import java.util.Scanner;
public class tinhtong {
    public static void main(String []args){
        
    
    Scanner sc = new Scanner(System.in);
    final long mod = 1000000007;
    int t = sc.nextInt();
    while(t!=0){
        int n = sc.nextInt();
        long sum = ((n%mod)*(n+1))/2;
        System.out.println(sum);
        t=t-1;
    }
    
}
    
}
