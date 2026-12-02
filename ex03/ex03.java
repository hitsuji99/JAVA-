package ex03;

import java.util.Scanner;

public class ex03 {
    public static void main(String[] args) {
        //khai bao bien
        double radius;
        double area;
        // tao doi tuong scanner de nhap du lieu tu nguoi dung
        Scanner scanner = new Scanner(System.in);
        // yeu cau nguoi dung nhap ban kinh
        System.out.print("Nhập bán kính của hình tròn: ");
        radius = scanner.nextDouble();

        // tinh dien tich hinh tron
        area = Math.PI * radius * radius; // cong thuc tinh dien tich

        // hien thi ket qua ra man hinh
        System.out.printf("Diện tích hình tròn có bán kính %.2f là: %.2f%n", radius, area);
        // dong scanner
        scanner.close();
    }
}
