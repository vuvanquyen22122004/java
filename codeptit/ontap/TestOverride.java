class HinhVang {
    // Lớp cha có phương thức tenLaGi()
    void tenLaGi() {
        System.out.println("Tôi là hình vàng.");
    }
}

class HinhTron extends HinhVang {
    
    // Dùng @Override để báo cho compiler biết:
    // "Tôi muốn ghi đè phương thức tenLaGi()"
    @Override
    void tenLaGi() {
        System.out.println("Tôi là hình tròn.");
    }
   
    @Override
    void tenLaGi_SAI() {
        System.out.println("Lỗi biên dịch!");
    }
    
}

public class TestOverride {
    public static void main(String[] args) {
        HinhTron ht = new HinhTron();
        ht.tenLaGi(); // Sẽ in ra: "Tôi là hình tròn."
    }
}