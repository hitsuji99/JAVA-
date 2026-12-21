# Hotel Booking Management (Java Console + MySQL)

## Cấu trúc
```
HotelBookingManagement/
├── database/db_hotel_management.sql   # Tạo database, bảng room_bookings + stored procedures
├── lib/mysql-connector-j-8.4.0.jar    # Thư viện JDBC MySQL
└── src/
    ├── DatabaseConnection.java        # Kết nối CSDL (sửa USER / PASSWORD ở đây)
    ├── RoomBooking.java               # Lớp đối tượng phiếu đặt phòng
    ├── IRoomBookingManager.java       # Interface các chức năng
    ├── RoomBookingManager.java        # Gọi stored procedures bằng CallableStatement
    ├── InputData.java                 # Nhập & kiểm tra dữ liệu
    └── Main.java                      # Menu chương trình
```

## Cách chạy
1. Mở MySQL Workbench, vào connection của bạn.
2. File → Open SQL Script → chọn `database/db_hotel_management.sql`.
3. Bấm nút tia sét ⚡ **Execute** (chạy cả file, không bôi đen từng dòng).
   File đã có sẵn `CREATE DATABASE` và `USE db_hotel_management;`
   nên không bị lỗi `Error Code: 1046. No database selected`.
4. Sửa `USER`, `PASSWORD` trong `DatabaseConnection.java` cho giống lúc đăng nhập Workbench.
5. Mở thư mục `HotelBookingManagement` bằng IntelliJ (file `.iml` đã gắn sẵn
   `lib/mysql-connector-j-8.4.0.jar`; nếu không nhận: File → Project Structure → Libraries → + → chọn file jar).
6. Chạy `Main.java`.

## Stored procedures
| Chức năng | Procedure |
|---|---|
| Lấy tất cả phiếu | `find_all_bookings()` |
| Thêm mới | `add_booking(...)` |
| Lấy theo loại phòng | `find_bookings_by_room_type(room_type)` |
| Cập nhật theo id | `update_booking(id, ...)` |
| Xóa theo id | `delete_booking(id)` |
| Tìm theo tên (gần đúng, không phân biệt hoa thường) | `search_bookings_by_customer_name(keyword)` |

Trong Java gọi bằng: `conn.prepareCall("{call find_all_bookings()}")`.
