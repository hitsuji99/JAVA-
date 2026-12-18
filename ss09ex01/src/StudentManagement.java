import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class StudentManagement {
    private static final List<Student> students = new ArrayList<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("********************QUAN LY SINH VIEN********************");
            System.out.println("1. Hien thi danh sach sinh vien");
            System.out.println("2. Them sinh vien");
            System.out.println("3. Cap nhat thong tin sinh vien theo ma sinh vien");
            System.out.println("4. Xoa sinh vien theo ma sinh vien");
            System.out.println("5. Tim sinh vien theo ten sinh vien");
            System.out.println("6. Thoat");
            System.out.print("Lua chon cua ban: ");

            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                choice = 0;
            }

            switch (choice) {
                case 1:
                    displayStudents();
                    break;
                case 2:
                    addStudents(scanner);
                    break;
                case 3:
                    updateStudent(scanner);
                    break;
                case 4:
                    deleteStudent(scanner);
                    break;
                case 5:
                    searchByName(scanner);
                    break;
                case 6:
                    System.out.println("Thoat chuong trinh.");
                    break;
                default:
                    System.out.println("Lua chon khong hop le, vui long chon tu 1 den 6!");
            }
            System.out.println();
        } while (choice != 6);

        scanner.close();
    }

    private static void displayStudents() {
        if (students.isEmpty()) {
            System.out.println("Danh sach sinh vien trong!");
            return;
        }
        System.out.println("Danh sach sinh vien:");
        for (Student student : students) {
            student.displayData();
        }
    }

    // Them nhieu sinh vien cung luc
    private static void addStudents(Scanner scanner) {
        int n;
        while (true) {
            System.out.print("Nhap so luong sinh vien muon them: ");
            try {
                n = Integer.parseInt(scanner.nextLine().trim());
                if (n > 0) {
                    break;
                }
                System.out.println("So luong phai lon hon 0!");
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so nguyen!");
            }
        }

        for (int i = 1; i <= n; i++) {
            System.out.println("--- Nhap sinh vien thu " + i + " ---");
            Student student = new Student();

            String id;
            while (true) {
                System.out.print("Nhap ma sinh vien: ");
                id = scanner.nextLine().trim();
                if (id.isEmpty()) {
                    System.out.println("Ma sinh vien khong duoc de trong!");
                } else if (findById(id) != null) {
                    System.out.println("Ma sinh vien da ton tai, vui long nhap ma khac!");
                } else {
                    break;
                }
            }
            student.setStudentId(id);
            student.inputData(scanner);
            students.add(student);
        }
        System.out.println("Da them " + n + " sinh vien.");
    }

    private static void updateStudent(Scanner scanner) {
        System.out.print("Nhap ma sinh vien can cap nhat: ");
        String id = scanner.nextLine().trim();
        Student student = findById(id);
        if (student == null) {
            System.out.println("Ma sinh vien khong ton tai");
            return;
        }
        System.out.println("Thong tin hien tai:");
        student.displayData();
        System.out.println("Nhap thong tin moi:");
        student.inputData(scanner);
        System.out.println("Cap nhat thanh cong.");
    }

    private static void deleteStudent(Scanner scanner) {
        System.out.print("Nhap ma sinh vien can xoa: ");
        String id = scanner.nextLine().trim();
        Student student = findById(id);
        if (student == null) {
            System.out.println("Ma sinh vien khong ton tai");
            return;
        }
        students.remove(student);
        System.out.println("Da xoa sinh vien co ma " + id + ".");
    }

    private static void searchByName(Scanner scanner) {
        System.out.print("Nhap ten sinh vien can tim: ");
        String keyword = scanner.nextLine().trim().toLowerCase();
        int count = 0;
        for (Student student : students) {
            if (student.getStudentName().toLowerCase().contains(keyword)) {
                student.displayData();
                count++;
            }
        }
        System.out.println("Tong so sinh vien tim thay: " + count);
    }

    private static Student findById(String id) {
        for (Student student : students) {
            if (student.getStudentId().equalsIgnoreCase(id)) {
                return student;
            }
        }
        return null;
    }
}
