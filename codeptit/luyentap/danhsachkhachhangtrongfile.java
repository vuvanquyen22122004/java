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
class khachhang implements Comparable<khachhang>{
    private String ten,diachi,ma,ns,gt;
    long ngay,thang,nam;
    public khachhang(String ten,String diachi,String gt,String ma,String ns){
        this.ten=ten;this.diachi=diachi;this.ma=ma;this.ns=ns;this.gt=gt;
        this.ngay=Long.parseLong(ns.substring(0,2));
        this.thang=Long.parseLong(ns.substring(3,5));
        this.nam=Long.parseLong(ns.substring(6));
    }
     
    @Override
    public int compareTo(khachhang other) {
        if(other.nam!=this.nam) return Long.compare(other.nam,this.nam);
        else if(other.thang!=this.thang) return Long.compare(other.thang,this.thang);
        return Long.compare(other.ngay,this.ngay);
    }
    public void show(){
        System.out.printf("%s %s %s %s %s %n",ma,ten,gt,diachi,ns);
    }
    
}
public class danhsachkhachhangtrongfile {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("KHACHHANG.in"));
        ArrayList<khachhang>a= new ArrayList<>();
        int t = sc.nextInt();
        sc.nextLine();
        for(int i=0;i<t;i++){
            String ma = String.format("KH%03d",i+1);
            String hoten="";
            String []ten = sc.nextLine().trim().toLowerCase().split("\\s+");
            for(int j=0;j<ten.length;j++){
                hoten+=ten[j].substring(0,1).toUpperCase()+ten[j].substring(1)+" ";
            }
            String gt=sc.nextLine();
            String ngaysinh=sc.nextLine();
            String diachi=sc.nextLine();
            StringBuilder ns = new StringBuilder(ngaysinh);
            if(ns.charAt(1)=='/') ns.insert(0,'0');
            if(ns.charAt(4)=='/') ns.insert(3,'0');
            a.add(new khachhang(hoten.trim(),diachi,gt,ma,ns.toString().trim()));
                    
        }
        Collections.sort(a);
        Collections.reverse(a);
        for(khachhang x:a){
            x.show();
        }
    }
}
