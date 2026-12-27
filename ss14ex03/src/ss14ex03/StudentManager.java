package ss14ex03;

import database.Database;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.util.Scanner;

public class StudentManager {

    public void deleteStudentsByAge(Scanner scanner) {
        int age = Validator.getInt(scanner, "Nhập tuổi để xóa những học sinh có độ tuổi nhỏ hơn : ");
        Connection connection = Database.getConnection();
        if (connection == null) {
            return;
        }
        try (CallableStatement callableStatement = connection.prepareCall("{call delete_students_by_age(?)}")) {
            connection.setAutoCommit(false);
            callableStatement.setInt(1, age);
            int rs = callableStatement.executeUpdate();
            connection.commit();
            if (rs == 0) {
                System.out.println("Không tìm thấy học sinh nào có tuổi nhỏ hơn : " + age);
            } else {
                System.out.println("Xóa thành công " + rs + " học sinh có tuổi nhỏ hơn : " + age);
            }
        } catch (Exception e) {
            Database.rollback(connection);
            System.out.println("Xóa học sinh thất bại : " + e.getMessage());
        } finally {
            Database.close(connection);
        }
    }
}
