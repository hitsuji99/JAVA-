import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;
import java.util.Scanner;

public class Validator {
    public static String getString(Scanner scanner , String suggest) {
        do {
            System.out.println(suggest);
            String input = scanner.nextLine();
            if(input.isBlank()){
                System.out.println("Không được để trống, vui lòng nhập lại.");
            }else {
                return input;
            }
        }while(true) ;
    }

    public static LocalDateTime getDateTime(Scanner scanner , String suggest) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-uuuu HH:mm").withResolverStyle(ResolverStyle.STRICT);
        do {
            System.out.println(suggest);
            String input = scanner.nextLine();
            try {
                return LocalDateTime.parse(input,formatter);
            }catch (Exception e) {
                System.out.println("Ngày không hợp lệ, vui lòng nhập lại.");
            }
        }while (true);
    }
    public static LocalDateTime getDate(Scanner scanner , String suggest) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-uuuu HH:mm").withResolverStyle(ResolverStyle.STRICT);
        do {
            System.out.println(suggest);
            String input = scanner.nextLine();
            try {
                return LocalDateTime.parse(input+ " 00:00",formatter);
            }catch (Exception e) {
                System.out.println("Ngày không hợp lệ, vui lòng nhập lại.");
            }
        }while (true);
    }
}
