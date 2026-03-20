/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author vuvan
 */
import java.util.*;
class danhsach implements Comparable<danhsach>{
    private String ma,ten,gt,ns,diachi,masothue,ngayky;
    private long ngay,thang,nam;
    public danhsach(String ma,String ten,String gt,String ns,String diachi,String masothue,String ngayky,long ngay,long thang,long nam){
        this.ten=ten;this.gt=gt;this.ns=ns;this.diachi=diachi;this.masothue=masothue;this.ngayky=ngayky;
        this.ma=ma;
        this.ngay=ngay;this.thang=thang;this.nam=nam;
    }
    
    
    
    @Override
    public int compareTo(danhsach other) {
        if(this.nam!= other.nam){
            return Long.compare(this.nam,other.nam);
            
        }
        else if(this.thang!=other.thang){
            return Long.compare(this.thang,other.thang);
            
        }
        return Long.compare(this.ngay,other.ngay);
    }
    public void show(){
        System.out.println(ma+" "+ten+" "+gt+" "+ns+" "+diachi+" "+masothue+" "+ngayky);
    }
    }
    
    

public class sapxepdanhsachdoituongsinhvien {
    public static void main(String[] args) {
        ArrayList<danhsach>a=new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
       for(int i=0;i<t;i++){
            String ma =String.format("%05d",i+1);
            String ten=sc.nextLine().trim();
            String gt=sc.nextLine().trim();
            String ns = sc.nextLine().trim();
            String []nsi=ns.split("[/]+");
            String diachi=sc.nextLine().trim();
            String masothue=sc.nextLine().trim();
            String ngayky=sc.nextLine().trim();
            long ngay= Long.parseLong(nsi[0]);
            long thang= Long.parseLong(nsi[1]);
            long nam= Long.parseLong(nsi[2]);
            a.add(new danhsach(ma,ten,gt,ns,diachi,masothue,ngayky,ngay,thang,nam));
           
        }
       Collections.sort(a);
       for(danhsach x:a){
           x.show();
       }
    }
}
    

