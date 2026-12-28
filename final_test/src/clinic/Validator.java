package clinic;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;
import java.util.Scanner;

public class Validator {
    public static String getString(Scanner sc, String suggest) {
        do {
            System.out.print(suggest);
            String input = sc.nextLine().trim();
            if (input.isEmpty()) {
                System.out.println("không được để trống !");
            } else if (input.length() > 100) {

                System.out.println("Tối đa 100 ký tự !");
            } else {
                return input;
            }
        } while (true);
    }

    public static String getName(Scanner sc, String suggest) {
        do {
            String input = getString(sc, suggest);
            if (input.matches(".*[0-9].*")) {
                System.out.println("Tên không được chứa số !");
            } else  {
                return input;
            }
        } while (true);
    }
    public static int getInt(Scanner sc, String suggest) {
        do {
            String input = getString(sc, suggest);
            try {
               int number = Integer.parseInt(input);
                if (number > 0 ) {
                    return number;
                }
                System.out.println("Vui lòng nhập số nguyên lớn hơn 0 !");
            } catch (
                    NumberFormatException e) {
                System.out.println("Vui lòng nhập số nguyên lớn hơn 0 !");
            }
        } while (true);
    }
    public static LocalDateTime getLocalDateTime(Scanner sc, String suggest) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/uuuu HH:mm").withResolverStyle(ResolverStyle.STRICT);
        do {
            String input = getString(sc, suggest);
            try {
               return LocalDateTime.parse(input, formatter);
            } catch (Exception e) {
                System.out.println("Ngày giờ không hợp lệ ! Ví dụ đúng : 05/01/2027 9:30") ;
            }
        } while (true);
    }
    public static String getStatus(Scanner sc) {
        do {
            int choice = getInt(sc, "Trạng thái (1.Scheduled 2.Completed 3.Cancelled) :");
            switch (choice) {
                case 1:
                    return "Scheduled";
                case 2:
                    return "Completed";
                case 3:
                    return "Cancelled";
                default:
                    System.out.println("Vui lòng chọn từ 1 đến 3 !");
            }
            } while (true);
        }
    }
