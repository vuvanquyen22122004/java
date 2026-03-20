/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author vuvan
 */
import java.util.*;
class khachhang{
    private String ma,ten,gt,ns,diachi;
    public khachhang(String ma ,String ten,String gt,String ns,String diachi){
        this.ma=ma;this.ten=ten;this.gt=gt;this.ns=ns;this.diachi=diachi;
    }

    public String getMa() {
        return ma;
    }

    public String getTen() {
        return ten;
    }

    public String getGt() {
        return gt;
    }

    public String getNs() {
        return ns;
    }

    public String getDiachi() {
        return diachi;
    }
    
}
class mathang{
    private String mamh,tenmh,dvi;
    private long mua,ban;
    public mathang(String mamh ,String tenmh,String dvi,long mua ,long ban){
        this.mamh=mamh;this.tenmh=tenmh;this.dvi=dvi;this.mua=mua;this.ban=ban;
    }

    public String getMamh() {
        return mamh;
    }

    public String getTenmh() {
        return tenmh;
    }

    public String getDvi() {
        return dvi;
    }

    public long getMua() {
        return mua;
    }

    public long getBan() {
        return ban;
    }
    
}
class quanly{
    private String mhd,tenkh,diachi,tenmh,dvi,gt;
    long mua,ban,thanhtien,soluong;
    public quanly(khachhang a,mathang b, long soluong,String mhd){
        this.tenkh=a.getTen();this.mhd=mhd;this.diachi=a.getDiachi();this.tenmh=b.getTenmh();this.dvi=b.getDvi();this.mua=b.getMua();
        this.ban=b.getBan();
        this.soluong=soluong;
         
        
    }
    public void show(){
        System.out.println(this.mhd+" "+this.tenkh+" "+diachi+" "+tenmh+" "+dvi +" "+mua+" "+ban+" "+soluong+" "+soluong*ban);
    }
}

public class qunalybanhang {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int t = Integer.parseInt(sc.nextLine().trim());
        ArrayList<quanly>a= new ArrayList<>();
        Map<String,khachhang> mp = new HashMap<>();
        Map<String,mathang>mp1=new HashMap<>();
        for(int i=0;i<t;i++){
            String ma = String.format("KH%03d",i+1);
            String ten = sc.nextLine();
            String gt=sc.nextLine();
            String ngaysinh=sc.nextLine();
            String diachi=sc.nextLine();
            mp.put(ma,new khachhang(ma,ten,gt,ngaysinh,diachi));
        }
        int n = Integer.parseInt(sc.nextLine().trim());
        for(int i=0;i<n;i++){
            String mamh=String.format("MH%03d",i+1);
            String tenmh=sc.nextLine();
            String dvi=sc.nextLine();
            long mua= Long.parseLong(sc.nextLine());
            long ban= Long.parseLong(sc.nextLine());
            mp1.put(mamh,new mathang(mamh,tenmh,dvi,mua,ban));
        }
        int q = Integer.parseInt(sc.nextLine().trim());
        for(int i=0;i<q;i++){
            String mahd = String.format("HD%03d",i+1);
            String [] se = sc.nextLine().trim().split("\\s+");
            long soluong = Long.parseLong(se[2]);
            if(mp.get(se[0])!=null && mp1.get(se[1])!=null)
            a.add(new quanly(mp.get(se[0]),mp1.get(se[1]),soluong,mahd));
        }
        for(quanly y:a){
            y.show();
        }
    }
}
