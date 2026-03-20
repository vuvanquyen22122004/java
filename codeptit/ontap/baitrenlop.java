/**
 MSV: B23DCKH096
 Họ và tên: VŨ VĂN QUYẾN
 Bài tập: StudentManager

 */
import java.io.*;
import java.util.*;

class Student implements Serializable {
    private String code;
    private String name;

    public Student(String code, String name) {
        this.code = code;
        this.name = name;
    }

    public String getCode() { return code; }
    public String getName() { return name; }

    public String toString() {
        return code + " - " + name;
    }
}

public class baitrenlop {
    private static final String FILE_NAME = "students.dat";

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        List<Student> students = loadFromFile();

        while (true) {
            System.out.println("\n--- Student Manager ---");
            System.out.println("1. View students");
            System.out.println("2. Add student");
            System.out.println("3. Save and quit");
            System.out.print("Choose: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    if (students.isEmpty()) {
                        System.out.println("No students.");
                    } else {
                        for (Student s : students) System.out.println(s);
                    }
                    break;
                case 2:
                    System.out.print("Enter code: ");
                    String code = sc.nextLine();
                    System.out.print("Enter name: ");
                    String name = sc.nextLine();
                    students.add(new Student(code, name));
                    System.out.println("Student added.");
                    break;
                case 3:
                    saveToFile(students);
                    System.out.println("Saved. Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private static List<Student> loadFromFile() {
        List<Student> list = new ArrayList<>();
        File file = new File(FILE_NAME);
        if (!file.exists()) return list;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            list = (List<Student>) ois.readObject();
        } catch (Exception e) {}
        return list;
    }

    private static void saveToFile(List<Student> list) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(list);
        } catch (IOException e) {}
    }
}