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
class sinhvien implements Comparable<sinhvien>{
    private String ma,ten,lop,email;
    public sinhvien(String ma ,String ten,String lop ,String email){
        this.ma=ma;this.ten=ten;this.lop=lop;this.email=email;
    }
    @Override
    public int compareTo(sinhvien other) {
        return this.ma.compareTo(other.ma);
    }
    public void show(){
        System.out.println(ma+" "+ten+" "+lop+" "+email);
    }
    
}
public class danhsachsinhvientrongfilem {
    public static void main(String[] args) {
        try{
        Scanner sc=new Scanner(new File("SINHVIEN.inm"));
        int t= sc.nextInt();
        sc.nextLine();
        ArrayList<sinhvien>a=new ArrayList<>();
        while(t-->0){
            String ma = sc.nextLine();
            String []ten=sc.nextLine().trim().toLowerCase().split("\\s+");
            String lop = sc.nextLine();
            String email=sc.nextLine();
            String re="";
            for(int i=0;i<ten.length;i++){
                re+=ten[i].substring(0,1).toUpperCase()+ten[i].substring(1)+" ";
            }
            a.add(new sinhvien(ma,re.trim(),lop,email));
            
        }
        Collections.sort(a);
        for(sinhvien x :a){
            x.show();
        }
        
    }catch(FileNotFoundException e){
        e.printStackTrace();
    }  
}
}
