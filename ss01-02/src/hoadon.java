import java.util.Scanner;

public class hoadon  {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
//        -- nhap du lieu--
        System.out.println("-- nhap thong tin hoa don --");
        System.out.print("-- nhap ten khach hang --");
        String tenKhachHang = sc.nextLine();
        System.out.print("-- nhap ten san pham --");
        String tensanPham = sc.nextLine();
        System.out.print("-- nhap gia san pham --");
        double giasanPham = Double.parseDouble(sc.nextLine());
        System.out.print("-- nhap so luong mua --");
        int soLuong = Integer.parseInt(sc.nextLine());
        System.out.print("-- khach co the thanh vien ? (true/fale) --");
        boolean laThanhVien = Boolean.parseBoolean(sc.nextLine());
//        -- tinh toan --
        final double TY_LE_GIAM = 0.10;
        final double TY_LE_VAT = 0.08;
        double thanhTien = giasanPham * soLuong;
//        toan tu so hoc
        double giamGia = laThanhVien ? thanhTien * TY_LE_GIAM : 0;
        double tienVat = thanhTien * TY_LE_VAT;
        double tongThanhToan = thanhTien - giasanPham + tienVat;
//        -- xuat hoa don
        System.out.println("================ HÓA ĐƠN ================");
        System.out.println("Khách hàng: " + tenKhachHang);
        System.out.println("Sản phẩm  : " + tensanPham);
        System.out.println("Số lượng  : " + soLuong);
        System.out.printf("Đơn giá   : %,.2f VND%n", giasanPham);
        System.out.printf("Thành tiền: %,.2f VND%n", thanhTien);
        System.out.printf("Giảm giá thành viên (10%%): %,.2f VND%n", giamGia);
        System.out.printf("Tiền VAT (8%%): %,.2f VND%n", tienVat);
        System.out.printf("Tổng thanh toán: %,.2f VND%n", tongThanhToan);
        System.out.println("==========================================");

        sc.close();
    }
}

