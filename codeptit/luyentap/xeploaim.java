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
class xeploai implements Comparable<xeploai>{
    private String ten,ma;
    private double diemlt,diemth,diemthi;
    public xeploai(String ma,String ten,double diemlt,double diemth,double diemthi){
        this.ten=ten;this.diemlt=diemlt;this.diemth=diemth;this.diemthi=diemthi;
        this.ma=ma;
    }
    public double tongket(){
        return diemlt*0.25+diemth*0.35+diemthi*0.4;
    }
    public String hoctap(){
        double x = tongket();
        if(x>=8) return "GIOI";
        else if(x>=6.5) return "KHA";
        else if (x>5) return "TRUNG BINH";
        else{
            return "KEM";
        }
        
    }
    @Override
    public int compareTo(xeploai o) {
        return Double.compare(o.tongket(),this.tongket());
    }
    public void show(){
        System.out.printf("%s %s %.2f %s%n",ma,ten,tongket(),hoctap());
    }
    
}
public class xeploaim {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("BANGDIEM.in"));
        int t= sc.nextInt();
        sc.nextLine();
        ArrayList<xeploai>a= new ArrayList<>();
        for(int i=0;i<t;i++){
            String ma = String.format("SV%02d",i+1);
            String hoten="";
            String []ten=sc.nextLine().trim().toLowerCase().split("\\s+");
            for(int j=0;j<ten.length;j++){
                hoten+=ten[j].substring(0,1).toUpperCase()+ten[j].substring(1)+" ";
            }
            double diemlt= Double.parseDouble(sc.nextLine().trim());
            double diemth= Double.parseDouble(sc.nextLine().trim());
            double diemthi= Double.parseDouble(sc.nextLine().trim());
            a.add(new xeploai(ma,hoten,diemlt,diemth,diemthi));
        }
        Collections.sort(a);
        for(xeploai x:a){
            x.show();
        }
    }
    
}
