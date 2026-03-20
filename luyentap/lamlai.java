/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author vuvan
 */

import java.util.HashMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.*;

public class lamlai {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashMap<String,Integer> mp = new HashMap<>();
        int t = sc.nextInt();
        sc.nextLine();
        while(t-->0){
            String []s = sc.nextLine().toLowerCase().split("\\s+");
            String ten=s[s.length-1];
            for(int i=0;i<s.length-1;i++){
                ten+=s[i].substring(0,1);
            }
            mp.put(ten,mp.getOrDefault(ten,0)+1);
            for(String x:mp.keySet()){
                if (mp.get(x)!=1&&x.equals(ten)==true){
                    System.out.print(x+mp.get(x)+"@ptit.edu.vn");     
                    break;
                }
                else if(x.equals(ten)==true){
                    System.out.println(x+"@ptit.edu.vn");
                    break;
                }
                
        }
}
}
}

