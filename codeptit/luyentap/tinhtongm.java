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

public class tinhtongm {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("DATA.in"));
       
        ArrayList<String>a=new ArrayList<>();
        while(sc.hasNext()){
            String s = sc.next();
            try{
                int x = Integer.parseInt(s);
                
                
                
            }catch(NumberFormatException e){
                a.add(s);
                
            }
            
            
        }
     a.sort((s1,s2)->s1.compareTo(s2));
       for(String y:a){
           System.out.print(y+" ");
       }
        
    }
    
}
