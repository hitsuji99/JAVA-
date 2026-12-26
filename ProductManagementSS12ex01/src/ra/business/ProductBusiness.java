package ra.business;

import ra.entity.Product;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class ProductBusiness {
    private final List<Product> products = new ArrayList<>();

    public void addProduct(Scanner scanner) {
        Product product = new Product();
        inputProduct(product, scanner);
        products.add(product);
        System.out.println("Thêm sản phẩm thành công.");
    }

    public void displayProducts() {
        if (products.isEmpty()) {
            System.out.println("Danh sách sản phẩm trống.");
            return;
        }
        products.forEach(System.out::println);
    }

    public void updateProduct(Scanner scanner) {
        int id = inputProductId(scanner, "Nhập mã sản phẩm cần cập nhật: ");
        Product product = findById(id);
        if (product == null) {
            System.out.println("Không tìm thấy sản phẩm có mã " + id + ".");
            return;
        }
        System.out.println("Thông tin hiện tại: " + product);
        inputProduct(product, scanner);
        System.out.println("Cập nhật sản phẩm thành công.");
    }

    public void deleteProduct(Scanner scanner) {
        int id = inputProductId(scanner, "Nhập mã sản phẩm cần xóa: ");
        if (products.removeIf(product -> product.getProductId() == id)) {
            System.out.println("Xóa sản phẩm thành công.");
        } else {
            System.out.println("Không tìm thấy sản phẩm có mã " + id + ".");
        }
    }

    public void searchByName(Scanner scanner) {
        System.out.print("Nhập tên sản phẩm cần tìm: ");
        String keyword = scanner.nextLine().trim().toLowerCase();
        List<Product> result = new ArrayList<>();
        for (Product product : products) {
            if (product.getProductName().toLowerCase().contains(keyword)) {
                result.add(product);
            }
        }
        if (result.isEmpty()) {
            System.out.println("Không tìm thấy sản phẩm phù hợp.");
            return;
        }
        result.forEach(System.out::println);
    }

    public void sortByPriceAscending() {
        products.sort(Comparator.comparing(Product::getPrice));
        displayProducts();
    }

    public void sortByQuantityDescending() {
        products.sort(Comparator.comparing(Product::getQuantity).reversed());
        displayProducts();
    }

    private void inputProduct(Product product, Scanner scanner) {
        product.inputData(scanner);
        while (isDuplicateName(product)) {
            System.out.println("Lỗi: Tên sản phẩm đã tồn tại, vui lòng nhập tên khác.");
            product.inputProductName(scanner);
        }
    }

    private boolean isDuplicateName(Product product) {
        return products.stream()
                .anyMatch(other -> other.getProductId() != product.getProductId()
                        && other.getProductName().equalsIgnoreCase(product.getProductName()));
    }

    private Product findById(int id) {
        for (Product product : products) {
            if (product.getProductId() == id) {
                return product;
            }
        }
        return null;
    }

    private int inputProductId(Scanner scanner, String message) {
        while (true) {
            System.out.print(message);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Lỗi: Mã sản phẩm phải là số nguyên.");
            }
        }
    }
}