/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author vuvan
 */
import java.util.*;
public class diemcanbang {
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        int t= sc.nextInt();
        while(t-->0){
            int n = sc.nextInt();
            int []a= new int[1001];
            int []b= new int[1001];
            int sum=0;
            for(int i=0;i<n;i++){
                a[i]=sc.nextInt();
                sum=sum+a[i];
                b[i]=sum;
                
            }
            int ok=0;
            for(int i=1;i<n-1;i++){
                if(b[i-1]==sum-b[i]){
                    System.out.println(i+1);
                    ok=1;
                    break;
                }
            }
            if(ok==0){
                System.out.println("-1");
            }
            
        }
    }
    
}
