package ss14ex04;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        BankManager bankManager = new BankManager();
        bankManager.transferFunds(1, 2, new BigDecimal("5000"));
    }
}
