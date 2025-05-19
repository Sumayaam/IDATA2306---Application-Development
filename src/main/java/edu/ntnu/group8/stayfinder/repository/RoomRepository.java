package edu.ntnu.group8.stayfinder.repository;

import edu.ntnu.group8.stayfinder.entity.Room;
import edu.ntnu.group8.stayfinder.entity.RoomType;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Repository interface for managing Room entities.
 */
@Repository
public interface RoomRepository extends JpaRepository<Room, Integer> {
  /**
   * Find rooms by hotel ID.
   *
   * @param hotelId hotel ID
   * @return list of rooms
   */
  List<Room> findByHotelId(int hotelId);

  /**
   * Find rooms by hotel ID and room type.
   *
   * @param hotelId  hotel ID
   * @param roomType room type
   * @return list of rooms
   */
  List<Room> findByHotelIdAndRoomType(int hotelId, RoomType roomType);

  /**
   * Find rooms by hotel ID and room type capacity.
   *
   * @param hotelId  hotel ID
   * @param capacity capacity
   * @return list of rooms
   */
  @Query("""
    SELECT r
    FROM Room r
    JOIN r.roomType rt
    WHERE r.hotel.id = :hotelId AND rt.capacity = :capacity
      """)
  List<Room> findByHotelIdAndRoomTypeCapacity(@Param("hotelId") int hotelId,
                                              @Param("capacity") int capacity);
}