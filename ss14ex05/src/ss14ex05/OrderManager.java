package ss14ex05;

import database.Database;

import java.math.BigDecimal;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;

public class OrderManager {

    public void placeOrder(int customerId, BigDecimal totalAmount, int productId, int quantity) {
        if (quantity <= 0) {
            System.out.println("Số lượng đặt phải lớn hơn 0 !");
            return;
        }
        Connection connection = Database.getConnection();
        if (connection == null) {
            return;
        }
        try {
            connection.setAutoCommit(false);
            Product product = getProductById(connection, productId);
            if (product == null) {
                connection.rollback();
                System.out.println("Sản phẩm không tồn tại !");
            } else if (product.getStock() < quantity) {
                connection.rollback();
                System.out.println("Không đủ hàng trong kho !");
            } else {
                addOrder(connection, customerId, totalAmount, productId, quantity);
                saveStockProduct(connection, productId, product.getStock() - quantity);
                connection.commit();
                System.out.println("Đặt hàng thành công !");
            }
        } catch (Exception e) {
            Database.rollback(connection);
            System.out.println("Đặt hàng thất bại : " + e.getMessage());
        } finally {
            Database.close(connection);
        }
    }

    private Product getProductById(Connection connection, int productId) throws SQLException {
        try (CallableStatement callableStatement = connection.prepareCall("{call getProductById(?)}")) {
            callableStatement.setInt(1, productId);
            ResultSet resultSet = callableStatement.executeQuery();
            if (resultSet.next()) {
                Product product = new Product();
                product.setId(resultSet.getInt("id"));
                product.setProductName(resultSet.getString("product_name"));
                product.setStock(resultSet.getInt("stock"));
                return product;
            }
        }
        return null;
    }

    private void addOrder(Connection connection, int customerId, BigDecimal totalAmount, int productId, int quantity) throws SQLException {
        try (CallableStatement callableStatement = connection.prepareCall("{call place_order(?,?,?,?)}")) {
            callableStatement.setInt(1, customerId);
            callableStatement.setBigDecimal(2, totalAmount);
            callableStatement.setInt(3, productId);
            callableStatement.setInt(4, quantity);
            callableStatement.executeUpdate();
        }
    }

    private void saveStockProduct(Connection connection, int productId, int stock) throws SQLException {
        try (CallableStatement callableStatement = connection.prepareCall("{call saveStockProduct(?,?)}")) {
            callableStatement.setInt(1, productId);
            callableStatement.setInt(2, stock);
            callableStatement.executeUpdate();
        }
    }
}
