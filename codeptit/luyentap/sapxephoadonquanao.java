/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author vuvan
 */
import java.util.*;
class hoadon{
    private String ten;
    private long gia1,gia2;
    public hoadon(String ten,long gia1,long gia2){
        this.ten=ten;
        this.gia1=gia1;
        this.gia2=gia2;
        
    }

    public String getTen() {
        return ten;
    }

    public long getGia1() {
        return gia1;
    }

    public long getGia2() {
        return gia2;
    }
}
class danhsach implements Comparable<danhsach>{
    private String ten,mahoadon;
    private long gia1,gia2,soluong;
    public danhsach(hoadon s,String mahoadon,long soluong){
        this.ten=s.getTen();this.mahoadon=mahoadon;this.gia1=s.getGia1();this.gia2=s.getGia2();this.soluong=soluong;
    }
    public long tinhtien(){
        String c = this.mahoadon.substring(2,3);
        if(c.equals("1")) return soluong*gia1;
        return soluong*gia2;
        
    }
    public long giamgia(){
        if(soluong>=150){
            return (long)(tinhtien()*0.5);    
        }
        else if(soluong >=100){
            return (long)(tinhtien()*0.3);
        }
        else if(soluong>=50){
            return (long)(tinhtien()*0.15);
        }
        return 0;
    }
    public long tientra(){
        return tinhtien()-giamgia();
    }
    

    @Override
    public int compareTo(danhsach other) {
        return Long.compare(other.tientra(),this.tientra());
    }
    public void show(){
        System.out.println(mahoadon+" "+ten+" "+giamgia()+" "+tientra());
    }
    
}

public class sapxephoadonquanao {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        ArrayList<danhsach>a=new ArrayList<>();
        int t = sc.nextInt();
        sc.nextLine();
        Map<String,hoadon>mp=new HashMap<>();
        
        while(t-->0){
            String maloai=sc.nextLine().trim();
            String ten = sc.nextLine().trim();
            long gia1= Long.parseLong(sc.nextLine().trim());
            long gia2=Long.parseLong(sc.nextLine().trim());
            mp.put(maloai,new hoadon(ten,gia1,gia2));
        }
        int n = sc.nextInt();
        sc.nextLine();
        for(int i=0;i<n;i++){
            String []mahoa=sc.nextLine().trim().split("\\s+");
            String mahoadon=String.format("%s-%03d",mahoa[0],i+1);
            long sluong=Long.parseLong(mahoa[1]);
            hoadon sp = mp.get(mahoa[0].substring(0,2));
            if(sp!=null){
            a.add(new danhsach(sp,mahoadon,sluong));
        }
        }
        Collections.sort(a);
        for(danhsach x:a){
            x.show();
        }
        
    }
    
}
