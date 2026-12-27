package ss14ex05;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        OrderManager orderManager = new OrderManager();
        orderManager.placeOrder(1, new BigDecimal("30000000"), 2, 5);
    }
}
