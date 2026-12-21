import java.util.List;

public interface IRoomBookingManager {
    List<RoomBooking> findAll();

    boolean add(RoomBooking booking);

    boolean update(RoomBooking booking);

    boolean deleteById(int bookingId);

    RoomBooking findById(int bookingId);

    List<RoomBooking> findByRoomType(String roomType);

    List<RoomBooking> searchByCustomerName(String keyword);
}
