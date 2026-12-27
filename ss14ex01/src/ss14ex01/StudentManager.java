package ss14ex01;

import database.Database;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.util.List;

public class StudentManager {

    public void addStudents(List<Student> students) {
        Connection connection = Database.getConnection();
        if (connection == null) {
            return;
        }
        try (CallableStatement callableStatement = connection.prepareCall("{call add_students(?,?)}")) {
            connection.setAutoCommit(false);
            for (Student student : students) {
                callableStatement.setString(1, student.getName());
                callableStatement.setInt(2, student.getAge());
                callableStatement.executeUpdate();
            }
            connection.commit();
            System.out.println("Đã thêm sinh viên thành công.");
        } catch (Exception e) {
            Database.rollback(connection);
            System.out.println("Thêm sinh viên thất bại : " + e.getMessage());
        } finally {
            Database.close(connection);
        }
    }
}
