/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author vuvan
 */
import java.util.*;
class phanso{
    private long tu;
    private long mau;
    phanso(Scanner sc){
        this.tu=sc.nextLong();
        this.mau=sc.nextLong();
        
    }
    public long gettu(){
        return tu;
    }
    public long getmau(){
        return mau;
    }
    long solve(long tu,long mau){
        if(tu==0||mau==0) return tu+mau;
        while(mau!=0){
            long q = tu%mau;
            tu=mau;
            mau=q;
        }
        return tu;
    }
}
public class phansom {
    public static void main(String []args){
        Scanner sc= new Scanner(System.in);
        phanso x = new phanso(sc);
        long z=x.gettu();
        long t = x.getmau();
        long result=x.solve(z,t);
        z/=result;
        t/=result;
        System.out.print(z+"/"+t);
        sc.close();
        
        
        
        
    }
    
    
}
