package edu.ntnu.group8.stayfinder.controller;

import edu.ntnu.group8.stayfinder.dto.RoomInfo;
import edu.ntnu.group8.stayfinder.entity.Room;
import edu.ntnu.group8.stayfinder.entity.RoomType;
import edu.ntnu.group8.stayfinder.service.HotelService;
import edu.ntnu.group8.stayfinder.service.RoomService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controller for handling HTTP requests related to Room entities.
 * Provides endpoints to create, read, and delete room data.
 */
@RestController
@RequestMapping("/api/rooms")
public class RoomController {

  private final RoomService roomService;
  private final HotelService hotelService;
  private static final Logger logger = LoggerFactory.getLogger(RoomController.class);

  /**
   * Constructs a RoomController with the provided RoomService.
   *
   * @param roomService the RoomService to be used for room operations
   */
  public RoomController(RoomService roomService, HotelService hotelService) {
    this.roomService = roomService;
    this.hotelService = hotelService;
  }

  /**
   * Retrieves all rooms in the system.
   *
   * @return a list of all rooms
   */
  @Operation(summary = "Get all rooms")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "List of all rooms"),
    @ApiResponse(responseCode = "404", description = "No rooms found")
  })
  @GetMapping
  public ResponseEntity<List<Room>> getAllRooms() {
    List<Room> rooms = roomService.getAllRooms();
    if (rooms.isEmpty()) {
      return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
    }
    return ResponseEntity.ok(rooms);
  }
  /**
   * Retrieves a room by its ID.
   *
   * @param id the ID of the room
   * @return the room if found, or 404 if not found
   */
  @Operation(summary = "Get a room by ID")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Room found",
      content = @Content(schema = @Schema(implementation = Room.class))),
    @ApiResponse(responseCode = "404", description = "Room not found")
  })
  @GetMapping("/{id}")
  public ResponseEntity<Room> getRoomById(@PathVariable int id) {
    try {
      Room room = roomService.getRoomById(id);
      logger.debug("Fetched room with ID {}", id);
      return ResponseEntity.ok(room);
    } catch (RuntimeException e) {
      logger.error("Error getting room by ID: {}", e.getMessage());
      return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
    }
  }

  /**
   * Retrieves rooms associated with a specific hotel.
   *
   * @param hotelId the ID of the hotel
   * @return a list of rooms in the hotel
   */
  @Operation(summary = "Get rooms by hotel ID")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "List of rooms for the hotel"),
    @ApiResponse(responseCode = "404", description = "Hotel not found")
  })
  @GetMapping("/hotel/{hotelId}")
  public ResponseEntity<List<Room>> getRoomsByHotelId(@PathVariable int hotelId) {
    try {
      List<Room> rooms = roomService.getRoomsByHotelId(hotelId);
      logger.debug("Fetched {} rooms for hotel ID {}", rooms.size(), hotelId);
      return ResponseEntity.ok(rooms);
    } catch (RuntimeException e) {
      logger.error("Error getting rooms by hotel ID: {}", e.getMessage());
      return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
    }
  }

  /**
   * Adds a new room to the system.
   *
   * @param room the Room object to add
   * @return the created room, or 400 if input is invalid
   */
  @Operation(summary = "Add a new room")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "201", description = "Room created"),
    @ApiResponse(responseCode = "400", description = "Invalid input"),
    @ApiResponse(responseCode = "404", description = "Hotel not found"),
    @ApiResponse(responseCode = "409", description = "Room already exists"),
    @ApiResponse(responseCode = "500", description = "Internal server error")
  })
  @PreAuthorize("hasRole('ADMIN')")
  @PostMapping
  public ResponseEntity<Object> addRoom(@RequestBody Room room) {
    try {
      int hotelId = room.getHotel().getId();

      // Use service layer to check existence
      if (!hotelService.hotelExistsById(hotelId)) {
        logger.warn("Hotel with ID {} not found", hotelId);
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
          .body(Map.of("error", "Hotel with ID " + hotelId + " not found"));

      }

      List<Room> hotelRooms = roomService.getRoomsByHotelId(hotelId);
      boolean roomExists = hotelRooms.stream()
        .anyMatch(existingRoom -> existingRoom.getRoomNumber() == room.getRoomNumber());

      if (roomExists) {
        logger.warn("Room with number {} already exists in hotel {}",
          room.getRoomNumber(), hotelId);
        return ResponseEntity.status(HttpStatus.CONFLICT)
          .body(Map.of("error", "Room with number " + room.getRoomNumber() + " already exists in this hotel"));

      }

      Room newRoom = roomService.addRoom(room);
      RoomInfo roomInfo = new RoomInfo(
        newRoom.getId(),
        newRoom.getHotel().getId(),
        newRoom.getRoomNumber()
      );
      logger.info("Room with number {} added to hotel ID {}", room.getRoomNumber(), hotelId);
      return ResponseEntity.status(HttpStatus.CREATED).body(roomInfo);

    } catch (RuntimeException e) {
      logger.error("Error adding room", e);
      return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
        .body("Unexpected error: " + e.getMessage());
    }
  }

  /**
   * Deletes a room by its ID.
   *
   * @param id the ID of the room to delete
   * @return 204 No Content if successful, 404 if not found
   */
  @Operation(summary = "Delete a room")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "204", description = "Room deleted"),
    @ApiResponse(responseCode = "404", description = "Room not found")
  })
  @PreAuthorize("hasRole('ADMIN')")
  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteRoom(@PathVariable int id) {
    try {
      roomService.deleteRoom(id);
      return ResponseEntity.noContent().build();
    } catch (RuntimeException e) {
      logger.error("Error deleting room: {}", e.getMessage());
      return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }
  }

  /**
   * Retrieves rooms by hotel ID and room type.
   *
   * @param hotelId  the ID of the hotel
   * @param roomType the type of the room
   * @return list of rooms that match the given hotel and type
   */
  @Operation(summary = "Get rooms by hotel ID and room type")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "List of rooms matching criteria")
  })
  @GetMapping("/hotel/{hotelId}/type/{roomType}")
  public List<Room> getRoomsByHotelIdAndType(@PathVariable int hotelId, @PathVariable RoomType roomType) {
    return roomService.getRoomsByHotelIdAndType(hotelId, roomType);
  }

    /**
     * Retrieves rooms by their capacity.
     *
     * @param hotelId the ID of the hotel
     * @param capacity the capacity of the room
     * @return list of rooms with the specified capacity
     */
    @Operation(summary = "Get rooms by hotel ID and capacity")
    @ApiResponses(value = {
      @ApiResponse(responseCode = "200", description = "List of rooms matching criteria"),
      @ApiResponse(responseCode = "404", description = "No rooms with the specified capacity found or hotel not found")
    })
    @GetMapping("/hotel/{hotelId}/capacity/{capacity}")
    public ResponseEntity<Object> getRoomsByHotelIdAndCapacity(@PathVariable int hotelId, @PathVariable int capacity) {
      try {
        List<Room> rooms = roomService.getRoomsByHotelIdAndCapacity(hotelId, capacity);
        if (rooms.isEmpty()) {
          logger.warn("No rooms with capacity {} found for hotelId: {}", capacity, hotelId);
          return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No rooms with the specified capacity found");
        }
        return ResponseEntity.ok(rooms);
      } catch (IllegalArgumentException e) {
        logger.error("Error: {}", e.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Hotel not found");
      }
    }


}



