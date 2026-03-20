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
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
class khachsan implements Comparable<khachsan>{
    private String ma,ten;
    private LocalDate nhan,tra;
    private long sophong,dvu;
    private long songayo;
    public String chuanhoa(String ngay){
        StringBuilder s = new StringBuilder(ngay);
        if(s.charAt(1)=='/') s.insert(0,'0');
        if(s.charAt(4)=='/') s.insert(3, '0');
        return s.toString();
    }
    public khachsan(String ma,String ten,String nhan,String tra,long sophong,long dvu){
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        this.ma=ma;this.ten=ten;this.dvu=dvu;this.sophong=sophong;
        this.nhan=LocalDate.parse(chuanhoa(nhan),dtf);
        this.tra=LocalDate.parse(chuanhoa(tra),dtf);
        this.songayo=ChronoUnit.DAYS.between(this.nhan,this.tra)+1;
        
    }
    public long tien(){
        char c = String.valueOf(this.sophong).charAt(0);
        if(c=='1') return 25;
        else if (c=='2') return 34;
        else if(c=='3') return 50;
        return 80;
    }
    public long tongsotien(){
        return this.songayo*tien()+this.dvu;
    }

    @Override
    public int compareTo(khachsan other) {
        return Long.compare(other.tongsotien(),this.tongsotien());
        
    }
    public void show(){
        System.out.println(ma+" "+ten+" "+sophong+" "+songayo+" "+tongsotien());
    }
    
}
public class tinhtienphongm {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("KHACHHANG.in"));
        ArrayList<khachsan>a=new ArrayList<>();
        int t = sc.nextInt();
        sc.nextLine();
        for(int i=0;i<t;i++){
            String ma = String.format("KH%02d",i+1);
            String []ten=sc.nextLine().trim().toLowerCase().split("\\s+");
            String hoten="";
            for(int j=0;j<ten.length;j++){
                hoten+=ten[j].substring(0,1).toUpperCase()+ten[j].substring(1)+" ";
            }
            long sophong= Long.parseLong(sc.nextLine().trim());
            String nhan = sc.nextLine().trim();
            String tra = sc.nextLine().trim();
            long dvu = Long.parseLong(sc.nextLine().trim());
            a.add(new khachsan(ma,hoten,nhan,tra,sophong,dvu));
        }
        Collections.sort(a);
        for(khachsan x:a){
            x.show();
        }
    
    }
    
}
