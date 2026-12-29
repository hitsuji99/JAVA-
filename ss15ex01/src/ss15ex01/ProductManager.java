package ss15ex01;

import database.Database;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.Date;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class ProductManager {

    public void displayListProduct() {
        Connection connection = Database.getConnection();
        if (connection == null) {
            return;
        }
        try {
            displayProducts(getAllProducts(connection), "Danh sách sản phẩm", "Danh sách sản phẩm trống !");
        } catch (Exception e) {
            System.out.println("Lấy dữ liệu thất bại : " + e.getMessage());
        } finally {
            Database.close(connection);
        }
    }

    public void addProduct(Scanner scanner) {
        Connection connection = Database.getConnection();
        if (connection == null) {
            return;
        }
        try {
            Product product = inputProduct(scanner, connection, 0);
            connection.setAutoCommit(false);
            try (CallableStatement callableStatement = connection.prepareCall("{call add_product(?,?,?,?,?,?)}")) {
                setProductData(callableStatement, 1, product);
                callableStatement.executeUpdate();
            }
            connection.commit();
            System.out.println("Thêm sản phẩm thành công !");
        } catch (Exception e) {
            rollback(connection);
            System.out.println("Thêm sản phẩm thất bại : " + e.getMessage());
        } finally {
            Database.close(connection);
        }
    }

    public void updateProduct(Scanner scanner) {
        int id = Validator.getInt(scanner, "Nhập mã sản phẩm cần cập nhật : ");
        Connection connection = Database.getConnection();
        if (connection == null) {
            return;
        }
        try {
            Product oldProduct = findById(connection, id);
            if (oldProduct == null) {
                System.out.println("Không tìm thấy sản phẩm có mã : " + id);
                return;
            }
            oldProduct.display();
            Product product = inputProduct(scanner, connection, id);
            connection.setAutoCommit(false);
            int rows;
            try (CallableStatement callableStatement = connection.prepareCall("{call update_product(?,?,?,?,?,?,?)}")) {
                callableStatement.setInt(1, id);
                setProductData(callableStatement, 2, product);
                rows = callableStatement.executeUpdate();
            }
            if (rows > 0) {
                connection.commit();
                System.out.println("Cập nhật sản phẩm thành công !");
            } else {
                connection.rollback();
                System.out.println("Cập nhật sản phẩm thất bại !");
            }
        } catch (Exception e) {
            rollback(connection);
            System.out.println("Cập nhật sản phẩm thất bại : " + e.getMessage());
        } finally {
            Database.close(connection);
        }
    }

    public void deleteProduct(Scanner scanner) {
        int id = Validator.getInt(scanner, "Nhập mã sản phẩm cần xóa : ");
        Connection connection = Database.getConnection();
        if (connection == null) {
            return;
        }
        try {
            Product product = findById(connection, id);
            if (product == null) {
                System.out.println("Không tìm thấy sản phẩm có mã : " + id);
                return;
            }
            product.display();
            if (!Validator.getConfirm(scanner, "Bạn có chắc chắn muốn xóa sản phẩm này (Y/N) : ")) {
                System.out.println("Đã hủy xóa sản phẩm !");
                return;
            }
            connection.setAutoCommit(false);
            int rows;
            try (CallableStatement callableStatement = connection.prepareCall("{call delete_product(?)}")) {
                callableStatement.setInt(1, id);
                rows = callableStatement.executeUpdate();
            }
            if (rows > 0) {
                connection.commit();
                System.out.println("Xóa sản phẩm thành công !");
            } else {
                connection.rollback();
                System.out.println("Xóa sản phẩm thất bại !");
            }
        } catch (Exception e) {
            rollback(connection);
            System.out.println("Xóa sản phẩm thất bại : " + e.getMessage());
        } finally {
            Database.close(connection);
        }
    }

    public void searchProductByName(Scanner scanner) {
        String search = Validator.getString(scanner, "Nhập tên sản phẩm cần tìm : ", 100);
        Connection connection = Database.getConnection();
        if (connection == null) {
            return;
        }
        try (CallableStatement callableStatement = connection.prepareCall("{call search_product_by_name(?)}")) {
            callableStatement.setString(1, search);
            displayProducts(readProducts(callableStatement), "Kết quả tìm kiếm với tên : " + search,
                    "Không tìm thấy sản phẩm nào có tên chứa : " + search);
        } catch (Exception e) {
            System.out.println("Tìm kiếm thất bại : " + e.getMessage());
        } finally {
            Database.close(connection);
        }
    }

    public void sortProductByPrice() {
        Connection connection = Database.getConnection();
        if (connection == null) {
            return;
        }
        try {
            List<Product> products = getAllProducts(connection);
            products.sort(Comparator.comparing(Product::getProductPrice));
            displayProducts(products, "Danh sách sản phẩm theo giá tăng dần", "Danh sách sản phẩm trống !");
        } catch (Exception e) {
            System.out.println("Sắp xếp thất bại : " + e.getMessage());
        } finally {
            Database.close(connection);
        }
    }

    public void countProductByCatalog() {
        Connection connection = Database.getConnection();
        if (connection == null) {
            return;
        }
        try (CallableStatement callableStatement = connection.prepareCall("{call count_product_by_catalog()}")) {
            ResultSet resultSet = callableStatement.executeQuery();
            boolean isEmpty = true;
            while (resultSet.next()) {
                isEmpty = false;
                System.out.printf("| Danh mục : %s | Số lượng : %d |\n",
                        resultSet.getString("Product_catalog"), resultSet.getInt("Product_count"));
            }
            if (isEmpty) {
                System.out.println("Danh sách sản phẩm trống !");
            }
        } catch (Exception e) {
            System.out.println("Thống kê thất bại : " + e.getMessage());
        } finally {
            Database.close(connection);
        }
    }

    private Product inputProduct(Scanner scanner, Connection connection, int id) throws SQLException {
        Product product = new Product();
        product.setProductId(id);
        product.setProductName(inputName(scanner, connection, id));
        product.setProductPrice(Validator.getPrice(scanner, "Nhập giá sản phẩm : "));
        product.setProductTitle(Validator.getString(scanner, "Nhập tiêu đề sản phẩm : ", 200));
        product.setProductCreated(Validator.getLocalDate(scanner, "Nhập ngày tạo sản phẩm (dd/MM/yyyy) : "));
        product.setProductCatalog(inputCatalog(scanner, connection));
        product.setProductStatus(Validator.getStatus(scanner, "Nhập trạng thái sản phẩm (1: Hoạt động, 0: Không hoạt động) : "));
        return product;
    }

    private String inputName(Scanner scanner, Connection connection, int id) throws SQLException {
        while (true) {
            String name = Validator.getString(scanner, "Nhập tên sản phẩm : ", 100);
            if (!isNameExists(connection, name, id)) {
                return name;
            }
            System.out.println("Tên sản phẩm đã tồn tại !");
        }
    }

    private String inputCatalog(Scanner scanner, Connection connection) throws SQLException {
        while (true) {
            String catalog = Validator.getString(scanner, "Nhập danh mục sản phẩm : ", 100);
            if (isCatalogExists(connection, catalog)
                    || Validator.getConfirm(scanner, "Danh mục chưa tồn tại, bạn có muốn tạo danh mục mới (Y/N) : ")) {
                return catalog;
            }
        }
    }

    private boolean isNameExists(Connection connection, String name, int id) throws SQLException {
        try (CallableStatement callableStatement = connection.prepareCall("{call check_product_name_exists(?,?,?)}")) {
            callableStatement.setString(1, name);
            callableStatement.setInt(2, id);
            callableStatement.registerOutParameter(3, Types.BIT);
            callableStatement.execute();
            return callableStatement.getBoolean(3);
        }
    }

    private boolean isCatalogExists(Connection connection, String catalog) throws SQLException {
        try (CallableStatement callableStatement = connection.prepareCall("{call check_catalog_exists(?,?)}")) {
            callableStatement.setString(1, catalog);
            callableStatement.registerOutParameter(2, Types.BIT);
            callableStatement.execute();
            return callableStatement.getBoolean(2);
        }
    }

    private Product findById(Connection connection, int id) throws SQLException {
        try (CallableStatement callableStatement = connection.prepareCall("{call find_product_by_id(?)}")) {
            callableStatement.setInt(1, id);
            List<Product> products = readProducts(callableStatement);
            return products.isEmpty() ? null : products.get(0);
        }
    }

    private List<Product> getAllProducts(Connection connection) throws SQLException {
        try (CallableStatement callableStatement = connection.prepareCall("{call get_all_products()}")) {
            return readProducts(callableStatement);
        }
    }

    private List<Product> readProducts(CallableStatement callableStatement) throws SQLException {
        List<Product> products = new ArrayList<>();
        ResultSet resultSet = callableStatement.executeQuery();
        while (resultSet.next()) {
            Product product = new Product();
            product.setProductId(resultSet.getInt("Product_Id"));
            product.setProductName(resultSet.getString("Product_Name"));
            product.setProductPrice(resultSet.getFloat("Product_Price"));
            product.setProductTitle(resultSet.getString("Product_Title"));
            product.setProductCreated(resultSet.getDate("Product_created").toLocalDate());
            product.setProductCatalog(resultSet.getString("Product_catalog"));
            product.setProductStatus(resultSet.getBoolean("Product_Status"));
            products.add(product);
        }
        return products;
    }

    private void setProductData(CallableStatement callableStatement, int start, Product product) throws SQLException {
        callableStatement.setString(start, product.getProductName());
        callableStatement.setFloat(start + 1, product.getProductPrice());
        callableStatement.setString(start + 2, product.getProductTitle());
        callableStatement.setDate(start + 3, Date.valueOf(product.getProductCreated()));
        callableStatement.setString(start + 4, product.getProductCatalog());
        callableStatement.setBoolean(start + 5, product.isProductStatus());
    }

    private void displayProducts(List<Product> products, String title, String emptyMessage) {
        if (products.isEmpty()) {
            System.out.println(emptyMessage);
            return;
        }
        System.out.println(title);
        for (Product product : products) {
            product.display();
        }
    }

    private void rollback(Connection connection) {
        try {
            if (!connection.getAutoCommit()) {
                Database.rollback(connection);
            }
        } catch (SQLException e) {
            System.out.println("Rollback thất bại : " + e.getMessage());
        }
    }
}
