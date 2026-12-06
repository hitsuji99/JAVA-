import java.util.Scanner;

public class ss04ex02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập kích thước của mảng: ");
        int size = sc.nextInt();
        int [] array = new int[size];

        System.out.println("Nhập các giá trị cho mảng:");
        for (int i = 0; i < size; i++) {
            System.out.print("Giá trị thứ " + (i + 1) + ": ");
            array[i] = sc.nextInt();
        }
        // tinh tong
        int sum = 0;
        for (int value : array) {
            sum += value;
        }
        System.out.println("Tổng các phần tử trong mảng: " + sum);
    }
}
