package edu.ntnu.group8.stayfinder.repository;

import edu.ntnu.group8.stayfinder.entity.Room;
import edu.ntnu.group8.stayfinder.entity.Hotel;
import edu.ntnu.group8.stayfinder.entity.RoomType;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoomRepository extends JpaRepository<Room, Integer> {

  /**
   * Find all rooms by hotel.
   *
   * @param hotel Hotel to search for
   * @return List of rooms in the given hotel
   */
  List<Room> findByHotel(Hotel hotel);

  /**
   * Find all rooms by room type.
   *
   * @param roomType Room type to search for
   * @return List of rooms with the given room type
   */
  List<Room> findByRoomType(RoomType roomType);

  /**
   * Find rooms by availability status.
   *
   * @param availabilityStatus Availability status to search for
   * @return List of rooms matching the availability status
   */
  List<Room> findByAvailabilityStatus(boolean availabilityStatus);

  /**
   * Find a room by its room number and hotel.
   *
   * @param roomNumber Room number to search for
   * @param hotel Hotel where the room belongs
   * @return Room matching the given room number and hotel
   */
  Room findByRoomNumberAndHotel(int roomNumber, Hotel hotel);

  /**
   * Find available rooms in a specific hotel.
   *
   * @param hotel Hotel to search for
   * @return List of available rooms in the given hotel
   */
  List<Room> findByHotelAndAvailabilityStatus(Hotel hotel, boolean availabilityStatus);
}
