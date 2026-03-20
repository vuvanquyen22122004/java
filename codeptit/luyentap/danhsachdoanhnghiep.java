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
class doanhnghiep implements Comparable<doanhnghiep>{
    private String ma,ten;
    private long sl;
    public doanhnghiep(String ma,String ten,long sl){
        this.ma=ma;this.ten=ten;this.sl=sl;
    }
    @Override
    public int compareTo(doanhnghiep other) {
        return this.ma.compareTo(other.ma);     
    }
    public void show(){
        System.out.println(ma+" "+ten+" "+sl);
    }
} 

public class danhsachdoanhnghiep {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("DN.in"));
        int t= sc.nextInt();
        sc.nextLine();
        ArrayList<doanhnghiep>a = new ArrayList<>();
        while(t-->0){
            String ma = sc.nextLine();
            String ten=sc.nextLine();
            long sl= Long.parseLong(sc.nextLine());
            a.add(new doanhnghiep(ma,ten,sl));
        }
        Collections.sort(a);
        for(doanhnghiep x:a){
            x.show();
        
    }
    
}}
