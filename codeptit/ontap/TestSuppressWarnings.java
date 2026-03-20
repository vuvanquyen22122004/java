import java.util.ArrayList;
import java.util.List;

public class TestSuppressWarnings {
    public static void main(String[] args) {
        
        // Giả sử chúng ta có một List "thô" (raw type) từ code cũ
        List danhSachCu = new ArrayList();
        danhSachCu.add("Đây là một chuỗi");
        
        // Khi gán một List "thô" cho một List "hiện đại" (với generics)
        // Compiler sẽ đưa ra cảnh báo: "Unchecked assignment"
        // vì nó không chắc chắn 100% bên trong danhSachCu chỉ chứa String.
        // Dùng @SuppressWarnings("unchecked") để bảo compiler:
        // "Tôi biết tôi đang làm gì, tôi chắc chắn nó an toàn, tắt cảnh báo đi."
        @SuppressWarnings("unchecked")
        List<String> danhSachHienDai = danhSachCu;
        // Nếu không có @SuppressWarnings ở trên, dòng code 
        // "List<String> danhSachHienDai = danhSachCu;" sẽ bị vàng (cảnh báo).
        
        System.out.println(danhSachHienDai.get(0));
    }
}