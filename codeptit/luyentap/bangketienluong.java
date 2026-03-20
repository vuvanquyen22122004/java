/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author vuvan
 */
import java.util.*;
class bangke{
    private String ma,ten,chucvu;
    private long ngaycong,luongngay,luongthang;
    public bangke(String ten,String ma,String chucvu,long ngaycong,long luongngay){
        this.ten=ten;this.ma=ma;this.chucvu=chucvu;this.ngaycong=ngaycong;this.luongngay=luongngay;
        this.luongthang=luongngay*ngaycong;
    }
    public long phucap(){
        if(chucvu.equals("GD")) return 250000;
        else if(chucvu.equals("PGD")) return 200000;
        else if(chucvu.equals("TP")) return 180000;
         return 150000;
    }
    public long thuong(){
        if(ngaycong>=25) return (long)Math.round((luongthang*20+50)/100);
        else if(ngaycong>=22) return (long)Math.round((luongthang*10+50)/100);
        return 0;
    }
    public long tongtien(){
        return luongthang+thuong()+phucap();
    }
    public void show(){
        System.out.printf("%s %s %d %d %d %d %n",ma,ten,luongthang,thuong(),phucap(),tongtien());
    }
    
}
public class bangketienluong {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        ArrayList<bangke>a=new ArrayList<>();
        int t = sc.nextInt();
        sc.nextLine();
        for(int i=0;i<t;i++){
            String ma = String.format("NV%02d",i+1);
            String ten= sc.nextLine();
            long luongngay=Long.parseLong(sc.nextLine().trim());
            long ngaycong=Long.parseLong(sc.nextLine());
            String chucvu=sc.nextLine();
            a.add(new bangke(ten,ma,chucvu,ngaycong,luongngay));
        }
        long tongtienluong=0;
        for(bangke x:a){
            x.show();
            tongtienluong+=x.tongtien();
        }
        System.out.printf("Tong chi phi tien luong: %d",tongtienluong);
    }
}
