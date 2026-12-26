import java.time.LocalDateTime;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ChatApplication chatApp = new ChatApplication();

        while (true) {
            System.out.println("\n--- Ứng dụng chat ---");
            System.out.println("1. Gửi tin nhắn");
            System.out.println("2. Xem lịch sử chat");
            System.out.println("3. Lọc tin nhắn theo người gửi");
            System.out.println("4. Lọc tin nhắn theo ngày");
            System.out.println("0. Thoát");
            String choice = Validator.getString(scanner, "Nhập lựa chọn: ").trim();

            switch (choice) {
                case "1":
                    String sender = Validator.getString(scanner, "Nhập tên người gửi: ").trim();
                    String content = Validator.getString(scanner, "Nhập nội dung tin nhắn: ");
                    chatApp.sendMessage(sender, content);
                    System.out.println("Đã gửi tin nhắn.");
                    break;
                case "2":
                    chatApp.displayMessages();
                    break;
                case "3":
                    String filterSender = Validator.getString(scanner, "Nhập tên người gửi để lọc: ").trim();
                    chatApp.filterMessagesBySender(filterSender);
                    break;
                case "4":
                    LocalDateTime date = Validator.getDate(scanner, "Nhập ngày (dd-MM-yyyy): ");
                    chatApp.filterMessagesByDate(date);
                    break;
                case "0":
                    System.out.println("Đã thoát chương trình.");
                    scanner.close();
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ.");
                    break;
            }
        }
    }
}
