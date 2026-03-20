/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author vuvan
 */
import java.util.*;
class xettuyen implements Comparable<xettuyen>{
    private String ten,ma;
    private double toan,ly,hoa,tongdiem;
    public xettuyen(String ma,String ten,double toan,double ly,double hoa){
        this.ten=ten;this.ma=ma;this.toan=toan;this.ly=ly;this.hoa=hoa;
        this.tongdiem=toan*2+ly+hoa;
    }
    public double uutien(){
        String c = this.ma.substring(0,3);
        if(c.equals("KV1")) return 0.5;
        else if(c.equals("KV2")) return 1.0;
        return 2.5;
    }
    public String thongbao(){
        double diem= this.tongdiem+uutien();
        if(diem>=24) return "TRUNG TUYEN";
        return "TRUOT";
    }
    

    @Override
    public int compareTo(xettuyen other) {
        double diem1=other.tongdiem+other.uutien();
        double diem2=this.tongdiem+this.uutien();
        if(diem1!=diem2) return Double.compare(diem1,diem2);
        return this.ma.compareTo(other.ma);
    }
    public String chuanhoa(double x){
        if(x==(int)x) return String.format("%d",(int)x);
        return String.format("%.1f",x);
    }
        
    
    public void show(){
        
        System.out.printf("%s %s %s %s %s %n",ma,ten,chuanhoa(uutien()),chuanhoa(this.tongdiem+uutien()),thongbao());
    }
    
}

public class sapxepketquatuyensinh {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<xettuyen>a=new ArrayList<>();
        int t = sc.nextInt();
        sc.nextLine();
        while(t-->0){
            String ma = sc.nextLine().trim();
            String ten= sc.nextLine().trim();
            double toan=Double.parseDouble(sc.nextLine().trim());
            double ly=Double.parseDouble(sc.nextLine().trim());
            double hoa=Double.parseDouble(sc.nextLine().trim());
            a.add(new xettuyen(ma,ten,toan,ly,hoa));
            
        }
        Collections.sort(a);
        for(xettuyen x:a){
            x.show();
        }
    }
}
