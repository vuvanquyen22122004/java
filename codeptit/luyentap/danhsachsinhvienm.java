import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;
class sinhvien{
    private String ten,lop,ngaysinh;
    private double gpa;
    private String ma;
    public sinhvien(int id ,String ten,String lop,String ngaysinh,double gpa){
        if(id<10){
            ma="B20DCCN00"+id;
        }
        else{
            ma="B20DCCN0"+id;
        }
        this.ten=ten;this.lop=lop;this.gpa=gpa;
        this.ngaysinh=ngaysinh;
        
    }
    public String chuanhoa(String ngaysinh){
        StringBuilder s = new StringBuilder(ngaysinh);
        if(s.charAt(1)=='/') s.insert(0,"0");
        if(s.charAt(4)=='/') s.insert(3,"0");
        return s.toString();
    }
    public void in(){
        System.out.printf("%s %s %s %s %.2f %n",this.ma,this.ten,this.lop,chuanhoa(this.ngaysinh),this.gpa);
    }
}
public class danhsachsinhvienm {
    public static void main(String[] args) throws Exception{
        ArrayList<sinhvien>a=new ArrayList<sinhvien>();
       Scanner sc = new Scanner(new File("SV.in"));
       int t = sc.nextInt();
       sc.nextLine();
       for(int i=0;i<t;i++){
           String ten = sc.nextLine();
           String lop= sc.nextLine();
           String ngaysinh=sc.nextLine();
           double gpa=Double.parseDouble(sc.nextLine());
           a.add(new sinhvien(i+1,ten,lop,ngaysinh,gpa));
       }
       for(sinhvien x:a){
           x.in();
       }
}
}
