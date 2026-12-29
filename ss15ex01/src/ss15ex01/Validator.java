package ss15ex01;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;
import java.util.Scanner;

public class Validator {
    public static String getString(Scanner scanner, String suggest, int maxLength) {
        do {
            System.out.println(suggest);
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                System.out.println("Không được để trống !");
            } else if (input.length() > maxLength) {
                System.out.println("Không được vượt quá " + maxLength + " ký tự !");
            } else {
                return input;
            }
        } while (true);
    }

    public static int getInt(Scanner scanner, String suggest) {
        do {
            String input = getString(scanner, suggest, 100);
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập số nguyên !");
            }
        } while (true);
    }

    public static float getPrice(Scanner scanner, String suggest) {
        do {
            String input = getString(scanner, suggest, 100);
            try {
                float price = Float.parseFloat(input);
                if (price > 0 && !Float.isInfinite(price)) {
                    return price;
                }
                System.out.println("Giá sản phẩm phải lớn hơn 0 và không quá lớn !");
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập số !");
            }
        } while (true);
    }

    public static LocalDate getLocalDate(Scanner scanner, String suggest) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);
        do {
            String input = getString(scanner, suggest, 100);
            try {
                return LocalDate.parse(input, formatter);
            } catch (Exception e) {
                System.out.println("Ngày không hợp lệ, vui lòng nhập theo dạng dd/MM/yyyy !");
            }
        } while (true);
    }

    public static boolean getStatus(Scanner scanner, String suggest) {
        do {
            String input = getString(scanner, suggest, 100);
            if (input.equals("1")) {
                return true;
            }
            if (input.equals("0")) {
                return false;
            }
            System.out.println("Chỉ được nhập 1 hoặc 0 !");
        } while (true);
    }

    public static boolean getConfirm(Scanner scanner, String suggest) {
        do {
            String input = getString(scanner, suggest, 100);
            if (input.equalsIgnoreCase("Y")) {
                return true;
            }
            if (input.equalsIgnoreCase("N")) {
                return false;
            }
            System.out.println("Chỉ được nhập Y hoặc N !");
        } while (true);
    }
}
