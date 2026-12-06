import java.util.Scanner;

public class ss2ex02   {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Yêu cầu người dùng nhập một số nguyên từ 1 đến 7
        System.out.print("Nhập một số nguyên từ 1 đến 7: ");
        int dayNumber = sc.nextInt();

        // Sử dụng cấu trúc switch-case để xác định ngày trong tuần
        switch (dayNumber) {
            case 1:
                System.out.println("Chủ nhật");
                break;
            case 2:
                System.out.println("Thứ hai");
                break;
            case 3:
                System.out.println("Thứ ba");
                break;
            case 4:
                System.out.println("Thứ tư");
                break;
            case 5:
                System.out.println("Thứ năm");
                break;
            case 6:
                System.out.println("Thứ sáu");
                break;
            case 7:
                System.out.println("Thứ bảy");
                break;
            default:
                System.out.println("Số nhập vào không hợp lệ.");
                break;
        }

        // Đóng scanner
        sc.close();
    }
    }

