package ex04;

public class ex04 {
    public static void main(String[] args) {
        // khai bao va khoi tao 2 bien so nguyen
        int a = 10;
        int b = 5;
        // thuc hien cac phep toan
        int sum = a + b; // tinh tong
        int difference = a - b; // tinh hieu
        int product = a * b; // tinh tich
        int quotient = a / b; // tinh thuong
        int remainder = a % b; // tinh phan du

        // in ket qua ra man hinh
        System.out.printf("Gia tri a: %d%n", a);
        System.out.printf("Gia tri b: %d%n", b);
        System.out.printf("tong cua a va b: %d%n", sum);
        System.out.printf("hieu cua a va b: %d%n", difference);
        System.out.printf("tich cua a va b: %d%n", product);
        System.out.printf("thuong cua a chia cho b: %d%n", quotient);
        System.out.printf("phan du khi chia a cho b: %d%n", remainder);

    }
}
