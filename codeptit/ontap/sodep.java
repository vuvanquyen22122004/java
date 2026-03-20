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
    public int solve(String a){
        
        StringBuilder b = new StringBuilder(a);
        b.reverse();
       
        if(a.equals(b.toString())) return 1;
        return 0;
        
        
    }
    public int solve1(String a){
        for(int i=0;i<a.length();i++){
            int digit = a.charAt(i)-'0';
            if(digit%2!=0) return 0;
            
        }
        return 1;
    }
}
public class sodep {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();
        
        test v = new test(); // <-- Tạo đối tượng 1 lần ở đây
        
        while (n > 0) {
            String s = sc.nextLine();
            // Không cần tạo lại đối tượng ở đây nữa
            if (v.solve(s) == 1 && v.solve1(s) == 1) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
            n--;
        }
    }
}