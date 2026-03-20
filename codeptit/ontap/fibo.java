/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.Scanner;
/**
 *
 * @author vuvan
 */
class solve{
    long a[]= new long[93];
   
    public void result(long s){
        int ok=0;
         
        a[0]=0;
        a[1]=1;
        
       
        for(int i=2;i<=92;i++){
            a[i]=a[i-2]+a[i-1];
        
            
        }
        for(int i=0;i<=92;i++){
             if(a[i]==s){
                 System.out.println("YES");
                ok=1;
                break;
                
            }
        }
        if(ok==0){
            System.out.println("NO");
        }
        
        
    }
}
public class fibo {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
         solve obj = new solve();
        while(n!=0){
            long x = sc.nextLong();
            
           
            obj.result(x);
            n=n-1;
            
        }
    
    
}
}
