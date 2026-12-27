package ss14ex06;

import database.Database;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.Types;

public class EmployeeProjectManager {

    public void assignEmployeeToProject(int employeeId, int projectId) {
        Connection connection = Database.getConnection();
        if (connection == null) {
            return;
        }
        try (CallableStatement callableStatement = connection.prepareCall("{call assign_employee_to_project(?,?,?)}")) {
            connection.setAutoCommit(false);
            callableStatement.setInt(1, employeeId);
            callableStatement.setInt(2, projectId);
            callableStatement.registerOutParameter(3, Types.VARCHAR);
            callableStatement.execute();
            String result = callableStatement.getString(3);
            if (result.equals("Gán nhân viên vào dự án thành công !")) {
                connection.commit();
            } else {
                connection.rollback();
            }
            System.out.println(result);
        } catch (Exception e) {
            Database.rollback(connection);
            System.out.println("Gán nhân viên vào dự án thất bại : " + e.getMessage());
        } finally {
            Database.close(connection);
        }
    }
}
