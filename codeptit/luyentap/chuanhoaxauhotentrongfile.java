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
public class chuanhoaxauhotentrongfile {
    public static void main(String[] args){
        try{
        Scanner sc = new Scanner(new File("DATA.in"));
        while(sc.hasNextLine()){
        String[]s = sc.nextLine().trim().toLowerCase().split("\\s+");
        
        for(int i=0;i<s.length;i++){
            if(s[i].equals("END".toLowerCase())){
                return;
            }
            System.out.print(Character.toUpperCase(s[i].charAt(0))+s[i].substring(1)+" ");
        }
            System.out.println("");
       
        }       
        }catch(FileNotFoundException e){
            e.printStackTrace();
        }   
}
}
