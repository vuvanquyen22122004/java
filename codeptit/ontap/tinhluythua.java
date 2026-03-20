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
    static final long mod = 1000000007;
    public long solve1(long a,long b){
        long ans =1;
        a = a %mod;
       
        while(b>0){
            if(b%2==1){
                b= b-1;
                ans = ((ans%mod) * a)%mod;
                
            }
            else{
                b=b/2;
                 a= (a* a)%mod;
            }
        }
        return ans%(mod);
    }
}



public class tinhluythua {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        long a;
        long b;
        while(true){
         a = sc.nextLong();
         b = sc.nextLong();
        if(a==0 && b==0) break ;
        solve x = new solve();
        System.out.println(x.solve1(a, b));
        
}
        sc.close();
}
}
