/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author vuvan
 */
package nyagami;

import java.util.Scanner;

public class songuyento{
    
    public static void main(String[] arg){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for(int i=1; i<=t; i++){
            int n = sc.nextInt();
            System.out.printf("Test %d: ",i);
            int can = (int) Math.sqrt((double)n);
            for(int j=2; j<=can; j++){
                int cnt=0;
                while(n%j==0){
                    n/=j;
                    cnt++;
                }
                if(cnt>0){
                    System.out.printf("%d(%d) ", j, cnt);
                }
            }
            if(n>1) System.out.printf("%d(1)", n);
            System.out.println("");
        }
        sc.close();
    }
}