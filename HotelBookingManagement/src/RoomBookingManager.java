import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class RoomBookingManager implements IRoomBookingManager {

    // Lấy danh sách tất cả phiếu đặt phòng -> gọi find_all_bookings()
    @Override
    public List<RoomBooking> findAll() {
        List<RoomBooking> bookings = new ArrayList<>();
        Connection conn = null;
        try {
            conn = DatabaseConnection.getConnection();
            CallableStatement call = conn.prepareCall("{call find_all_bookings()}");
            ResultSet rs = call.executeQuery();
            while (rs.next()) {
                bookings.add(mapRow(rs));
            }
        } catch (SQLException e) {
            System.out.println("Lỗi: " + e.getMessage());
        } finally {
            DatabaseConnection.closeConnection(conn);
        }
        return bookings;
    }

    // Thêm mới phiếu đặt phòng -> gọi procedure add_booking
    @Override
    public boolean add(RoomBooking booking) {
        Connection conn = null;
        try {
            conn = DatabaseConnection.getConnection();
            CallableStatement call = conn.prepareCall("CALL add_booking(?, ?, ?, ?, ?, ?)");
            call.setString(1, booking.getCustomerName());
            call.setString(2, booking.getRoomType());
            call.setTimestamp(3, Timestamp.valueOf(booking.getCheckInDate()));
            call.setTimestamp(4, Timestamp.valueOf(booking.getCheckOutDate()));
            call.setDouble(5, booking.getTotalPrice());
            call.setString(6, booking.getStatus());
            call.execute();
            return true;
        } catch (SQLException e) {
            System.out.println("Lỗi: " + e.getMessage());
            return false;
        } finally {
            DatabaseConnection.closeConnection(conn);
        }
    }

    // Cập nhật phiếu đặt phòng theo booking_id -> gọi procedure update_booking
    @Override
    public boolean update(RoomBooking booking) {
        Connection conn = null;
        try {
            conn = DatabaseConnection.getConnection();
            CallableStatement call = conn.prepareCall("CALL update_booking(?, ?, ?, ?, ?, ?, ?)");
            call.setInt(1, booking.getBookingId());
            call.setString(2, booking.getCustomerName());
            call.setString(3, booking.getRoomType());
            call.setTimestamp(4, Timestamp.valueOf(booking.getCheckInDate()));
            call.setTimestamp(5, Timestamp.valueOf(booking.getCheckOutDate()));
            call.setDouble(6, booking.getTotalPrice());
            call.setString(7, booking.getStatus());
            call.execute();
            return true;
        } catch (SQLException e) {
            System.out.println("Lỗi: " + e.getMessage());
            return false;
        } finally {
            DatabaseConnection.closeConnection(conn);
        }
    }

    // Xóa phiếu đặt phòng theo booking_id -> gọi procedure delete_booking
    @Override
    public boolean deleteById(int bookingId) {
        Connection conn = null;
        try {
            conn = DatabaseConnection.getConnection();
            CallableStatement call = conn.prepareCall("CALL delete_booking(?)");
            call.setInt(1, bookingId);
            call.execute();
            return true;
        } catch (SQLException e) {
            System.out.println("Lỗi: " + e.getMessage());
            return false;
        } finally {
            DatabaseConnection.closeConnection(conn);
        }
    }

    // Lấy 1 phiếu theo booking_id -> gọi find_booking_by_id (dùng để kiểm tra tồn tại)
    @Override
    public RoomBooking findById(int bookingId) {
        Connection conn = null;
        try {
            conn = DatabaseConnection.getConnection();
            CallableStatement call = conn.prepareCall("{call find_booking_by_id(?)}");
            call.setInt(1, bookingId);
            ResultSet rs = call.executeQuery();
            if (rs.next()) {
                return mapRow(rs);
            }
        } catch (SQLException e) {
            System.out.println("Lỗi: " + e.getMessage());
        } finally {
            DatabaseConnection.closeConnection(conn);
        }
        return null;
    }

    // Lấy danh sách phiếu theo loại phòng -> gọi find_bookings_by_room_type
    @Override
    public List<RoomBooking> findByRoomType(String roomType) {
        List<RoomBooking> bookings = new ArrayList<>();
        Connection conn = null;
        try {
            conn = DatabaseConnection.getConnection();
            CallableStatement call = conn.prepareCall("{call find_bookings_by_room_type(?)}");
            call.setString(1, roomType);
            ResultSet rs = call.executeQuery();
            while (rs.next()) {
                bookings.add(mapRow(rs));
            }
        } catch (SQLException e) {
            System.out.println("Lỗi: " + e.getMessage());
        } finally {
            DatabaseConnection.closeConnection(conn);
        }
        return bookings;
    }

    // Tìm kiếm theo tên khách hàng (gần đúng, không phân biệt hoa thường)
    @Override
    public List<RoomBooking> searchByCustomerName(String keyword) {
        List<RoomBooking> bookings = new ArrayList<>();
        Connection conn = null;
        try {
            conn = DatabaseConnection.getConnection();
            CallableStatement call = conn.prepareCall("{call search_bookings_by_customer_name(?)}");
            call.setString(1, keyword);
            ResultSet rs = call.executeQuery();
            while (rs.next()) {
                bookings.add(mapRow(rs));
            }
        } catch (SQLException e) {
            System.out.println("Lỗi: " + e.getMessage());
        } finally {
            DatabaseConnection.closeConnection(conn);
        }
        return bookings;
    }

    // Chuyển 1 dòng ResultSet thành đối tượng RoomBooking
    private RoomBooking mapRow(ResultSet rs) throws SQLException {
        RoomBooking booking = new RoomBooking();
        booking.setBookingId(rs.getInt("booking_id"));
        booking.setCustomerName(rs.getString("customer_name"));
        booking.setRoomType(rs.getString("room_type"));
        booking.setCheckInDate(rs.getTimestamp("check_in_date").toLocalDateTime());
        booking.setCheckOutDate(rs.getTimestamp("check_out_date").toLocalDateTime());
        booking.setTotalPrice(rs.getDouble("total_price"));
        booking.setStatus(rs.getString("status"));
        return booking;
    }
}
