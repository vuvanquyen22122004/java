import java.util.*;
import java.io.*;

public class sapxepmathang{
    
    static class goods implements Comparable<goods>{
        String code, name, type;
        float buy, sell, pro;

        public goods(int i, String n, String t, float x, float y){
            code = Integer.toString(i);
            while(code.length()<2) code = "0" + code;
            code = "MH" + code;
            name = n;
            type = t;
            buy = x;
            sell = y;
            pro = sell - buy;
        }

        @Override
        public int compareTo(goods o){
            return (int)(o.pro - pro);
        }

        public String toString(){
            return String.format("%s %s %s %.2f", code, name, type, pro);
        }
    }

    public static void main(String[] args) throws IOException {
        // Sửa trong hàm main của bạn
int n = Integer.parseInt(sc.nextLine()); 
for (int i = 0; i < n; i++) {
    String name = sc.nextLine();
    String type = sc.nextLine();
    // Đọc giá tiền dưới dạng chuỗi rồi chuyển sang số
    float buy = Float.parseFloat(sc.nextLine());
    float sell = Float.parseFloat(sc.nextLine());
    
    a.add(new goods(i + 1, name, type, buy, sell));
};
    }
}