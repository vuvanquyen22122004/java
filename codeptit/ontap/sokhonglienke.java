
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author vuvan
 */
class solve{
    public int solve1(long a){
        long sum = 0;
        long x = 0;
        
        while(a!=0){
            if(a<10){
                
                if(Math.abs(a - x)!=2) return 0;
                sum+=a;
                break;
                
            }
             x = a % 10;
           sum = sum + x;
            if(Math.abs((a/10)%10 - x)!=2) return 0;
            a = a/10;
            
            
        }
        
       
        
         
        if(sum%10==0) return 1;
        return 0;
    }
}
public class sokhonglienke {
public static void main(String [] args){


    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    while(n!=0){
        long a = sc.nextLong();
        solve x = new solve();
        if (x.solve1(a)==1) System.out.println("YES");
        else System.out.println("NO");
    n = n-1;
        
    
}
}
}
