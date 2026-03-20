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
class mathang implements Comparable<mathang>{
    private String ten,nhom,ma;
    private double mua,ban,loinhuan;
    public mathang(String ten,String nhom,String ma,double mua ,double ban){
        this.ten=ten;this.nhom=nhom;this.ma=ma;this.mua=mua;this.ban=ban;
        this.loinhuan= ban-mua;
     }
    @Override
    public int compareTo(mathang other) {
       return Double.compare(other.loinhuan,this.loinhuan);
    }
    public void show(){
        System.out.printf("%s %s %s %.2f %n",ma,ten,nhom,loinhuan);
    }
    
}
public class sapxepmathang {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("MATHANG.in"));
        ArrayList<mathang>a= new ArrayList<>();
        int n = sc.nextInt();
       
        sc.nextLine();
        for(int i=0;i<n;i++){
            String ma = String.format("MH%02d",i+1);
            String ten = sc.nextLine();
            String nhom= sc.nextLine();
            double mua = Double.parseDouble(sc.nextLine());
            double ban=Double.parseDouble(sc.nextLine());
            a.add(new mathang(ten,nhom,ma,mua,ban));
        }
        Collections.sort(a);
        for(mathang x:a){
            x.show();
        }
    }
    
}
