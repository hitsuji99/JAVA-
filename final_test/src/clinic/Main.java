package clinic;

import java.sql.SQLException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AppointmentManagement appointmentManagement = new AppointmentManagement();
        while (true) {
            showMenu();
            int choice = Validator.getInt(sc, "moi nhap lua chon : ");
            try {
                switch (choice) {
                    case 1:
                        appointmentManagement.displayAllAppointments();
                        break;
                    case 2:
                        appointmentManagement.addAppointment(sc);
                        break;
                    case 3:
                        appointmentManagement.updateAppointment(sc);
                        break;
                    case 4:
                        appointmentManagement.deleteAppointment(sc);
                        break;
                    case 5:
                        appointmentManagement.searchByPatientName(sc);
                        break;
                    case 6:
                        appointmentManagement.searchByDoctorName(sc);
                        break;
                    case 7:
                        System.out.println("da thoat chuong trinh.");
                        sc.close();
                        return;
                    default:
                        System.out.println("vui long chon tu 1 den 7.");
                }
            } catch (SQLException e) {
                System.out.println("loi co so du lieu" + e.getMessage());
            }
        }
    }
    private static void showMenu() {
        System.out.println("\n=====================================================");
    System.out.println("CLINIC APPOINTMENTS MANAGEMENT");
    System.out.println("===================================================");
        System.out.println("1 danh sach tat ca lich hen kham");
        System.out.println("2 them moi lich hen kham");
        System.out.println("3 cap nhat thong tin hen lich kham");
        System.out.println("4 xoa lich hen kham");
        System.out.println("5 tim kiem lich hen kham theo ten benh nhan");
        System.out.println("6 tim kiem lich hen kham theo ten bac si");
        System.out.println("7 thoat chuong trinh");

    }
}
