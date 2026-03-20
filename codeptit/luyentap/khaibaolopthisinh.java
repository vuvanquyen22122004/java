/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author vuvan
 */
import java.util.*;
class solve{
    String ten,ngaysinh;
    float diem1,diem2,diem3;
    
    solve(Scanner sc){
        this.ten=sc.nextLine();
        this.ngaysinh=sc.nextLine();
        this.diem1=sc.nextFloat();
        this.diem2=sc.nextFloat();
        this.diem3=sc.nextFloat();
        
    }
}
public class khaibaolopthisinh {
    public static void main(String []args){
        Scanner sc= new Scanner(System.in);
        solve x= new solve(sc);
        float result = x.diem1+x.diem2+x.diem3;
        System.out.print(x.ten+" "+x.ngaysinh+" "+result);
        
        
    }
    
}
