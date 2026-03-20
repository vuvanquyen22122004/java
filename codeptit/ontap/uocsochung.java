/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author vuvan
 */
import java.util.Scanner;
class solve{
    public long uoc(long a,long b){
        if(a==0 || b==0) return a+b;
        while(b!=0){
            long x = a%b;
            a=b;
            b=x;
        }
        return a;
        
    }
    public long boi(long a,long b){
        return  (a*b)/uoc(a,b);
    }
}
public class uocsochung {
    public static void main(String []args){
    
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    while(n!=0){
        long a = sc.nextLong();
        long b = sc.nextLong();
     solve x= new solve();
        long uoc = x.uoc(a, b);
        long boi = x.boi(a, b);
        System.out.println(boi + " "+ uoc);
        n=n-1;
    
    
}
    
}
}
