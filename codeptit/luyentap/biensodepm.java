/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author vuvan
 */
import java.util.*;
public class biensodepm {
    static int checktang(String s){
        for(int i=0;i<s.length()-1;i++){
            if(s.charAt(i)-'0'>=s.charAt(i+1)-'0'){
                return 0;
            }
        }
        return 1;
    }
    static int checkbang(String s){
        for(int i=0;i<s.length()-1;i++){
            if(s.charAt(i)!=s.charAt(i+1)){
                return 0;
            }
        }
        return 1;
    }
    static int checkba(String s){
        for(int i=0;i<2;i++){
            if(s.charAt(i)!=s.charAt(i+1)){
                return 0;
                
            }
        }
        if(s.charAt(3)!=s.charAt(s.length()-1)){
            return 0;
        }
        return 1;
    }
    static int checklocphat(String s){
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)!='8'&&s.charAt(i)!='6'){
                return 0;
            }
        }
        return 1;
    }
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        int t=sc.nextInt();
        
        while(t-->0){
            String s = sc.next().substring(5);
            String []b= s.split("\\.");
            String a=b[0]+b[1];
            if(checktang(a)==1||checkbang(a)==1||checkba(a)==1||checklocphat(a)==1){
                System.out.println("YES");
            }
            else{
                System.out.println("NO");
            }
            
            
            
        }
    }
    
}