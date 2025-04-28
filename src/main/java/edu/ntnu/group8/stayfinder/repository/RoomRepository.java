package edu.ntnu.group8.stayfinder.repository;

import edu.ntnu.group8.stayfinder.entity.Room;
import edu.ntnu.group8.stayfinder.entity.RoomType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RoomRepository extends JpaRepository<Room, Integer> {
  List<Room> findByHotelId(int hotelId);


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