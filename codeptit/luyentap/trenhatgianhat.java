/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author vuvan
 */
import java.util.*;
class tregia implements Comparable<tregia>{
    String ten;
    private long ngaym,thang,nam;
    public tregia(String ten,long ngay1,long thang,long nam){
        this.ten=ten;
        this.ngaym=ngay1;
        this.thang=thang;
        this.nam=nam;
    }
    @Override
    public int compareTo(tregia other) {
        if(this.nam!= other.nam){
            return Long.compare(this.nam,other.nam);
            
        }
        else if(this.thang!=other.thang){
            return Long.compare(this.thang,other.thang);
            
        }
        return Long.compare(this.ngaym,other.ngaym);
    }
   
}
public class trenhatgianhat {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t= sc.nextInt();
        int x=t-1;
        sc.nextLine();
        ArrayList<tregia>a=new ArrayList<>();
        while(t-->0){
            String []s = sc.nextLine().trim().split("\\s+");
            String ten = s[0];
            String ns=s[1];
            String []ngay=s[1].split("[/]+");
            long ngaym=(long) Double.parseDouble(ngay[0]);
            long thang=(long) Double.parseDouble(ngay[1]);
            long nam=(long) Double.parseDouble(ngay[2]);
            a.add(new tregia(ten,ngaym,thang,nam));
            
        }
        Collections.sort(a);
        System.out.println(a.get(x).ten);
        System.out.println(a.get(0).ten);
      
       
    }
    
}
