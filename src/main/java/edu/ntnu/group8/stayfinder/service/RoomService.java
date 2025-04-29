package edu.ntnu.group8.stayfinder.service;

import edu.ntnu.group8.stayfinder.dto.RoomPricing;
import edu.ntnu.group8.stayfinder.dto.RoomPricingSummary;
import edu.ntnu.group8.stayfinder.entity.Hotel;
import edu.ntnu.group8.stayfinder.entity.Room;
import edu.ntnu.group8.stayfinder.entity.RoomType;
import edu.ntnu.group8.stayfinder.entity.RoomWebsitePricing;
import edu.ntnu.group8.stayfinder.repository.HotelRepository;
import edu.ntnu.group8.stayfinder.repository.RoomRepository;
import edu.ntnu.group8.stayfinder.repository.RoomWebsitePricingRepository;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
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
   * Get the room with the minimum price for a specific hotel.
   */
  public RoomPricing getRoomWithMinPriceByHotel(int hotelId) {
    Page<RoomWebsitePricing>
      result = roomWebsitePricingRepository.findRoomsByHotelOrderByPriceAsc(hotelId, PageRequest.of(0, 1));
    if (result.hasContent()) {
      return mapToDto(result.getContent().get(0));
    }
    return null;
  }

  /**
   * Get the room with the maximum price for a specific hotel.
   */
  public RoomPricing getRoomWithMaxPriceByHotel(int hotelId) {
    Page<RoomWebsitePricing> result = roomWebsitePricingRepository.findRoomsByHotelOrderByPriceDesc(hotelId, PageRequest.of(0, 1));
    if (result.hasContent()) {
      return mapToDto(result.getContent().get(0));
    }
    return null;
  }

  /**
   * Get the average price of all rooms in a specific hotel.
   */
  public Map<String, Object> getAveragePriceByHotel(int hotelId) {
    // Get average price
    Double averagePrice = roomWebsitePricingRepository.findAveragePriceByHotel(hotelId);

    // Get currency code
    List<String> currencyCodes = roomWebsitePricingRepository.findCurrencyCodeByHotelId(hotelId);
    String currencyCode = null;
    if (currencyCodes != null && !currencyCodes.isEmpty()) {
      currencyCode = currencyCodes.get(0); // Take the first currency code if there are multiple
    }

    // Create a map to return both values
    Map<String, Object> result = new HashMap<>();
    result.put("averagePrice", averagePrice != null ? averagePrice : 0.0);
    result.put("currencyCode", currencyCode != null ? currencyCode : "N/A"); // Default to "N/A" if null

    return result;
  }


  /**
   * Get all room prices for a specific hotel.
   */
  public List<RoomPricing> getAllRoomPricesByHotel(int hotelId) {
    List<RoomWebsitePricing> pricings = roomWebsitePricingRepository.findAllRoomPricesByHotel(hotelId);
    return pricings.stream().map(this::mapToDto).collect(Collectors.toList());
  }

  /**
   * Get room prices for a specific hotel filtered by room type.
   */
  public List<RoomPricing> getRoomPricesByHotelAndRoomType(int hotelId, int roomTypeId) {
    List<RoomWebsitePricing> pricings = roomWebsitePricingRepository.findRoomPricesByHotelAndRoomType(hotelId, roomTypeId);
    return pricings.stream().map(this::mapToDto).collect(Collectors.toList());
  }

  /**
   * Map RoomWebsitePricing entity to RoomPricingDto.
   */
  private RoomPricing mapToDto(RoomWebsitePricing rwp) {
    if (rwp == null) return null;

    return new RoomPricing(
      rwp.getRoom().getId(),
      String.valueOf(rwp.getRoom().getRoomNumber()),
      rwp.getRoom().getRoomType().getName(),
      rwp.getWebsite().getId(),
      rwp.getWebsite().getName(),
      rwp.getPrice(),
      rwp.getCurrency().getCurrencyCode(),
      rwp.getRoom().getHotel().getName()
    );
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


  /**
   * Get room pricing summary for a specific hotel.
   * @param hotelId hotel ID
   * @return List of room pricing summaries
   */
  public List<RoomPricingSummary> getRoomPricingSummary(int hotelId) {
    return roomWebsitePricingRepository.findAllRoomPricesByHotel(hotelId).stream()
      .map(rwp -> new RoomPricingSummary(
        rwp.getRoom().getRoomType().getName(),
        rwp.getWebsite().getName(),
        rwp.getPrice(),
        rwp.getCurrency().getCurrencyCode()
      ))
      .collect(Collectors.toList());
  }
}
