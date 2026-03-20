/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author vuvan
 */
import java.util.*;
class tiendien{
    private String ma,loai;
    private long heso,cu,moi,sodien,thanhtien;
    public tiendien(String loai,String ma,long cu,long moi){
    this.ma=ma;this.cu=cu;this.moi=moi;
        this.sodien=moi-cu;
        this.loai=loai;
    }
    public long hesom(){
        if(loai.equals("KD")) return 3;
        else if(loai.equals("NN")) return 5;
        else if(loai.equals("TT")) return 4;
        return 2;
    }
    public long phutroi(){
        long thanhtien=hesom()*550*sodien;
       if(sodien<50) return 0;
       else if(sodien<=100) return (long) Math.round((thanhtien * 35 + 50) / 100);
       return thanhtien;
    }
    public void show(){
        System.out.printf("%s %d %d %d %d %n",ma,hesom(),hesom()*550*sodien,phutroi(),hesom()*550*sodien+phutroi());
    }
    
    
}
public class tinhtiendienm {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<tiendien>a= new ArrayList<>();
        int t =sc.nextInt();
        sc.nextLine();
        for(int i=0;i<t;i++){
            String ma = String.format("KH%02d",i+1);
            String loai = sc.nextLine().trim();
            long cu = Long.parseLong(sc.nextLine().trim());
            long moi = Long.parseLong(sc.nextLine().trim());
            
            a.add(new tiendien(loai,ma,cu,moi));
        }
        for(tiendien x:a){
            x.show();
        }
    }
    
}
