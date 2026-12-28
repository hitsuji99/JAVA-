package clinic;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.ParseException;
import java.time.LocalDateTime;
import java.util.Scanner;

public class AppointmentManagement {
    public void displayAllAppointments() throws SQLException {
        displayList(findAll());
    }
    public void addAppointment(Scanner sc ) throws SQLException {
        Appointment appointment = inputAppointment(sc);
        try (Connection connection = Database.getConnection()) {
            CallableStatement callableStatement = connection.prepareCall("call add_appointment(?,?,?,?,?,?)}");
            callableStatement.setString(1, appointment.getPatientName());
            callableStatement.setString(2, appointment.getDoctorName());
            callableStatement.setTimestamp(3, Timestamp.valueOf(appointment.getAppointmentTime()));
            callableStatement.setTimestamp(4, Timestamp.valueOf(appointment.getBookingDate()));
            callableStatement.setInt(5, appointment.getDurationMinutes());
            callableStatement.setString(6, appointment.getStatus());
            boolean result = callableStatement.executeUpdate() > 0;
            if (result) {
                System.out.println("Thêm mới thành công !");

            }  else {
                System.out.println("Thêm mới thất bại !");
            }

        }
    }
    public void updateAppointment(Scanner sc) throws SQLException {
        int id = Validator.getInt(sc, "Nhập mã lịch hẹn cần cập nhật : ");
        Appointment oldAppointment = findById(id);
        if (oldAppointment == null) {
            System.out.println("Không tìm thấy lịch hẹn có mã " + id + "!" );
             return;
        }
        System.out.println("Thông tin hiện tại :" );
         oldAppointment.display();
         System.out.println("nhập thông tin mới :");
            Appointment appointment = inputAppointment(sc);
            try (Connection connection = Database.getConnection()) {
                CallableStatement callableStatement = connection.prepareCall("call update_appointment(?,?,?,?,?)}");
                callableStatement.setInt(1, id);
                callableStatement.setString(2, appointment.getPatientName());
                callableStatement.setString(3, appointment.getDoctorName());
                callableStatement.setTimestamp(4, Timestamp.valueOf(appointment.getAppointmentTime()));
                callableStatement.setTimestamp(5, Timestamp.valueOf(appointment.getBookingDate()));
                callableStatement.setInt(6, appointment.getDurationMinutes());
                callableStatement.setString(7, appointment.getStatus());
                boolean result = callableStatement.executeUpdate() > 0;
                if (result) {
                    System.out.println("cap nhat thanh cong ! :");
                } else {
                    System.out.println("cap nhat that bai ! :");
                }
            }
    }
    public void deleteAppointment(Scanner sc) throws SQLException {
        int id = Validator.getInt(sc, "Nhap ma lich hen can xoa : ");
        Appointment appointment = findById(id);
        if (appointment == null) {
            System.out.println("Khong tim thay lich co ma : " + id + " ! ");
            return;
        }
        appointment.display();
        String confirm = Validator.getString(sc, "Ban co chac muon xoa lich hen nay ? (Y/N)  : ");
        if (confirm.equalsIgnoreCase("Y")) {
            System.out.println("Da huy thao tac xoa.");
            return;
        }
        try (Connection connection = Database.getConnection()) {
            CallableStatement callableStatement = connection.prepareCall("call delete_appointment(?)}");
            callableStatement.setInt(1, id);
            boolean result = callableStatement.executeUpdate() > 0;
            if (result) {
                System.out.println("Xoa thanh cong ! ");
            } else  {
                System.out.println("Xoa that bai ! ");
            }
        }
    }
    public void searchByPatientName(Scanner sc) throws SQLException {
        String search = validator.getString(sc, "Nhap ten benh nhan can tim : ");
        try (Connection connection = Database.getConnection()) {
            CallableStatement callableStatement =  connection.prepareCall("call search_by_patient_name(?)}");
            callableStatement.setString(1, search);
            displayList(getList(callableStatement));
        }
    }
    public void searchByDoctorName(Scanner sc) throws SQLException {
        String search = Validator.getString(sc, "Nhap ten bac si can tim : ");
        try (Connection connection = Database.getConnection()) {
            CallableStatement callableStatement = connection.prepareCall("call search_by_doctor_name(?)}");
            callableStatement.setString(1, search);
            displayList(getList(callableStatement));
        }
    }
    private  Appointment inputAppointment(Scanner sc) {
        Appointment appointment = new Appointment();
        appointment.setPatientName(Validator.getName(sc, "ten benh nhan: "));
        appointment.setDoctorName(Validator.getName(sc, "ten bac si: "));

        LocalDateTime bookingDate = Validator.getLocalDateTime(sc, "ten bac si: ");
    }
}
