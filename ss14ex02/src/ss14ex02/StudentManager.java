package ss14ex02;

import database.Database;

import java.sql.CallableStatement;
import java.sql.Connection;

public class StudentManager {

    public void updateStudent(Student student) {
        Connection connection = Database.getConnection();
        if (connection == null) {
            return;
        }
        try (CallableStatement callableStatement = connection.prepareCall("{call update_student(?,?,?)}")) {
            connection.setAutoCommit(false);
            callableStatement.setInt(1, student.getId());
            callableStatement.setString(2, student.getName());
            callableStatement.setInt(3, student.getAge());
            boolean rs = callableStatement.executeUpdate() > 0;
            if (rs) {
                connection.commit();
                System.out.println("Cập nhật thông tin sinh viên thành công.");
            } else {
                connection.rollback();
                System.out.println("Không tìm thấy sinh viên có id : " + student.getId());
            }
        } catch (Exception e) {
            Database.rollback(connection);
            System.out.println("Cập nhật thông tin sinh viên thất bại : " + e.getMessage());
        } finally {
            Database.close(connection);
        }
    }
}
