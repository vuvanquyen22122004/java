/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author vuvan
 */
import java.util.*;
public class diachiemailon {
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        HashMap<String,Integer>map= new HashMap<>();
        while(t-->0){
            
            String s = sc.nextLine().toLowerCase();
            String []xau = s.trim().split("[\\s]+");
            String email= xau[xau.length-1];
            for (int i=0;i<xau.length-1;i++){
                email=email+xau[i].charAt(0);
            }
            if(map.containsKey(email)==false){
                map.put(email,1);
                System.out.println(email+"@ptit.edu.vn");
            }
            else{
                int cnt = map.get(email);
                cnt++;
                Integer x = cnt;
                map.put(email,x);
                System.out.println(email+map.get(email)+"@ptit.edu.vn");
                
            }
           
        
    }
    }
    
    
}
