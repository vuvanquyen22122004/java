class MayTinhCu {
    
    /**
     * @deprecated Phương thức này đã cũ. 
     * Vui lòng sử dụng 'tinhTongHienDai(int a, int b)' thay thế.
     */
    @Deprecated
    public int phepCong(int a, int b) {
        return a + b;
    }
    
    public int tinhTongHienDai(int a, int b) {
        return a + b;
    }
}

public class TestDeprecated {
    public static void main(String[] args) {
        MayTinhCu mayTinh = new MayTinhCu();
        
        // Bạn VẪN CÓ THỂ gọi phương thức cũ, nhưng:
        // 1. IDE sẽ gạch ngang tên phương thức (phepCong).
        // 2. Trình biên dịch (compiler) sẽ đưa ra một cảnh báo (warning).
        int ketQuaCu = mayTinh.phepCong(5, 5);
        
        // Bạn nên chuyển sang dùng phương thức mới
        int ketQuaMoi = mayTinh.tinhTongHienDai(10, 10);
        
        System.out.println("Kết quả cũ: " + ketQuaCu);
        System.out.println("Kết quả mới: " + ketQuaMoi);
    }
}