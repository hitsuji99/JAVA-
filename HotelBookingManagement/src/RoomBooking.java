import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class RoomBooking {
    public static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    private int bookingId;
    private String customerName;
    private String roomType;            // Standard, Deluxe, Suite
    private LocalDateTime checkInDate;
    private LocalDateTime checkOutDate;
    private double totalPrice;
    private String status;              // Pending, CheckedIn, CheckedOut, Cancelled

    public RoomBooking() {
    }

    public RoomBooking(int bookingId, String customerName, String roomType, LocalDateTime checkInDate,
                       LocalDateTime checkOutDate, double totalPrice, String status) {
        this.bookingId = bookingId;
        this.customerName = customerName;
        this.roomType = roomType;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.totalPrice = totalPrice;
        this.status = status;
    }

    public int getBookingId() {
        return bookingId;
    }

    public void setBookingId(int bookingId) {
        this.bookingId = bookingId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getRoomType() {
        return roomType;
    }

    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }

    public LocalDateTime getCheckInDate() {
        return checkInDate;
    }

    public void setCheckInDate(LocalDateTime checkInDate) {
        this.checkInDate = checkInDate;
    }

    public LocalDateTime getCheckOutDate() {
        return checkOutDate;
    }

    public void setCheckOutDate(LocalDateTime checkOutDate) {
        this.checkOutDate = checkOutDate;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return String.format("| %-4d | %-22s | %-9s | %-16s | %-16s | %,14.0f | %-10s |",
                bookingId, customerName, roomType, checkInDate.format(FORMATTER),
                checkOutDate.format(FORMATTER), totalPrice, status);
    }

    public static void printHeader() {
        String line = "+------+------------------------+-----------+------------------+------------------+----------------+------------+";
        System.out.println(line);
        System.out.printf("| %-4s | %-22s | %-9s | %-16s | %-16s | %-14s | %-10s |%n",
                "ID", "Tên khách hàng", "Loại", "Nhận phòng", "Trả phòng", "Tổng tiền", "Trạng thái");
        System.out.println(line);
    }
}
