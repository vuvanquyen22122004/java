import java.util.Scanner;

class Student {
    private String code;
    private String fullName;
    private boolean gender;
    private double mark;

    public Student() {
    }

    public Student(String code, String fullName, boolean gender, double mark) {
        this.code = code;
        this.fullName = fullName;
        this.gender = gender;
        this.mark = mark;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public boolean isGender() {
        return gender;
    }

    public void setGender(boolean gender) {
        this.gender = gender;
    }

    public double getMark() {
        return mark;
    }

    public void setMark(double mark) {
        this.mark = mark;
    }

    public void toUpperFullName() {
        fullName = fullName.toUpperCase();
    }

    public String toString() {
        return code + " | " + fullName + " | " + (gender ? "Male" : "Female") + " | " + mark;
    }

    public void input() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter code: ");
        code = sc.nextLine();
        System.out.print("Enter fullname: ");
        fullName = sc.nextLine();
        System.out.print("Enter gender (true=Male / false=Female): ");
        gender = Boolean.parseBoolean(sc.nextLine());
        System.out.print("Enter mark: ");
        mark = Double.parseDouble(sc.nextLine());
    }
}

public class StudentManager {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Student s = new Student();

        while (true) {
            System.out.println("1. Input a student");
            System.out.println("2. Edit a student");
            System.out.println("3. ToUpper fullname");
            System.out.println("4. Set mark");
            System.out.println("5. ToString()");
            System.out.println("0. Exit");
            System.out.print("Enter TC: ");
            int t = sc.nextInt();
            sc.nextLine();

            switch (t) {
                case 1:
                    s.input();
                    break;
                case 2:
                    System.out.print("Enter new fullname: ");
                    s.setFullName(sc.nextLine());
                    System.out.print("Enter new gender (true=Male / false=Female): ");
                    s.setGender(Boolean.parseBoolean(sc.nextLine()));
                    System.out.print("Enter new mark: ");
                    s.setMark(sc.nextDouble());
                    sc.nextLine();
                    break;
                case 3:
                    s.toUpperFullName();
                    System.out.println("Updated fullname: " + s.getFullName());
                    break;
                case 4:
                    System.out.print("Enter new mark: ");
                    s.setMark(sc.nextDouble());
                    sc.nextLine();
                    break;
                case 5:
                    System.out.println(s.toString());
                    break;
                case 0:
                    System.out.println("Exit program...");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
