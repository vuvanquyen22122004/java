/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *2
 * 
 * @author vuvan
 */
import java.math.BigInteger;
import java.util.*;
public class hieusonguyenlonmm {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        
        while(t-->0){
        BigInteger a = new BigInteger(sc.next());
        BigInteger b = new BigInteger(sc.next());
        int maxi= Math.max(a.toString().length(),b.toString().length());
        String hieu = a.subtract(b).abs().toString();
        StringBuilder re = new StringBuilder(hieu);
        while(re.length()<maxi){
            re.insert(0,'0');
        }
        System.out.println(re);
        
        
        
        
    }
        sc.close();
}
    
}
