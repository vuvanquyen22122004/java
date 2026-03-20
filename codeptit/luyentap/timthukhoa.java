
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author vuvan
 */
class danhsach implements Comparable<danhsach>{
    private String ten,ns;
    private double mon1,mon2,mon3;
    double tongket;
    private int ma;
    public danhsach(int ma,String ten,String ns,double mon1,double mon2 ,double mon3){
        this.ten=ten;this.mon1=mon1;this.mon2=mon2;this.mon3=mon3;this.ma=ma;this.ns=ns;
        this.tongket= mon1+mon2+mon3;
    }
    

    @Override
    public int compareTo(danhsach other) {
        if(other.tongket!=this.tongket){
            return Double.compare(other.ma,this.ma);
        }
        return Double.compare(this.tongket,other.tongket);
    }
    public void show(){
        System.out.printf("%d %s %s %.1f %n",ma,ten,ns,tongket);
    }
    
}
public class timthukhoa {
    public static void main(String[] args) {
        ArrayList<danhsach>a=new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
       for(int i=0;i<t;i++){
           int ma =i+1;
            String ten = sc.nextLine().trim();
            String ns=sc.nextLine();
            Double diem1=Double.parseDouble(sc.nextLine());
            Double diem2=Double.parseDouble(sc.nextLine());
            Double diem3=Double.parseDouble(sc.nextLine());
            a.add(new danhsach( ma,ten,ns,diem1,diem2,diem3));
        }
       Collections.sort(a);
       double max=a.get(0).tongket;
       for(int i=0;i<a.size();i++){
           if(a.get(i).tongket==max){
               a.get(i).show();
           }
       }
    }
}
