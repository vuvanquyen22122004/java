/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author vuvan
 */
import java.util.Scanner;
public class dspxepchon {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int a[]= new int[101];
        for(int i=0;i<n;i++){
            a[i]= sc.nextInt();
        }
        int cnt=0;
        for(int i=0;i<n-1;i++){
            int ans=i;
        
            for(int j = i+1;j<n;j++){
                if( a[j]<a[ans]){
                    ans = j;
                    
                }
                
                
            }
            int x = a[i];
            a[i]= a[ans];
            a[ans]=x;
            cnt +=1;
            System.out.print("Buoc " + cnt + ": ");
            
        
            for(int h=0;h<n;h++){
                if(h!=n-1)
                System.out.print(a[h]+" ");
                else System.out.print(a[h]);
                
            }
            System.out.println();
                
            }
        }
    
}
