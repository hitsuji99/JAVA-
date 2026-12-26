import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Product> products = Arrays.asList(
                new Product("Bàn phím", 80.0),
                new Product("Chuột", 45.5),
                new Product("Màn hình", 250.0),
                new Product("Tai nghe", 99.0)
        );

        ProductProcessor processor = new ProductProcessorImpl();

        System.out.println("Danh sách sản phẩm:");
        ProductProcessor.printProductList(products);

        if (processor.hasExpensiveProduct(products)) {
            System.out.println("Có sản phẩm giá lớn hơn 100.");
        } else {
            System.out.println("Không có sản phẩm nào giá lớn hơn 100.");
        }

        System.out.println("Tổng giá trị sản phẩm: " + processor.calculateTotalValue(products));
    }
}
