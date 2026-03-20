/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author vuvan
 */
import java.util.*;
class checkpoint{
    double x,y;
    public void nhap (Scanner sc){
        this.x=sc.nextDouble();
        this.y=sc.nextDouble();
      
        
    }
    public  static Double solve(checkpoint a, checkpoint b){
        
        return Math.sqrt(Math.pow(a.x-b.x,2)+Math.pow(a.y-b.y,2));
    }
    
}
public class point {
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        while(n-->0){
          
            checkpoint a = new checkpoint();
            checkpoint b = new checkpoint();
            a.nhap(sc);
            b.nhap(sc);
            System.out.printf("%.4f",checkpoint.solve(a,b));
            System.out.println();
            
            
            
        }
    }
    
}
