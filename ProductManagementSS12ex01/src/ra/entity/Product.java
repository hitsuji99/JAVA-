package ra.entity;

import java.util.Scanner;

public class Product {
    private static int nextId = 1;

    private int productId;
    private String productName;
    private float price;
    private String category;
    private int quantity;

    public Product() {
        this.productId = nextId++;
    }

    public Product(int productId, String productName, float price, String category, int quantity) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.category = category;
        this.quantity = quantity;
        nextId = Math.max(nextId, productId + 1);
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public float getPrice() {
        return price;
    }

    public void setPrice(float price) {
        this.price = price;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void inputData(Scanner scanner) {
        inputProductName(scanner);
        inputPrice(scanner);
        inputCategory(scanner);
        inputQuantity(scanner);
    }

    public void inputProductName(Scanner scanner) {
        while (true) {
            System.out.print("Nhập tên sản phẩm (10-50 ký tự): ");
            String input = scanner.nextLine().trim();
            if (input.length() >= 10 && input.length() <= 50) {
                this.productName = input;
                return;
            }
            System.out.println("Lỗi: Tên sản phẩm phải có từ 10 đến 50 ký tự.");
        }
    }

    private void inputPrice(Scanner scanner) {
        while (true) {
            System.out.print("Nhập giá sản phẩm (lớn hơn 0): ");
            try {
                float input = Float.parseFloat(scanner.nextLine().trim());
                if (input > 0 && Float.isFinite(input)) {
                    this.price = input;
                    return;
                }
                System.out.println("Lỗi: Giá sản phẩm phải lớn hơn 0.");
            } catch (NumberFormatException e) {
                System.out.println("Lỗi: Giá sản phẩm phải là số thực.");
            }
        }
    }

    private void inputCategory(Scanner scanner) {
        while (true) {
            System.out.print("Nhập loại sản phẩm (tối đa 200 ký tự): ");
            String input = scanner.nextLine().trim();
            if (!input.isEmpty() && input.length() <= 200) {
                this.category = input;
                return;
            }
            System.out.println("Lỗi: Loại sản phẩm không được để trống và tối đa 200 ký tự.");
        }
    }

    private void inputQuantity(Scanner scanner) {
        while (true) {
            System.out.print("Nhập số lượng tồn kho (từ 0 trở lên): ");
            try {
                int input = Integer.parseInt(scanner.nextLine().trim());
                if (input >= 0) {
                    this.quantity = input;
                    return;
                }
                System.out.println("Lỗi: Số lượng tồn kho phải lớn hơn hoặc bằng 0.");
            } catch (NumberFormatException e) {
                System.out.println("Lỗi: Số lượng tồn kho phải là số nguyên.");
            }
        }
    }

    @Override
    public String toString() {
        return String.format("Mã: %d | Tên: %s | Giá: %.2f | Loại: %s | Số lượng: %d",
                productId, productName, price, category, quantity);
    }
}