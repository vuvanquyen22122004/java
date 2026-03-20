/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author vuvan
 */
import java.util.*;
import java.io.File;
import java.io.FileNotFoundException;
public class tinhtong {
    public static void main(String[] args) throws FileNotFoundException {
        ArrayList<Integer> a = new ArrayList<>();

        a.add(1);
        a.add(5);
        a.add(3);
        a.add(2);
        Collections.sort(a,Comparator.reverseOrder());
        for(Integer x:a){
            System.out.println(x);
        }
         
    
}
}
