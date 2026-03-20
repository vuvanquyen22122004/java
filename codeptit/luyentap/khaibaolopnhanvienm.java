import java.io.*;

public class khaibaolopnhanvienm {
    public static void main(String[] args) {
        try {
            PrintWriter pw = new PrintWriter("data.txt");
            pw.println("Xin chào Java");
            pw.println("Ghi dữ liệu dạng văn bản");
            pw.print(123);
            pw.print(" ");
            pw.println(45.6);
            pw.close();   // tự flush trước khi đóng
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
