/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package input;

/**
 *
 * @author vuvan
 */
import java.util.*;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.Duration;
import java.io.File;
import java.io.FileNotFoundException;
public class txt {

    public static void main(String args[]) {
       try{
           File x = new File("data.txt");
           Scanner sc = new Scanner(x);
           while(sc.hasNextLine()){
               String data=sc.nextLine();
               System.out.println(data);
           }
           
       }catch(FileNotFoundException e){
           System.out.println("Khong tim thay file");
           e.printStackTrace();
           
       }
}
}
