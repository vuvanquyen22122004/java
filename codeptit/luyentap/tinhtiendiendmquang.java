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
    private String ma, ten,loai;
    private long dau,cuoi,sodien;
    public khachhang(String ma,String ten,long dau,long cuoi,String loai){
        this.ma=ma;this.ten=ten;this.dau=dau;this.cuoi=cuoi;
        this.sodien=this.cuoi-this.dau;
        this.loai=loai;
    }
    public long thuocloai(){
        if(loai.equals("A")) return 100;
        else if(loai.equals("B")) return 500;
        return 200;
    }
    public long tientrongdm(){
        if (sodien<this.thuocloai()) return sodien*450;
        return this.thuocloai()*450;
    }
    public long tienvuot(){
        if(sodien>this.thuocloai()) return (sodien-thuocloai())*1000;
        return 0;
    }
    public long thuevat(){
        return (long)(Math.round(this.tienvuot()*5+50)/100);
    }
    @Override
    public int compareTo(khachhang other) {
        return Long.compare(other.thuevat()+other.tienvuot()+other.tientrongdm(),this.thuevat()+this.tienvuot()+this.tientrongdm());
        
        
    }
    public void show(){
        long tongsotien=thuevat()+tientrongdm()+tienvuot();
        System.out.printf("%s %s %d %d %d %d %n",ma,ten,tientrongdm(),tienvuot(),thuevat(),tongsotien);
    }
    
}
public class tinhtiendiendmquang {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("KHACHHANG.in"));
        ArrayList<khachhang>a=new ArrayList<>();
        int t = sc.nextInt();
        sc.nextLine();
        for(int i=0;i<t;i++){
            String hoten="";
            String ma = String.format("KH%02d",i+1);
            String []ten = sc.nextLine().trim().toLowerCase().split("\\s+");
            for(int j=0;j<ten.length;j++){
                hoten+=ten[j].substring(0,1).toUpperCase()+ten[j].substring(1)+" ";
            }
            String []s = sc.nextLine().trim().split("\\s+");
            String loai= s[0];
            long dau = Long.parseLong(s[1]);
             long cuoi = Long.parseLong(s[2]);
             a.add(new khachhang(ma,hoten,dau,cuoi,loai));
        }
        Collections.sort(a);
        for(khachhang x:a){
            x.show();
        }
    }
}