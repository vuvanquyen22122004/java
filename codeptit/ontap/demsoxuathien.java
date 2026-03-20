/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author vuvan
 */
import java.util.Scanner;
public class demsoxuathien {
    public static void main(String []args){
        
   
    Scanner sc = new Scanner(System.in);
    int t = sc.nextInt();
    
    while(t!=0){
        int n = sc.nextInt();
        long a[]= new long[100001];
      
    for(int i=0;i<n;i++){
        a[i]= sc.nextLong();
   }
    int l=0,r=n-1;
    int ok=0;
    while(l<=r){
        if(a[l]!=a[r]){
            ok=1;
            break;
        }
        l++;
        r--;
    }
    if(ok==0) System.out.println("YES");
    else System.out.println("NO");
    t=t-1;
    
    
}
}
}
