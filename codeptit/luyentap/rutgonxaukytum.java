/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author vuvan
 */
import java.util.*;
public class rutgonxaukytum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s= sc.nextLine();
        StringBuilder re= new StringBuilder(s);
        while(1!=0){
            boolean ok=true;
            for(int i=0;i<re.length()-1;i++){
                if(re.charAt(i)==(re.charAt(i+1))){
                    re.delete(i,i+2);
                    ok=false;
                    break;
                    
                }
                
            }
            if(ok==true){
                for(int i=0;i<re.length();i++){
                    System.out.print(re.charAt(i));
                }
                break;
            }
            else if(re.length()==0){
                System.out.print("Empty String");
                break;
            }
            
    }
        sc.close();
    
}
}
