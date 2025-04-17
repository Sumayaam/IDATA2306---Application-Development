package edu.ntnu.group8.stayfinder.repository;

import edu.ntnu.group8.stayfinder.entity.BookedRoom;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BookedRoomRepository extends JpaRepository<BookedRoom, Integer> {
  List<BookedRoom> findByUserId(int userId);
  List<BookedRoom> findByRoomId(int roomId);
  boolean existsByBookingNumber(int bookingNumber);
}
