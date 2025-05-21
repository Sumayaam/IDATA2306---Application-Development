package edu.ntnu.group8.stayfinder.repository;

import edu.ntnu.group8.stayfinder.entity.BookedRoom;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository interface for managing booked rooms in the database.
 */
@Repository
public interface BookedRoomRepository extends JpaRepository<BookedRoom, Integer> {
  /**
   * Find booked rooms by user ID.
   *
   * @param userId the ID of the user.
   * @return a list of booked rooms associated with the user
   */
  List<BookedRoom> findByUserId(int userId);

  /**
   * Find booked rooms by booking number.
   *
   * @param roomId the ID of the room
   * @return a list of booked rooms associated with the room
   */
  List<BookedRoom> findByRoomId(int roomId);

  /**
   * Check if a booking number exists in the database.
   *
   * @param bookingNumber the booking number to check
   * @return true if the booking number exists, false otherwise.
   */
  boolean existsByBookingNumber(int bookingNumber);
}
