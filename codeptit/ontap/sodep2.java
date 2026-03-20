/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author vuvan
 */
import java.util.*;
class test{
    public int solve(String s){
        if(s.isEmpty()) return 0;
        StringBuilder xau = new StringBuilder(s);
        xau.reverse();
        if(s.equals(xau.toString())) return 1;
        return 0;
    }
    public int solve2(String s){
        if(s.length()==0) return 0;
        long sum =0;
        for(int i=0;i<s.length();i++){
            sum+=s.charAt(i)-'0';
        }
        
            if(sum%10==0&&s.charAt(s.length()-1)-'0'==8&&s.charAt(0)-'0'==8) return 1;
        
        
        return 0;
        
        
    }
}
    
public class sodep2 {
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        
        sc.nextLine();
        while(n>0){
            String s = sc.nextLine();
            test obj = new test();
            if(obj.solve(s)==1&&obj.solve2(s)==1) System.out.println("YES");
            else System.out.println("NO");
            n--;
            
        }
        
    }
    
}
