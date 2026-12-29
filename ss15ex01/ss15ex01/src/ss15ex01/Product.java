package ss15ex01;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Product {
    private int productId;
    private String productName;
    private float productPrice;
    private String productTitle;
    private LocalDate productCreated;
    private String productCatalog;
    private boolean productStatus;

    public Product() {
    }

    public Product(int productId, String productName, float productPrice, String productTitle, LocalDate productCreated, String productCatalog, boolean productStatus) {
        this.productId = productId;
        this.productName = productName;
        this.productPrice = productPrice;
        this.productTitle = productTitle;
        this.productCreated = productCreated;
        this.productCatalog = productCatalog;
        this.productStatus = productStatus;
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

    public float getProductPrice() {
        return productPrice;
    }

    public void setProductPrice(float productPrice) {
        this.productPrice = productPrice;
    }

    public String getProductTitle() {
        return productTitle;
    }

    public void setProductTitle(String productTitle) {
        this.productTitle = productTitle;
    }

    public LocalDate getProductCreated() {
        return productCreated;
    }

    public void setProductCreated(LocalDate productCreated) {
        this.productCreated = productCreated;
    }

    public String getProductCatalog() {
        return productCatalog;
    }

    public void setProductCatalog(String productCatalog) {
        this.productCatalog = productCatalog;
    }

    public boolean isProductStatus() {
        return productStatus;
    }

    public void setProductStatus(boolean productStatus) {
        this.productStatus = productStatus;
    }

    public void display() {
        System.out.printf("| Mã : %d | Tên : %s | Giá : %,.2f | Tiêu đề : %s | Ngày tạo : %s | Danh mục : %s | Trạng thái : %s |\n",
                productId, productName, productPrice, productTitle,
                productCreated.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")),
                productCatalog, productStatus ? "Hoạt động" : "Không hoạt động");
    }
}
