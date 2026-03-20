/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author vuvan
 */
import java.util.*; 
import java.util.HashMap;
public class chan {
    public static void main(String []args){
        float x = 2.333f;
        String s ="vu van quyen";
        HashMap<String,Integer> v = new HashMap<>();
        v.put("vu van quyen",10);
        v.put("vu the duyet",8);
         for(String h : v.keySet()){
             System.out.println(h+" "+v.get(h));
         }
    }
    
}
