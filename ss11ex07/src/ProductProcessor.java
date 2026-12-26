import java.util.List;

public interface ProductProcessor {
    double calculateTotalValue(List<Product> products);

    default boolean hasExpensiveProduct(List<Product> products) {
        return products.stream().anyMatch(product -> product.getPrice() > 100);
    }

    static void printProductList(List<Product> products) {
        products.forEach(System.out::println);
    }
}
