import java.lang.reflect.Field;

// Giả sử ta có lớp này
class Person {
    private String name;
    public int age;
    
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
}

public class FieldReflectionTest {
    public static void main(String[] args) throws Exception {
        Person p = new Person("manh quyen", 30);
        Class<?> personClass = p.getClass();

        // 1. Lấy và sửa field "age" (public)
        Field ageField = personClass.getField("age");
        int currentAge = (int) ageField.get(p); // Đọc giá trị từ đối tượng 'p'
        System.out.println("Tuổi ban đầu: " + currentAge); // 30
        
        ageField.set(p, 31); // Ghi giá trị mới vào đối tượng 'p'
        System.out.println("Tuổi mới: " + p.age); // 31

        // 2. Lấy và sửa field "name" (private)
        Field nameField = personClass.getDeclaredField("name");
        
        // Phá vỡ cơ chế đóng gói (encapsulation)
        // Cho phép truy cập vào field private
        nameField.setAccessible(true);
        
        String currentName = (String) nameField.get(p); // Đọc giá trị private
        System.out.println("\nTên ban đầu: " + currentName); 
        
        nameField.set(p, "Jane Smith"); // Ghi giá trị private
        // Tắt lại quyền truy cập 
        nameField.setAccessible(false); 
        // Mặc dù "name" là private, nó đã bị thay đổi
        // (Kiểm tra bằng cách gọi một method public)
        // Giả sử Person có public String getName() { return this.name; }
        // System.out.println("Tên mới: " + p.getName()); // Jane Smith
        System.out.println("Tên mới đã được set (kiểm tra bằng debug)");
    }
}