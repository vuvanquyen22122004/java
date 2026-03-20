/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author vuvan
 */

import java.util.HashMap;

public class dmm {
    public static void main(String[] args) {
        HashMap<String, Integer> ages = new HashMap<>();

        ages.put("Alice", 25);
        ages.put("Bob", 30);
        ages.put("Charlie", 28);
        ages.put("Alice", 26);  // Cập nhật giá trị cho key "Alice"

       for(String s : ages.keySet()){
           System.out.print("ten cua toi la "+s+": "+ages.get(s));
           System.out.println();
       }
    }
}
