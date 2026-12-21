-- =====================================================================
-- 1. TẠO CSDL db_hotel_management
-- =====================================================================
-- Chạy riêng lệnh này trước (khi đang kết nối vào database "postgres"):
-- CREATE DATABASE db_hotel_management;
-- Sau đó kết nối vào db_hotel_management rồi chạy phần còn lại.

DROP TABLE IF EXISTS room_bookings;

CREATE TABLE room_bookings
(
    booking_id     SERIAL PRIMARY KEY,                        -- Mã đặt phòng
    customer_name  VARCHAR(100) NOT NULL,                     -- Tên khách hàng
    room_type      VARCHAR(100) NOT NULL
        CHECK (room_type IN ('Standard', 'Deluxe', 'Suite')), -- Loại phòng
    check_in_date  TIMESTAMP    NOT NULL,                     -- Thời gian nhận phòng
    check_out_date TIMESTAMP    NOT NULL,                     -- Thời gian trả phòng
    total_price    FLOAT        NOT NULL CHECK (total_price >= 0), -- Tổng tiền (DOUBLE)
    status         VARCHAR(30)  NOT NULL
        CHECK (status IN ('Pending', 'CheckedIn', 'CheckedOut', 'Cancelled')), -- Trạng thái
    CHECK (check_out_date > check_in_date)
);

-- Dữ liệu mẫu
INSERT INTO room_bookings (customer_name, room_type, check_in_date, check_out_date, total_price, status)
VALUES ('Nguyen Van An', 'Standard', '2026-12-20 14:00', '2026-12-22 12:00', 1200000, 'CheckedIn'),
       ('Tran Thi Binh', 'Deluxe', '2026-12-24 14:00', '2026-12-26 12:00', 2500000, 'Pending'),
       ('Le Van Cuong', 'Suite', '2026-12-01 14:00', '2026-12-03 12:00', 5000000, 'CheckedOut'),
       ('Pham Thi Dung', 'Standard', '2026-12-28 14:00', '2026-12-29 12:00', 600000, 'Cancelled');

-- =====================================================================
-- 2. STORED PROCEDURES
-- Lưu ý: trong PostgreSQL, PROCEDURE không trả về bảng dữ liệu được,
-- nên các chức năng "lấy danh sách / tìm kiếm" viết bằng FUNCTION
-- RETURNS TABLE. Các chức năng thêm / sửa / xóa viết bằng PROCEDURE.
-- =====================================================================

-- 2.1 Lấy danh sách tất cả phiếu đặt phòng
CREATE OR REPLACE FUNCTION find_all_bookings()
    RETURNS TABLE
            (
                booking_id     INT,
                customer_name  VARCHAR,
                room_type      VARCHAR,
                check_in_date  TIMESTAMP,
                check_out_date TIMESTAMP,
                total_price    FLOAT,
                status         VARCHAR
            )
AS
$$
BEGIN
    RETURN QUERY
        SELECT rb.booking_id, rb.customer_name, rb.room_type, rb.check_in_date,
               rb.check_out_date, rb.total_price, rb.status
        FROM room_bookings rb
        ORDER BY rb.booking_id;
END;
$$ LANGUAGE plpgsql;

-- 2.2 Thêm mới một phiếu đặt phòng
CREATE OR REPLACE PROCEDURE add_booking(
    p_customer_name VARCHAR,
    p_room_type VARCHAR,
    p_check_in_date TIMESTAMP,
    p_check_out_date TIMESTAMP,
    p_total_price FLOAT,
    p_status VARCHAR
)
AS
$$
BEGIN
    INSERT INTO room_bookings (customer_name, room_type, check_in_date, check_out_date, total_price, status)
    VALUES (p_customer_name, p_room_type, p_check_in_date, p_check_out_date, p_total_price, p_status);
END;
$$ LANGUAGE plpgsql;

-- 2.3 Lấy danh sách phiếu đặt phòng theo loại phòng room_type
CREATE OR REPLACE FUNCTION find_bookings_by_room_type(p_room_type VARCHAR)
    RETURNS TABLE
            (
                booking_id     INT,
                customer_name  VARCHAR,
                room_type      VARCHAR,
                check_in_date  TIMESTAMP,
                check_out_date TIMESTAMP,
                total_price    FLOAT,
                status         VARCHAR
            )
AS
$$
BEGIN
    RETURN QUERY
        SELECT rb.booking_id, rb.customer_name, rb.room_type, rb.check_in_date,
               rb.check_out_date, rb.total_price, rb.status
        FROM room_bookings rb
        WHERE rb.room_type = p_room_type
        ORDER BY rb.booking_id;
END;
$$ LANGUAGE plpgsql;

-- 2.4 Cập nhật thông tin phiếu đặt phòng theo booking_id
CREATE OR REPLACE PROCEDURE update_booking(
    p_booking_id INT,
    p_customer_name VARCHAR,
    p_room_type VARCHAR,
    p_check_in_date TIMESTAMP,
    p_check_out_date TIMESTAMP,
    p_total_price FLOAT,
    p_status VARCHAR
)
AS
$$
BEGIN
    UPDATE room_bookings
    SET customer_name  = p_customer_name,
        room_type      = p_room_type,
        check_in_date  = p_check_in_date,
        check_out_date = p_check_out_date,
        total_price    = p_total_price,
        status         = p_status
    WHERE booking_id = p_booking_id;
END;
$$ LANGUAGE plpgsql;

-- 2.5 Xóa phiếu đặt phòng theo booking_id
CREATE OR REPLACE PROCEDURE delete_booking(p_booking_id INT)
AS
$$
BEGIN
    DELETE FROM room_bookings WHERE booking_id = p_booking_id;
END;
$$ LANGUAGE plpgsql;

-- 2.6 Tìm kiếm phiếu đặt phòng theo tên khách hàng (gần đúng, không phân biệt hoa thường)
CREATE OR REPLACE FUNCTION search_bookings_by_customer_name(p_keyword VARCHAR)
    RETURNS TABLE
            (
                booking_id     INT,
                customer_name  VARCHAR,
                room_type      VARCHAR,
                check_in_date  TIMESTAMP,
                check_out_date TIMESTAMP,
                total_price    FLOAT,
                status         VARCHAR
            )
AS
$$
BEGIN
    RETURN QUERY
        SELECT rb.booking_id, rb.customer_name, rb.room_type, rb.check_in_date,
               rb.check_out_date, rb.total_price, rb.status
        FROM room_bookings rb
        WHERE rb.customer_name ILIKE '%' || p_keyword || '%'
        ORDER BY rb.booking_id;
END;
$$ LANGUAGE plpgsql;

-- (Thêm) Lấy 1 phiếu theo booking_id – dùng để kiểm tra tồn tại trước khi sửa / xóa
CREATE OR REPLACE FUNCTION find_booking_by_id(p_booking_id INT)
    RETURNS TABLE
            (
                booking_id     INT,
                customer_name  VARCHAR,
                room_type      VARCHAR,
                check_in_date  TIMESTAMP,
                check_out_date TIMESTAMP,
                total_price    FLOAT,
                status         VARCHAR
            )
AS
$$
BEGIN
    RETURN QUERY
        SELECT rb.booking_id, rb.customer_name, rb.room_type, rb.check_in_date,
               rb.check_out_date, rb.total_price, rb.status
        FROM room_bookings rb
        WHERE rb.booking_id = p_booking_id;
END;
$$ LANGUAGE plpgsql;

-- Thử gọi:
-- SELECT * FROM find_all_bookings();
-- CALL add_booking('Hoang Van E', 'Suite', '2027-01-01 14:00', '2027-01-03 12:00', 5000000, 'Pending');
-- SELECT * FROM find_bookings_by_room_type('Standard');
-- CALL update_booking(1, 'Nguyen Van An', 'Deluxe', '2026-12-20 14:00', '2026-12-22 12:00', 2000000, 'CheckedOut');
-- CALL delete_booking(4);
-- SELECT * FROM search_bookings_by_customer_name('nguyen');
