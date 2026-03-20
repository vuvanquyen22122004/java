import java.lang.reflect.Method;

// Giả sử ta có lớp này
class maytinh {
    public int add(int a, int b) {
        return a + b;
    }
    
    private int multiply(int a, int b) {
        return a * b;
    }
}

public class MethodReflectionTest {
    public static void main(String[] args) throws Exception {
        maytinh calc = new maytinh();
        Class<?> calcClass = calc.getClass();
        
        // 1. Gọi phương thức "add" (public)
        // getMethod(tên_phương_thức, kiểu_tham_số_1, kiểu_tham_số_2, ...)
        Method addMethod = calcClass.getMethod("add", int.class, int.class);
        
        // Gọi phương thức:
        // invoke(đối_tượng_để_gọi, tham_số_1, tham_số_2, ...)
        Object result1 = addMethod.invoke(calc, 10, 5); 
        System.out.println("Kết quả phép cộng (public): " + result1); 
        
        // 2. Gọi phương thức "multiply" (private)
        
        Method multiplyMethod = calcClass.getDeclaredMethod("multiply", int.class, int.class);
        
        // Phá vỡ bảo vệ để gọi private method
        multiplyMethod.setAccessible(true);
        
        Object result2 = multiplyMethod.invoke(calc, 10, 5);
        System.out.println("Kết quả phép nhân (private): " + result2); 
        
        // Tắt lại quyền truy cập
        multiplyMethod.setAccessible(false);
    }
}