package edu.ntnu.group8.stayfinder.controller;

import edu.ntnu.group8.stayfinder.entity.Hotel;
import edu.ntnu.group8.stayfinder.entity.Room;
import edu.ntnu.group8.stayfinder.entity.RoomType;
import edu.ntnu.group8.stayfinder.service.RoomService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/rooms")
public class RoomController {

  @Autowired
  private RoomService roomService;

  private static final Logger logger = LoggerFactory.getLogger(RoomController.class);
  /**
   * Get all rooms.
   *
   * @return List of all rooms
   */
  @GetMapping
  public List<Room> getAllRooms() {
    logger.info("Getting all rooms");
    return roomService.getAllRooms();
  }

  /**
   * Get a room by its ID.
   *
   * @param id Room ID
   * @return Room object if found, 404 if not found
   */
  @GetMapping("/{id}")
  public ResponseEntity<Room> getRoomById(@PathVariable int id) {
    Optional<Room> room = roomService.getRoomById(id);
    return room.map(ResponseEntity::ok)
        .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build());
  }

  /**
   * Get all rooms in a specific hotel.
   *
   * @param hotelId Hotel ID
   * @return List of rooms in the hotel
   */
  @GetMapping("/hotel/{hotelId}")
  public List<Room> getRoomsByHotel(@PathVariable int hotelId) {
    Hotel hotel = new Hotel();
    hotel.setId(hotelId);  // Assume Hotel has a setter for ID
    return roomService.getRoomsByHotel(hotel);
  }

  /**
   * Get rooms by room type.
   *
   * @param roomTypeId Room type ID
   * @return List of rooms with the given room type
   */
  @GetMapping("/room-type/{roomTypeId}")
  public List<Room> getRoomsByRoomType(@PathVariable int roomTypeId) {
    RoomType roomType = new RoomType();
    roomType.setId(roomTypeId);  // Assume RoomType has a setter for ID
    return roomService.getRoomsByRoomType(roomType);
  }

  /**
   * Get available rooms in a specific hotel.
   *
   * @param hotelId Hotel ID
   * @return List of available rooms in the hotel
   */
  @GetMapping("/hotel/{hotelId}/available")
  public List<Room> getAvailableRoomsByHotel(@PathVariable int hotelId) {
    Hotel hotel = new Hotel();
    hotel.setId(hotelId);  // Assume Hotel has a setter for ID
    return roomService.getAvailableRoomsByHotel(hotel);
  }

  /**
   * Create or update a room.
   *
   * @param room Room object
   * @return Created or updated room object
   */
  @PostMapping
  public ResponseEntity<Room> createOrUpdateRoom(@RequestBody Room room) {
    Room savedRoom = roomService.saveRoom(room);
    return ResponseEntity.status(HttpStatus.CREATED).body(savedRoom);
  }

  /**
   * Delete a room by its ID.
   *
   * @param id Room ID
   * @return HTTP status indicating the result of the operation
   */
  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteRoom(@PathVariable int id) {
    roomService.deleteRoom(id);
    return ResponseEntity.noContent().build();
  }
}
