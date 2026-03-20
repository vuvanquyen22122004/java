/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author vuvan
 */

import java.math.BigInteger;
import java.util.Scanner;
import java.util.*;

public class NewClass {
    public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
        Map<Character,Integer> mp=new HashMap<>();
        String[] st= {"ABCabc", "DEFdef", "GHIghi", "JKLjkl",
                "MNOmno", "PQRSpqrs", "TUVtuv", "WXYZwxyz"};
        for(int i=0;i<st.length;i++){
            for (char c:st[i].toCharArray()){
                mp.put(c,i+2);
            }
        }
        int t=sc.nextInt();
        sc.nextLine();
        while(t-->0){
            String s=sc.nextLine();
            StringBuilder num = new StringBuilder();
            for(int i=0;i<s.length();i++){
                if(mp.containsKey(s.charAt(i))){
                    num.append(mp.get(s.charAt(i)));
                }
            }
            String str = num.toString();
            String rev = num.reverse().toString();
            if (str.equals(rev)) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
}
}

