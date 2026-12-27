package ss14ex04;

import database.Database;

import java.math.BigDecimal;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.Types;

public class BankManager {

    public void transferFunds(int fromId, int toId, BigDecimal amount) {
        Connection connection = Database.getConnection();
        if (connection == null) {
            return;
        }
        try (CallableStatement callableStatement = connection.prepareCall("{call transfer_funds(?,?,?,?)}")) {
            connection.setAutoCommit(false);
            callableStatement.setInt(1, fromId);
            callableStatement.setInt(2, toId);
            callableStatement.setBigDecimal(3, amount);
            callableStatement.registerOutParameter(4, Types.VARCHAR);
            callableStatement.execute();
            String result = callableStatement.getString(4);
            if (result.equals("Chuyển tiền thành công !")) {
                connection.commit();
            } else {
                connection.rollback();
            }
            System.out.println(result);
        } catch (Exception e) {
            Database.rollback(connection);
            System.out.println("Chuyển tiền thất bại : " + e.getMessage());
        } finally {
            Database.close(connection);
        }
    }
}
