import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class Main {
    public static void main(String[] args) {
        List<Product> products = Arrays.asList(
                new Product("Bàn phím", 80.0),
                new Product("Chuột", 45.5),
                new Product("Màn hình", 250.0),
                new Product("Tai nghe", 99.0),
                new Product("Máy in", 180.0)
        );

        ProductProcessor processor = new ProductProcessorImpl();

        if (processor.hasExpensiveProduct(products)) {
            Predicate<Product> isExpensive = product -> product.getPrice() > 100;
            System.out.println("Các sản phẩm đắt tiền:");
            products.stream()
                    .filter(isExpensive)
                    .forEach(System.out::println);
        } else {
            System.out.println("Không có sản phẩm đắt tiền");
        }

        System.out.println("Tổng giá trị sản phẩm: " + processor.calculateTotalValue(products));

        System.out.println("Danh sách sản phẩm:");
        ProductProcessor.printProductList(products);
    }
}
