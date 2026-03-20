import java.util.*;
import java.io.*;

class loaiphongm implements Comparable<loaiphongm>{
    private String loai,ten,gia,phi;
    public loaiphongm(String s){
        String[] res=s.trim().split("\\s+");
        this.loai=res[0];
        this.ten=res[1];
        this.gia=res[2];
        this.phi=res[3];
    }
    @Override
    public int compareTo(loaiphongm o){
        return this.ten.compareTo(o.ten);
    }
    @Override
    public String toString(){
        return loai+" "+ten+" "+gia+" "+phi;
    }
}
public class loaiphongm{
    public static void main(String[] args) throws IOException {
        ArrayList<LoaiPhong> ds = new ArrayList<>();
        Scanner in = new Scanner(new File("PHONG.in"));
        int n = Integer.parseInt(in.nextLine());
        while(n-->0){
            ds.add(new LoaiPhong(in.nextLine()));
        }
        Collections.sort(ds);
        for(LoaiPhong tmp : ds){
            System.out.println(tmp);
        }
    }
    public static void main3919556(String[] args) throws IOException {
        ArrayList<LoaiPhong> ds = new ArrayList<>();
        Scanner in = new Scanner(new File("PHONG.in"));
        int n = Integer.parseInt(in.nextLine());
        while(n-->0){
            ds.add(new LoaiPhong(in.nextLine()));
        }
        Collections.sort(ds);
        for(LoaiPhong tmp : ds){
            System.out.println(tmp);
        }
    }
   
    }

