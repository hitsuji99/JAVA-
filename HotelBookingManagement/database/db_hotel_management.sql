-- =====================================================================
-- 1. TẠO CSDL db_hotel_management (MySQL 8)
-- Mở file này trong MySQL Workbench rồi bấm nút tia sét (Execute all)
-- =====================================================================
DROP DATABASE IF EXISTS db_hotel_management;
CREATE DATABASE db_hotel_management;
USE db_hotel_management;

CREATE TABLE room_bookings
(
    booking_id     INT AUTO_INCREMENT PRIMARY KEY, -- Mã đặt phòng
    customer_name  VARCHAR(100) NOT NULL,          -- Tên khách hàng đặt phòng
    room_type      VARCHAR(100) NOT NULL,          -- Loại phòng: Standard, Deluxe, Suite
    check_in_date  DATETIME     NOT NULL,          -- Thời gian nhận phòng
    check_out_date DATETIME     NOT NULL,          -- Thời gian trả phòng
    total_price    DOUBLE       NOT NULL,          -- Tổng tiền đặt phòng
    status         VARCHAR(30)  NOT NULL,          -- Trạng thái: Pending, CheckedIn, CheckedOut, Cancelled
    CHECK (room_type IN ('Standard', 'Deluxe', 'Suite')),
    CHECK (status IN ('Pending', 'CheckedIn', 'CheckedOut', 'Cancelled')),
    CHECK (total_price >= 0),
    CHECK (check_out_date > check_in_date)
);

-- Dữ liệu mẫu
INSERT INTO room_bookings (customer_name, room_type, check_in_date, check_out_date, total_price, status)
VALUES ('Nguyen Van An', 'Standard', '2026-12-20 14:00:00', '2026-12-22 12:00:00', 1200000, 'CheckedIn'),
       ('Tran Thi Binh', 'Deluxe', '2026-12-24 14:00:00', '2026-12-26 12:00:00', 2500000, 'Pending'),
       ('Le Van Cuong', 'Suite', '2026-12-01 14:00:00', '2026-12-03 12:00:00', 5000000, 'CheckedOut'),
       ('Pham Thi Dung', 'Standard', '2026-12-28 14:00:00', '2026-12-29 12:00:00', 600000, 'Cancelled');

-- =====================================================================
-- 2. STORED PROCEDURES
-- =====================================================================
DELIMITER //

-- 2.1 Lấy danh sách tất cả các phiếu đặt phòng
CREATE PROCEDURE find_all_bookings()
BEGIN
    SELECT * FROM room_bookings ORDER BY booking_id;
END //

-- 2.2 Thêm mới một phiếu đặt phòng
CREATE PROCEDURE add_booking(
    IN p_customer_name VARCHAR(100),
    IN p_room_type VARCHAR(100),
    IN p_check_in_date DATETIME,
    IN p_check_out_date DATETIME,
    IN p_total_price DOUBLE,
    IN p_status VARCHAR(30)
)
BEGIN
    INSERT INTO room_bookings (customer_name, room_type, check_in_date, check_out_date, total_price, status)
    VALUES (p_customer_name, p_room_type, p_check_in_date, p_check_out_date, p_total_price, p_status);
END //

-- 2.3 Lấy danh sách phiếu đặt phòng theo loại phòng room_type
CREATE PROCEDURE find_bookings_by_room_type(IN p_room_type VARCHAR(100))
BEGIN
    SELECT * FROM room_bookings WHERE room_type = p_room_type ORDER BY booking_id;
END //

-- 2.4 Cập nhật thông tin phiếu đặt phòng theo booking_id
CREATE PROCEDURE update_booking(
    IN p_booking_id INT,
    IN p_customer_name VARCHAR(100),
    IN p_room_type VARCHAR(100),
    IN p_check_in_date DATETIME,
    IN p_check_out_date DATETIME,
    IN p_total_price DOUBLE,
    IN p_status VARCHAR(30)
)
BEGIN
    UPDATE room_bookings
    SET customer_name  = p_customer_name,
        room_type      = p_room_type,
        check_in_date  = p_check_in_date,
        check_out_date = p_check_out_date,
        total_price    = p_total_price,
        status         = p_status
    WHERE booking_id = p_booking_id;
END //

-- 2.5 Xóa phiếu đặt phòng theo booking_id
CREATE PROCEDURE delete_booking(IN p_booking_id INT)
BEGIN
    DELETE FROM room_bookings WHERE booking_id = p_booking_id;
END //

-- 2.6 Tìm kiếm phiếu đặt phòng theo tên khách hàng (gần đúng, không phân biệt hoa thường)
CREATE PROCEDURE search_bookings_by_customer_name(IN p_keyword VARCHAR(100))
BEGIN
    SELECT *
    FROM room_bookings
    WHERE LOWER(customer_name) LIKE CONCAT('%', LOWER(p_keyword), '%')
    ORDER BY booking_id;
END //

-- (Thêm) Lấy 1 phiếu theo booking_id – dùng để kiểm tra tồn tại trước khi sửa / xóa
CREATE PROCEDURE find_booking_by_id(IN p_booking_id INT)
BEGIN
    SELECT * FROM room_bookings WHERE booking_id = p_booking_id;
END //

DELIMITER ;

-- Thử gọi:
-- CALL find_all_bookings();
-- CALL add_booking('Hoang Van E', 'Suite', '2027-01-01 14:00:00', '2027-01-03 12:00:00', 5000000, 'Pending');
-- CALL find_bookings_by_room_type('Standard');
-- CALL update_booking(1, 'Nguyen Van An', 'Deluxe', '2026-12-20 14:00:00', '2026-12-22 12:00:00', 2000000, 'CheckedOut');
-- CALL delete_booking(4);
-- CALL search_bookings_by_customer_name('nguyen');
