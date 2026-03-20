/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author vuvan
 */
import java.util.*;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
class thoigian implements Comparable<thoigian>{
    private String ma,ten;
    private LocalTime vao,ra;
    private long gio,phut,tongphut;
    DateTimeFormatter df = DateTimeFormatter.ofPattern("HH:mm");
    public thoigian(String ma,String ten,String vao,String ra){
        this.ma=ma;this.ten=ten;
        this.vao=LocalTime.parse(vao,df);
        this.ra=LocalTime.parse(ra,df);
        
        this.tongphut=ChronoUnit.MINUTES.between(this.vao,this.ra);
        this.gio=tongphut/60;
        this.phut=tongphut%60;
    }
    
    
    @Override
    public int compareTo(thoigian other) {
        if(this.gio!=other.gio){
            return Long.compare(other.gio,this.gio);
        }
        return Long.compare(other.phut,this.phut);
        
    }
    public void show(){
        System.out.printf("%s %s %d gio %d phut%n",ma,ten,gio,phut);
    }
    
}
public class tinhgio {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        ArrayList<thoigian>a=new ArrayList<>();
        int t = sc.nextInt();
        sc.nextLine();
        while(t-->0){
            String ma = sc.nextLine();
            String ten = sc.nextLine();
            
            String vao=sc.nextLine();
            String ra = sc.nextLine();
            
            a.add(new thoigian(ma,ten,vao,ra));
        }
        
    Collections.sort(a);
    for(thoigian x:a){
        x.show();
    }
    }
    
}
