import java.util.Scanner;

public class ss2ex01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("nhap 1 so nguyen:");
        int n = sc.nextInt();
   // kiem tra so chan le
        if (n == 0) {
            System.out.println("so khong phai so chan cung khong phai so le");
        }else if (n % 2 == 0) {
            System.out.printf("So %d la so chan.%n", n);
        }else  {
            System.out.printf("So %d la so le.%n", n);
        }
        // dong scaner
        sc.close();

    }
}