/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author vuvan
 */
import java.math.BigInteger;
import java.util.*;
public class boisochungnhonhatlai {
    static BigInteger boisochungnhonhat(BigInteger a,BigInteger b){
        if(b.equals(BigInteger.ZERO))return a;
        else{
            return boisochungnhonhat(b,a.mod(b));
        }
    }
    public static void main(String[]args){
    Scanner sc = new Scanner(System.in);
    int t = sc.nextInt();
    while(t-->0){
        BigInteger a= new BigInteger(sc.next());
        BigInteger b = new BigInteger(sc.next());
        System.out.println(a.multiply(b).divide(boisochungnhonhatlai.boisochungnhonhat(a,b)));
        sc.close();
        
    
    
}
    }
    
}
