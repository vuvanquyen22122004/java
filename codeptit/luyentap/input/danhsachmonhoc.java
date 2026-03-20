/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package input;

/**
 *
 * @author vuvan
 */
import java.util.*;
import java.io.File;
import java.io.FileNotFoundException;
class danhsach implements Comparable<danhsach>{
    private String ma,mon;
    private long tinchi;
    public danhsach(String ma,String mon,long tinchi){
        this.ma=ma;
        this.mon=mon;
        this.tinchi=tinchi;
    }

    @Override
    public int compareTo(danhsach other) {
        return this.mon.compareTo(other.mon);
    }
    public void show(){
        System.out.println(ma+" "+mon+" "+tinchi);
    }
    
}

public class danhsachmonhoc {
    public static void main(String[] args) {
        ArrayList<danhsach>a=new ArrayList<>();
        try{
        File x = new File("MONHOC.in");
        Scanner sc = new Scanner(x);
        int t = sc.nextInt();
        sc.nextLine();
        for(int i=0;i<t;i++){
            String ma = sc.nextLine().trim();
            String mon=sc.nextLine().trim();
            long tinchi= Long.parseLong(sc.nextLine().trim());
            
            a.add(new danhsach(ma,mon,tinchi));
        }
        Collections.sort(a);
        for(danhsach y:a){
            y.show();
        }
    }catch(FileNotFoundException e){
       e.printStackTrace(); 
    }
            
    
}
}
