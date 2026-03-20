/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author vuvan
 */
import java.util.*;
public class khaibaolopsinhvien {
    static String chuahoangaysinh(String ns){
        String []re = ns.split("/");
        for(int i=0;i<re.length;i++){
            if(re[i].length()<2){
                re[i]='0'+re[i];
            }
            
        }
        return re[0]+"/"+re[1]+"/"+re[2];
       
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String ten= sc.nextLine();
        String lop=sc.nextLine();
        String ns=sc.nextLine();
        double diem = sc.nextDouble();
        System.out.print("B20DCCN001"+" "+ten+" "+lop+" "+chuahoangaysinh(ns)+" ");
        System.out.printf("%.2f",diem);
    }
    
}
