/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author vuvan
 */
import java.util.*;
public class inmatranm {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
            int n = sc.nextInt();
            int [][]a = new int [n][n];
            for(int i=0;i<n;i++){
                for(int j=0;j<n;j++){
                    a[i][j]=sc.nextInt();
                }
            }
            int cnt =0;
            while(cnt<n){
                if(cnt ==0||cnt%2==0){
                    
                        for(int j=0;j<n;j++){
                            System.out.print(a[cnt][j]+" ");
                        }
                    
                    cnt+=1;
                }
                else{
                    
                        for(int j=n-1;j>=0;j--){
                            System.out.print(a[cnt][j]+" ");
                        }
                    cnt+=1;
                    
                }
        }
            System.out.println();
    }
        sc.close();
    
}
}
