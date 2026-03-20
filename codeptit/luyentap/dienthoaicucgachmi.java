/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author vuvan
 */
import java.util.*;
public class dienthoaicucgachmi {
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        Map<String,Integer>mp=new HashMap<>();
        int t = sc.nextInt();
        sc.nextLine();
        while(t-->0){
            String []s = sc.nextLine().trim().toLowerCase().split("\\s+");
           
            String re = s[s.length-1];
            for(int i=0;i<s.length-1;i++){
                re+=s[i].charAt(0);
            }
            mp.put(re,mp.getOrDefault(re,0)+1);
            if(mp.get(re)!=1){
                System.out.println(re+mp.get(re)+"@ptit.edu.vn");
            }
            else{
                System.out.println(re+"@ptit.edu.vn");
            }
            
            
            
            
        }
    
}
}
