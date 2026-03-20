/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author vuvan
 */
import java.util.*;
public class songuyento {
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
            Long x = sc.nextLong();
            int ok=0;
            for(int i=2;i<=Math.sqrt(x);i++){
                if(x%i==0){
                    System.out.println("NO");
                    ok=1;
                    break;
                }
            }
            if(ok==0){
                System.out.println("YES");
            }
            
        }
    }
    
}
