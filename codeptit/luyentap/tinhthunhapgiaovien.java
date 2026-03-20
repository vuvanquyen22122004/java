/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author vuvan
 */
import java.util.*;
public class tinhthunhapgiaovien {
    static int phucap(String mangach){
        String re = mangach.substring(0,2);
        if(re.equals("HT")) return 2000000;
        else if(re.equals("HP")) return 900000;
        else{
            return 500000;
        }
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String mangach = sc.nextLine();
        String hoten = sc.nextLine();
        int luong = sc.nextInt();
        System.out.print(mangach+" "+hoten+" ");
        String heso= mangach.substring(2,4);
        int nhan=0;
        if(heso.charAt(0)=='0'){
            System.out.print(heso.charAt(1)+" ");
            nhan = heso.charAt(1)-'0';
        }
        else{
            nhan = Integer.parseInt(heso);
            for(int i=0;i<heso.length();i++){
                System.out.print(heso.charAt(i));
            }
            System.out.print(" ");
        }
        System.out.print(phucap(mangach)+" "+(phucap(mangach)+luong*nhan));
    }
    
    
}
