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
    public void solve1(long a[]){
        
         a[0]=0;
         a[1]=1;
        for(int i=2;i<=92;i++){
            a[i]=a[i-2]+a[i-1];
        }
           
        }
}
public class NewClass {
    public static void main(String []args){
        
    
    
    long a[]= new long[93];
     solve x = new solve();
        x.solve1(a);
        Scanner sc = new Scanner(System.in);
    int t = sc.nextInt();
    while(t!=0){
        long n;
        n = sc.nextLong();
        
       
        int ok=0;
        for(int i=0;i<=92;i++){
            if(a[i]==n){
                System.out.println("YES");
                ok=1;
                break;
            }
        
    }
        if(ok==0) System.out.println("NO");
        t=t-1;
    
}
    
    
    
    
}
}
