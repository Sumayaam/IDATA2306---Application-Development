package edu.ntnu.group8.stayfinder.service;

import edu.ntnu.group8.stayfinder.entity.Hotel;
import edu.ntnu.group8.stayfinder.entity.Room;
import edu.ntnu.group8.stayfinder.entity.RoomType;
import edu.ntnu.group8.stayfinder.entity.RoomWebsitePricing;
import edu.ntnu.group8.stayfinder.repository.HotelRepository;
import edu.ntnu.group8.stayfinder.repository.RoomRepository;
import edu.ntnu.group8.stayfinder.repository.RoomWebsitePricingRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoomService {

  private final RoomRepository roomRepository;
  private final HotelRepository hotelRepository;
  private final RoomWebsitePricingRepository roomWebsitePricingRepository;
  private static final Logger logger = LoggerFactory.getLogger(RoomService.class);

  @Autowired
  public RoomService(RoomRepository roomRepository, HotelRepository hotelRepository,
                     RoomWebsitePricingRepository roomWebsitePricingRepository) {
    this.roomRepository = roomRepository;
    this.hotelRepository = hotelRepository;
    this.roomWebsitePricingRepository = roomWebsitePricingRepository;
  }

  /**
   * Get all rooms.
   *
   * @return List of all rooms.
   */
  public List<Room> getAllRooms() {
    return roomRepository.findAll();
  }

  /**
   * Get room by ID.
   *
   * @param id Room ID.
   * @return The room with the given ID.
   */
  public Room getRoomById(int id) {
    return roomRepository.findById(id)
      .orElseThrow(() -> new RuntimeException("Room not found with ID: " + id));
  }

  /**
   * Get rooms by hotel ID.
   *
   * @param hotelId Hotel ID.
   * @return List of rooms for the given hotel.
   */
  public List<Room> getRoomsByHotelId(int hotelId) {
    // Verify hotel exists
    if (!hotelRepository.existsById(hotelId)) {
      throw new RuntimeException("Hotel not found with ID: " + hotelId);
    }
    return roomRepository.findByHotelId(hotelId);
  }

  /**
   * Add a new room.
   *
   * @param room Room to add.
   * @return The saved room.
   */
  public Room addRoom(Room room) {
    // Verify hotel exists
    if (!hotelRepository.existsById(room.getHotel().getId())) {
      throw new RuntimeException("Hotel not found with ID: " + room.getHotel().getId());
    }
    logger.info("Adding room to hotel ID: {}", room.getHotel().getId());
    return roomRepository.save(room);
  }


  /**
   * Delete a room by ID.
   *
   * @param id Room ID.
   */
  public void deleteRoom(int id) {
    if (!roomRepository.existsById(id)) {
      throw new RuntimeException("Room not found with ID: " + id);
    }
    roomRepository.deleteById(id);
    logger.info("Deleted room with ID: {}", id);
  }
  /**
   * Get rooms by hotel ID and room type.
   *
   * @param hotelId  Hotel ID.
   * @param roomType Room type.
   * @return List of rooms for the given hotel with the specified type.
   */
  public List<Room> getRoomsByHotelIdAndType(int hotelId, RoomType roomType) {
    return roomRepository.findByHotelIdAndRoomType(hotelId, roomType);
  }

  /**
   * Get room with minimum price for a specific hotel.
   *
   * @param hotelId Hotel ID.
   * @return RoomWebsitePricing with minimum price.
   */
  public RoomWebsitePricing getRoomWithMinPriceByHotel(int hotelId) {
    return roomWebsitePricingRepository.findRoomWithMinPriceByHotel(hotelId);
  }

  /**
   * Get room with maximum price for a specific hotel.
   *
   * @param hotelId Hotel ID.
   * @return RoomWebsitePricing with maximum price.
   */
  public RoomWebsitePricing getRoomWithMaxPriceByHotel(int hotelId) {
    return roomWebsitePricingRepository.findRoomWithMaxPriceByHotel(hotelId);
  }

  /**
   * Get rooms by  hotel ID and capacity.
   *
   * @param hotelId  hotel ID
   * @param capacity capacity
   * @return
   */
  public List<Room> getRoomsByHotelIdAndCapacity(int hotelId, int capacity) {
    logger.debug("Checking if hotel with ID {} exists", hotelId);
    if (!hotelRepository.existsById(hotelId)) {
      throw new IllegalArgumentException("Hotel with ID " + hotelId + " does not exist");
    }
    logger.debug("Fetching rooms for hotelId: {} and capacity: {}", hotelId, capacity);
    List<Room> rooms = roomRepository.findByHotelIdAndRoomTypeCapacity(hotelId, capacity);
    logger.debug("Rooms fetched: {}", rooms);
    return rooms;
  }
}
