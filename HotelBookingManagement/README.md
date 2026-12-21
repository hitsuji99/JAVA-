# Hotel Booking Management (Java Console + PostgreSQL)

## Cấu trúc
```
HotelBookingManagement/
├── database/db_hotel_management.sql   # Tạo bảng room_bookings + stored procedures
├── lib/postgresql-42.7.4.jar          # JDBC driver PostgreSQL
└── src/
    ├── DatabaseConnection.java        # Kết nối CSDL (sửa USER / PASSWORD ở đây)
    ├── RoomBooking.java               # Lớp đối tượng phiếu đặt phòng
    ├── IRoomBookingManager.java       # Interface các chức năng
    ├── RoomBookingManager.java        # Gọi stored procedures bằng CallableStatement
    ├── InputData.java                 # Nhập & kiểm tra dữ liệu
    └── Main.java                      # Menu chương trình
```

## Cách chạy
1. Mở pgAdmin (hoặc psql), chạy: `CREATE DATABASE db_hotel_management;`
2. Kết nối vào `db_hotel_management`, chạy toàn bộ file `database/db_hotel_management.sql`.
3. Sửa `USER`, `PASSWORD` trong `DatabaseConnection.java` cho đúng máy của bạn.
4. Mở thư mục `HotelBookingManagement` bằng IntelliJ (file `.iml` đã gắn sẵn thư viện
   `lib/postgresql-42.7.4.jar`; nếu không nhận: File → Project Structure → Libraries → + → chọn file jar).
5. Chạy `Main.java`.

## Stored procedures
| Chức năng | Tên | Loại |
|---|---|---|
| Lấy tất cả phiếu | `find_all_bookings()` | FUNCTION |
| Thêm mới | `add_booking(...)` | PROCEDURE |
| Lấy theo loại phòng | `find_bookings_by_room_type(room_type)` | FUNCTION |
| Cập nhật theo id | `update_booking(id, ...)` | PROCEDURE |
| Xóa theo id | `delete_booking(id)` | PROCEDURE |
| Tìm theo tên (ILIKE) | `search_bookings_by_customer_name(keyword)` | FUNCTION |

PostgreSQL `PROCEDURE` không trả về bảng kết quả được, nên các chức năng lấy danh sách
dùng `FUNCTION ... RETURNS TABLE`. Trong Java:
- gọi function: `conn.prepareCall("{call find_all_bookings()}")` + `executeQuery()`
- gọi procedure: `conn.prepareCall("CALL add_booking(?, ?, ?, ?, ?, ?)")` + `execute()`
