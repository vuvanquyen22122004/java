/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author vuvan
 */
import java.util.*;
class hinhchunhat{
    private int dai,rong;
    private String mau;
    public hinhchunhat(int dai,int rong,String mau){
        if(dai>0&&rong >0){
            this.dai=dai;
            this.rong=rong;
    }
        this.mau=mau;
    }
   
    public int getdai(){
        return this.dai;
    }
    public int getrong(){
        return this.rong;
    }
    public String getmau(){
        return this.mau;
    }
}
public class khiabaolophinhchunhat {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       int d = sc.nextInt();
       int r = sc.nextInt();
        if(d<=0||r<=0){
           System.out.print("INVALID");
           
       }
        else{
            
        
       
       String f= sc.next();
       hinhchunhat a = new hinhchunhat(d,r,f);
       String mausac =a.getmau();
       String re = mausac.substring(0,1).toUpperCase();
       for(int i=1;i<mausac.length();i++){
           re+=Character.toLowerCase(mausac.charAt(i));
       }
      
      
       System.out.printf("%d %d %s",(a.getdai()+a.getrong())*2,a.getdai()*a.getrong(),re);
          
       
    
    
}
    }
}
