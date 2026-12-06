import java.util.Scanner;

public class ss06ex01 {
    // Các biến dùng chung cho mọi hàm
    static Scanner sc = new Scanner(System.in);
    static double[] diem;   // mảng lưu điểm
    static int n = 0;       // số lượng sinh viên

    public static void main(String[] args) {
        int chon;
        do {
            System.out.println("\n**************** QUẢN LÝ ĐIỂM SV ****************");
            System.out.println("1. Nhập danh sách điểm sinh viên");
            System.out.println("2. In danh sách điểm");
            System.out.println("3. Tính điểm trung bình của các sinh viên");
            System.out.println("4. Tìm điểm cao nhất và thấp nhất");
            System.out.println("5. Đếm số lượng sinh viên đạt và trượt");
            System.out.println("6. Sắp xếp điểm tăng dần");
            System.out.println("7. Thống kê số lượng sinh viên giỏi và xuất sắc");
            System.out.println("8. Thoát");
            System.out.print("Mời chọn chức năng (1-8): ");
            chon = nhapSoNguyen();

            // Chưa nhập điểm thì không cho dùng chức năng 2-7
            if (chon >= 2 && chon <= 7 && n == 0) {
                System.out.println("Chưa có dữ liệu! Hãy chọn 1 để nhập điểm trước.");
                continue;
            }

            switch (chon) {
                case 1: nhapDiem(); break;
                case 2: inDiem(); break;
                case 3: tinhTrungBinh(); break;
                case 4: timMaxMin(); break;
                case 5: demDatTruot(); break;
                case 6: sapXepTangDan(); break;
                case 7: thongKeGioi(); break;
                case 8: System.out.println("Tạm biệt!"); break;
                default: System.out.println("Lựa chọn không hợp lệ, hãy chọn từ 1 đến 8.");
            }
        } while (chon != 8);
    }

    // Đọc một số nguyên, trả về -1 nếu người dùng gõ sai (ví dụ gõ chữ)
    static int nhapSoNguyen() {
        try {
            return Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    // 1. Nhập danh sách điểm
    static void nhapDiem() {
        do {
            System.out.print("Nhập số lượng sinh viên: ");
            n = nhapSoNguyen();
            if (n <= 0) System.out.println("Số lượng phải là số nguyên lớn hơn 0!");
        } while (n <= 0);

        diem = new double[n];
        for (int i = 0; i < n; i++) {
            while (true) {   // nhập lại đến khi đúng thì thôi
                System.out.print("Nhập điểm sinh viên thứ " + (i + 1) + ": ");
                try {
                    double d = Double.parseDouble(sc.nextLine().trim());
                    if (d >= 0 && d <= 10) {
                        diem[i] = d;
                        break;   // điểm hợp lệ thì thoát vòng while
                    }
                    System.out.println("Điểm phải nằm trong khoảng 0 - 10!");
                } catch (NumberFormatException e) {
                    System.out.println("Vui lòng nhập một số (ví dụ 7.5)!");
                }
            }
        }
        System.out.println("Đã nhập xong " + n + " sinh viên.");
    }

    // 2. In danh sách điểm
    static void inDiem() {
        System.out.println("Danh sách điểm:");
        for (int i = 0; i < n; i++) {
            System.out.printf("  Sinh viên %d: %.2f%n", i + 1, diem[i]);
        }
    }

    // 3. Tính điểm trung bình
    static void tinhTrungBinh() {
        double tong = 0;
        for (double d : diem) {
            tong += d;
        }
        System.out.printf("Điểm trung bình: %.2f%n", tong / n);
    }

    // 4. Tìm điểm cao nhất và thấp nhất (tìm kiếm tuyến tính)
    static void timMaxMin() {
        double max = diem[0];
        double min = diem[0];
        for (int i = 1; i < n; i++) {
            if (diem[i] > max) max = diem[i];
            if (diem[i] < min) min = diem[i];
        }
        System.out.printf("Điểm cao nhất: %.2f%n", max);
        System.out.printf("Điểm thấp nhất: %.2f%n", min);
    }

    // 5. Đếm số sinh viên đạt và trượt
    static void demDatTruot() {
        int dat = 0, truot = 0;
        for (double d : diem) {
            if (d >= 5) dat++;
            else truot++;
        }
        System.out.println("Số sinh viên đạt  : " + dat);
        System.out.println("Số sinh viên trượt: " + truot);
    }

    // 6. Sắp xếp điểm tăng dần (Bubble Sort)
    static void sapXepTangDan() {
        double[] banSao = diem.clone();   // sao chép để mảng gốc giữ nguyên thứ tự nhập
        for (int i = 0; i < banSao.length - 1; i++) {
            for (int j = 0; j < banSao.length - 1 - i; j++) {
                if (banSao[j] > banSao[j + 1]) {
                    // đổi chỗ 2 phần tử đứng cạnh nhau
                    double tam = banSao[j];
                    banSao[j] = banSao[j + 1];
                    banSao[j + 1] = tam;
                }
            }
        }
        System.out.print("Điểm sau khi sắp xếp tăng dần: ");
        for (double d : banSao) {
            System.out.printf("%.2f  ", d);
        }
        System.out.println();
    }

    // 7. Thống kê sinh viên giỏi và xuất sắc (điểm >= 8)
    static void thongKeGioi() {
        int dem = 0;
        for (double d : diem) {
            if (d >= 8) dem++;
        }
        System.out.println("Số sinh viên giỏi và xuất sắc: " + dem);
    }
}
