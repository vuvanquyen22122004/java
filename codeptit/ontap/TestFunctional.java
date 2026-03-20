// Cách 1: Dùng .class (biết trước tên lớp lúc code)
Class<Person> class1 = Person.class;

// Cách 2: Dùng .getClass() (từ một đối tượng có sẵn)
Person p1 = new Person();
Class<?> class2 = p1.getClass(); // Lấy class từ instance

// Cách 3: Dùng Class.forName() (khi chỉ biết tên lớp qua một chuỗi String)
// Rất hữu ích khi lập trình framework, đọc tên lớp từ file config
try {
    Class<?> class3 = Class.forName("com.example.Person"); 
    // Phải cung cấp tên đầy đủ (full qualified name)
} catch (ClassNotFoundException e) {
    e.printStackTrace();
}