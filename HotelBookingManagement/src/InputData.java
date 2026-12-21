import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class InputData {
    public static final String[] ROOM_TYPES = {"Standard", "Deluxe", "Suite"};
    public static final String[] STATUSES = {"Pending", "CheckedIn", "CheckedOut", "Cancelled"};

    // Nhập chuỗi không được để trống
    public static String getString(Scanner scanner, String suggest) {
        String input;
        do {
            System.out.print(suggest);
            input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                System.out.println("Vui lòng không để trống!");
            } else if (input.length() > 100) {
                System.out.println("Tối đa 100 ký tự!");
                input = "";
            }
        } while (input.isEmpty());
        return input;
    }

    // Nhập số nguyên >= 0
    public static int getInt(Scanner scanner, String suggest) {
        while (true) {
            System.out.print(suggest);
            String rs = scanner.nextLine().trim();
            try {
                if (rs.isEmpty()) {
                    System.out.println("Vui lòng không bỏ trống!");
                } else if (Integer.parseInt(rs) < 0) {
                    System.out.println("Vui lòng nhập số nguyên >= 0!");
                } else {
                    return Integer.parseInt(rs);
                }
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập số nguyên >= 0!");
            }
        }
    }

    // Nhập số thực >= 0
    public static double getDouble(Scanner scanner, String suggest) {
        while (true) {
            System.out.print(suggest);
            String rs = scanner.nextLine().trim();
            try {
                if (rs.isEmpty()) {
                    System.out.println("Vui lòng không bỏ trống!");
                } else if (Double.parseDouble(rs) < 0) {
                    System.out.println("Vui lòng nhập số thực >= 0!");
                } else {
                    return Double.parseDouble(rs);
                }
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập số thực >= 0!");
            }
        }
    }

    // Nhập ngày giờ theo định dạng yyyy-MM-dd HH:mm
    public static LocalDateTime getDateTime(Scanner scanner, String suggest) {
        while (true) {
            System.out.print(suggest + " (yyyy-MM-dd HH:mm): ");
            String rs = scanner.nextLine().trim();
            try {
                return LocalDateTime.parse(rs, RoomBooking.FORMATTER);
            } catch (DateTimeParseException e) {
                System.out.println("Sai định dạng! Ví dụ đúng: 2026-12-24 14:00");
            }
        }
    }

    // Chọn 1 giá trị trong danh sách cho trước (loại phòng, trạng thái)
    public static String chooseOption(Scanner scanner, String title, String[] options) {
        System.out.println(title);
        for (int i = 0; i < options.length; i++) {
            System.out.println("  " + (i + 1) + ". " + options[i]);
        }
        while (true) {
            int choice = getInt(scanner, "Chọn (1-" + options.length + "): ");
            if (choice >= 1 && choice <= options.length) {
                return options[choice - 1];
            }
            System.out.println("Lựa chọn không hợp lệ!");
        }
    }
}
