package ss15ex01;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ProductManager productManager = new ProductManager();
        while (true) {
            System.out.println("********************PRODUCT MANAGEMENT****************\n" +
                    "1. Danh sách sản phẩm\n" +
                    "2. Thêm mới sản phẩm\n" +
                    "3. Cập nhật sản phẩm\n" +
                    "4. Xóa sản phẩm\n" +
                    "5. Tìm kiếm sản phẩm theo tên sản phẩm\n" +
                    "6. Sắp xếp sản phẩm theo giá tăng dần\n" +
                    "7. Thống kê số lượng sản phẩm theo danh mục\n" +
                    "8. Thoát");
            int choice = Validator.getInt(scanner, "Mời nhập lựa chọn : ");
            switch (choice) {
                case 1:
                    productManager.displayListProduct();
                    break;
                case 2:
                    productManager.addProduct(scanner);
                    break;
                case 3:
                    productManager.updateProduct(scanner);
                    break;
                case 4:
                    productManager.deleteProduct(scanner);
                    break;
                case 5:
                    productManager.searchProductByName(scanner);
                    break;
                case 6:
                    productManager.sortProductByPrice();
                    break;
                case 7:
                    productManager.countProductByCatalog();
                    break;
                case 8:
                    System.out.println("Tạm biệt !");
                    System.exit(0);
                default:
                    System.out.println("Lựa chọn từ 1 đến 8 !");
            }
        }
    }
}
