/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author vuvan
 */
import java.util.*;
class clb{
    private String ma,ten;
    private long giave;
    public clb(String ma,String ten, long giave){
        this.ma=ma;this.ten=ten;this.giave=giave;
    }

    public String getMa() {
        return ma;
    }

    public String getTen() {
        return ten;
    }

    public long getGiave() {
        return giave;
    }
    
}
class thongke{
    private String matran,ten;
    private long nguoi,ve,tienve;
    public thongke(clb a,String matran,long nguoi){
        this.matran=matran;this.ten=a.getTen();this.nguoi=nguoi;
        this.ve=a.getGiave();
        this.tienve=this.ve*this.nguoi;
    }
    public void show(){
        System.out.printf("%s %s %d %n",matran,ten,tienve);
    }
}

public class caulacbobongda {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int t = sc.nextInt();
        sc.nextLine();
        Map<String,clb>mp=new HashMap<>();
        ArrayList<thongke> a= new ArrayList<>();
        while(t-->0){
            String ma = sc.nextLine().trim();
            String ten=sc.nextLine().trim();
            long giave = Long.parseLong(sc.nextLine().trim());
            mp.put(ma,new clb(ma,ten,giave));
        }
        int n = Integer.parseInt(sc.nextLine());
        while(n-->0){
            String s[]= sc.nextLine().trim().split("\\s+");
            String matran= s[0];
            String mam= s[0].substring(1,3);
            long nguoi = Long.parseLong(s[1]);
            if(mp.get(mam)!=null){
                a.add(new thongke(mp.get(mam),matran,nguoi));
            }
            
        }
        for(thongke x:a){
            x.show();
        }
    }
    
}
