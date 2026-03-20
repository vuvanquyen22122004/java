/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author vuvan
 */
import java.util.*;
public class danhsachdoituongsinhvienm {
    
    static StringBuilder solvens(String x){
        StringBuilder re = new StringBuilder(x);
        if(re.charAt(1)=='/'){
            re.insert(0,'0');      
        }
        if(re.charAt(4)=='/'){
            re.insert(3,'0');
        }
        return re;
    }
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int t= sc.nextInt();
        sc.nextLine();
        int z =t;
        while(t-->0){
            
            
            String ten=sc.nextLine();
            String lop=sc.nextLine();
            String ngaysinh= sc.nextLine();
            double gpa=sc.nextDouble();
            if(z-t>10){
                System.out.print("B20DCCN0"+String.valueOf(z-t));
            }
            else{
                System.out.print("B20DCCN00"+String.valueOf(z-t));
            }
            System.out.print(t);
            System.out.print(" "+ten+" "+lop+" "+solvens(ngaysinh)+" ");
            System.out.printf("%.2f %n",gpa);
            
            
        }
    }
    
}
