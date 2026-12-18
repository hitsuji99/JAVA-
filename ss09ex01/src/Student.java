import java.util.Scanner;

public class Student {
    private String studentId;
    private String studentName;
    private int age;
    private String major;

    public Student() {
    }

    public Student(String studentId, String studentName, int age, String major) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.age = age;
        this.major = major;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    // Nhap thong tin sinh vien (khong nhap ma sinh vien)
    public void inputData(Scanner scanner) {
        this.studentName = inputNotEmpty(scanner, "Nhap ten sinh vien: ");
        this.age = inputAge(scanner);
        this.major = inputNotEmpty(scanner, "Nhap chuyen nganh: ");
    }

    public void displayData() {
        System.out.printf("Ma SV: %-8s | Ten: %-20s | Tuoi: %-3d | Chuyen nganh: %s%n",
                studentId, studentName, age, major);
    }

    private String inputNotEmpty(Scanner scanner, String message) {
        while (true) {
            System.out.print(message);
            String value = scanner.nextLine().trim();
            if (!value.isEmpty()) {
                return value;
            }
            System.out.println("Khong duoc de trong, vui long nhap lai!");
        }
    }

    private int inputAge(Scanner scanner) {
        while (true) {
            System.out.print("Nhap tuoi: ");
            try {
                int value = Integer.parseInt(scanner.nextLine().trim());
                if (value > 0) {
                    return value;
                }
                System.out.println("Tuoi phai lon hon 0!");
            } catch (NumberFormatException e) {
                System.out.println("Tuoi phai la so nguyen!");
            }
        }
    }
}
