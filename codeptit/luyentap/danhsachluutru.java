import java.io.File;
import java.io.FileNotFoundException;
import java.text.ParseException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

import java.time.temporal.ChronoUnit;
class danhsach implements Comparable<danhsach>{
    private String ma,ten,phong;
    private LocalDate ngayden,ngaydi;
    private long songay;
   public danhsach(String ma,String ten,String phong,String ngayden,String ngaydi){
       DateTimeFormatter sc= DateTimeFormatter.ofPattern("dd/MM/yyyy");
       this.ma=ma;this.ten=ten;this.phong =phong;this.ngayden= LocalDate.parse(ngayden,sc);this.ngaydi =LocalDate.parse(ngaydi,sc);
    this.songay=ChronoUnit.DAYS.between(this.ngayden,this.ngaydi);
   }
    @Override
    public int compareTo(danhsach other) {
        return Long.compare(other.songay,this.songay);
    }
    public void show(){
        System.out.println(this.ma+" "+this.ten+" "+this.phong+" "+this.songay);
    }
}
public class danhsachluutru{
    public static void main(String []args) throws ParseException, FileNotFoundException{
        Scanner sc = new Scanner(new File("KHACH.in"));
        int t = sc.nextInt();
        sc.nextLine();
        ArrayList<danhsach>a= new ArrayList<>();
        for(int i=0;i<t;i++){
            String ma = String.format("KH%02d",i+1);
            String ten= sc.nextLine();
            String phong=sc.nextLine();
            String ngayden=sc.nextLine();
            String ngaydi= sc.nextLine();
            danhsach x = new danhsach(ma,ten,phong,ngayden,ngaydi);
            a.add(x);
        }
        Collections.sort(a);
        for(danhsach y : a){
            y.show();
        }
    }
}