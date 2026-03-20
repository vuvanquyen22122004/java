/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author vuvan
 */

import java.util.*;
class mathang implements Comparable<mathang>{
        private String ma,ten,dvi;
        private long mua,ban;
        public mathang(String ma,String ten,String dvi,long mua,long ban){
            this.ma=ma;
            this.ban=ban;
            this.dvi=dvi;
     
            this.mua=mua;
            this.ten=ten;            
        }
          public long loinhuan(){
              return ban-mua;
          }
          public void in(){
              System.out.printf("%s %s %s %d %d %d%n",ma,ten,dvi,mua,ban,loinhuan());
          }
        @Override
        public int compareTo(mathang other){
            if(this.loinhuan()!=other.loinhuan()){
                return Long.compare(this.loinhuan(),other.loinhuan());
            }
            else{
                return this.ma.compareTo(other.ma);
            }
            
        }
        
}
public class danhsachmathangm {
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        int t= sc.nextInt();
        sc.nextLine();
        ArrayList<mathang> a = new ArrayList<>();
       
        for(int i=0;i<t;i++){
            String ma = String.format("MH%03d",i+1);
            String ten=sc.nextLine();
            String dvi=sc.nextLine();
            long mua=sc.nextLong();
            long ban = sc.nextLong();
            sc.nextLine();
            
            mathang x = new mathang(ma,ten,dvi,mua,ban);
            a.add(x);
        }
        Collections.sort(a);
        for(mathang x:a){
           x.in();
           
        }
            
        
    }
    
}
