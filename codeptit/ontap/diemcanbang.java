/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author vuvan
 */
import java.util.Scanner;
public class diemcanbang {
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t!=0){
            
            int n;
            n = sc.nextInt();
            int a[]= new int[100001];
            int ans[]= new int[100001];
            int sum=0;
            int ok=0;
            for(int i=1;i<=n;i++){
                a[i]=sc.nextInt();
                ans[i]= ans[i-1]+a[i];
                sum+=a[i];
            }
            for(int i=1;i<=n;i++){
                if(ans[i]==sum-ans[i]-a[i+1]){
                    System.out.println(i+1);
                    ok=1;
                    break;
                }
            }
            if(ok==0) System.out.println("-1");
            t-=1;
        }
    }
}
            
            
            
                
            
    

