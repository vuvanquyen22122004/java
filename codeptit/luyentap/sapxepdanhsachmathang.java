/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author vuvan
 */
import java.util.*;
class mathang implements Comparable<mathang>{
    private String ten,nhom;
    private double mua,ban;
    private long ma;
    public mathang(String ten,String nhom,long ma,double mua ,double ban){
        this.ten=ten;this.nhom=nhom;this.ma=ma;this.ban=ban;this.mua=mua;
    }
    
    public double loinhuan(){
        return ban-mua;
    }
    @Override
    public int compareTo(mathang other) {
        return Double.compare(other.loinhuan(),this.loinhuan());
    }
    public void show(){
        System.out.printf("%d %s %s %.2f %n",ma,ten,nhom,loinhuan());
    }
    
}
public class sapxepdanhsachmathang {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        ArrayList<mathang>a=new ArrayList<>();
        int t = sc.nextInt();
        sc.nextLine();
        for(int i=0;i<t;i++){
            long ma = i+1;
            String tenmathang=sc.nextLine().trim();
            String nhomhang=sc.nextLine().trim();
            double mua= Double.parseDouble(sc.nextLine().trim());
            double ban=Double.parseDouble(sc.nextLine().trim());
            a.add(new mathang(tenmathang,nhomhang,ma,mua,ban));
            
        }
        Collections.sort(a);
        for(mathang x:a){
            x.show();
        }
    }
    
}
