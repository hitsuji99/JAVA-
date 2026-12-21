import java.time.LocalDateTime;
import java.util.List;
import java.util.Scanner;

public class Main {
    static RoomBookingManager manager = new RoomBookingManager();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n================= HOTEL BOOKING MANAGEMENT =================");
            System.out.println("1. Danh sách tất cả phiếu đặt phòng");
            System.out.println("2. Thêm mới phiếu đặt phòng");
            System.out.println("3. Cập nhật thông tin phiếu đặt phòng");
            System.out.println("4. Xóa phiếu đặt phòng");
            System.out.println("5. Tìm kiếm phiếu đặt phòng theo loại phòng");
            System.out.println("6. Tìm kiếm phiếu đặt phòng theo tên khách hàng");
            System.out.println("7. Thoát");

            int choice = InputData.getInt(scanner, "Lựa chọn của bạn: ");
            switch (choice) {
                case 1:
                    displayList(manager.findAll());
                    break;
                case 2:
                    addBooking(scanner);
                    break;
                case 3:
                    updateBooking(scanner);
                    break;
                case 4:
                    deleteBooking(scanner);
                    break;
                case 5:
                    String roomType = InputData.chooseOption(scanner, "Chọn loại phòng cần tìm:", InputData.ROOM_TYPES);
                    displayList(manager.findByRoomType(roomType));
                    break;
                case 6:
                    String keyword = InputData.getString(scanner, "Nhập tên khách hàng cần tìm: ");
                    displayList(manager.searchByCustomerName(keyword));
                    break;
                case 7:
                    System.out.println("Thoát chương trình.");
                    scanner.close();
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ! Vui lòng chọn từ 1 đến 7.");
            }
        }
    }

    // Hiển thị danh sách phiếu dạng bảng
    static void displayList(List<RoomBooking> bookings) {
        if (bookings.isEmpty()) {
            System.out.println("Không có phiếu đặt phòng nào.");
            return;
        }
        RoomBooking.printHeader();
        for (RoomBooking booking : bookings) {
            System.out.println(booking);
        }
        System.out.println("Tổng số: " + bookings.size() + " phiếu.");
    }

    // Nhập thông tin phiếu (dùng chung cho thêm mới và cập nhật)
    static RoomBooking inputBooking(Scanner scanner) {
        RoomBooking booking = new RoomBooking();
        booking.setCustomerName(InputData.getString(scanner, "Nhập tên khách hàng: "));
        booking.setRoomType(InputData.chooseOption(scanner, "Chọn loại phòng:", InputData.ROOM_TYPES));

        LocalDateTime checkIn = InputData.getDateTime(scanner, "Nhập thời gian nhận phòng");
        LocalDateTime checkOut;
        while (true) {
            checkOut = InputData.getDateTime(scanner, "Nhập thời gian trả phòng");
            if (checkOut.isAfter(checkIn)) {
                break;
            }
            System.out.println("Thời gian trả phòng phải sau thời gian nhận phòng!");
        }
        booking.setCheckInDate(checkIn);
        booking.setCheckOutDate(checkOut);

        booking.setTotalPrice(InputData.getDouble(scanner, "Nhập tổng tiền: "));
        booking.setStatus(InputData.chooseOption(scanner, "Chọn trạng thái:", InputData.STATUSES));
        return booking;
    }

    static void addBooking(Scanner scanner) {
        RoomBooking booking = inputBooking(scanner);
        if (manager.add(booking)) {
            System.out.println("Thêm mới phiếu đặt phòng thành công.");
        } else {
            System.out.println("Thêm mới thất bại!");
        }
    }

    static void updateBooking(Scanner scanner) {
        int id = InputData.getInt(scanner, "Nhập mã phiếu (booking_id) cần cập nhật: ");
        RoomBooking old = manager.findById(id);
        if (old == null) {
            System.out.println("Không tìm thấy phiếu đặt phòng có mã = " + id);
            return;
        }
        System.out.println("Thông tin hiện tại:");
        RoomBooking.printHeader();
        System.out.println(old);

        System.out.println("Nhập thông tin mới:");
        RoomBooking booking = inputBooking(scanner);
        booking.setBookingId(id);
        if (manager.update(booking)) {
            System.out.println("Cập nhật phiếu đặt phòng thành công.");
        } else {
            System.out.println("Cập nhật thất bại!");
        }
    }

    static void deleteBooking(Scanner scanner) {
        int id = InputData.getInt(scanner, "Nhập mã phiếu (booking_id) cần xóa: ");
        RoomBooking old = manager.findById(id);
        if (old == null) {
            System.out.println("Không tìm thấy phiếu đặt phòng có mã = " + id);
            return;
        }
        RoomBooking.printHeader();
        System.out.println(old);
        String confirm = InputData.getString(scanner, "Bạn có chắc muốn xóa phiếu này? (Y/N): ");
        if (!confirm.equalsIgnoreCase("Y")) {
            System.out.println("Đã hủy thao tác xóa.");
            return;
        }
        if (manager.deleteById(id)) {
            System.out.println("Xóa phiếu đặt phòng thành công.");
        } else {
            System.out.println("Xóa thất bại!");
        }
    }
}
