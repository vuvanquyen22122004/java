class maytinh{
    public int tinhtoan(int n1,int n2){
        return n1+n2;
    }
}
public class nghicti {
    public static void main(String arg[]){
        int num1=5;
        int num2=10;
        maytinh abc= new maytinh();
        int result =abc.tinhtoan(num1,num2);
        System.out.print(result);
        

    }
    
}
