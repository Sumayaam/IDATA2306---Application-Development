package edu.ntnu.group8.stayfinder.controller;

import edu.ntnu.group8.stayfinder.dto.AveragePriceResponse;
import edu.ntnu.group8.stayfinder.dto.RoomPricing;
import edu.ntnu.group8.stayfinder.dto.RoomPricingSummary;
import edu.ntnu.group8.stayfinder.entity.Room;
import edu.ntnu.group8.stayfinder.entity.RoomType;
import edu.ntnu.group8.stayfinder.entity.RoomWebsitePricing;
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

  private RoomService roomService;
  private static final Logger logger = LoggerFactory.getLogger(RoomController.class);

  /**
   * Constructs a RoomController with the provided RoomService.
   *
   * @param roomService the RoomService to be used for room operations
   */
  @Autowired
  public RoomController(RoomService roomService) {
    this.roomService = roomService;
  }

  /**
   * Retrieves all rooms in the system.
   *
   * @return a list of all rooms
   */
  @Operation(summary = "Get all rooms")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "List of all rooms")
  })
  @GetMapping
  public List<Room> getAllRooms() {
    return roomService.getAllRooms();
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
    @ApiResponse(responseCode = "201", description = "Room created"
    ),
    @ApiResponse(responseCode = "400", description = "Invalid input")
  })
  @PostMapping
  public ResponseEntity<Object> addRoom(@RequestBody Room room) {
    try {
      // Check if room with same number exists in the same hotel
      List<Room> hotelRooms = roomService.getRoomsByHotelId(room.getHotel().getId());
      boolean roomExists = hotelRooms.stream()
        .anyMatch(existingRoom -> existingRoom.getRoomNumber() ==(room.getRoomNumber()));

      if (roomExists) {
        logger.warn("Room with number {} already exists in hotel {}",
          room.getRoomNumber(), room.getHotel().getId());
        return ResponseEntity.status(HttpStatus.CONFLICT)
          .body("Room with number " + room.getRoomNumber() +
            " already exists in this hotel");
      }

      Room newRoom = roomService.addRoom(room);
      return ResponseEntity.status(HttpStatus.CREATED).body(newRoom);
    } catch (RuntimeException e) {
      logger.error("Error adding room: {}", e.getMessage());
      return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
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
   * Get the room with the minimum price for a specific hotel.
   */
  @Operation(summary = "Get room with the minimum price for a specific hotel")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Room with minimum price found",
        content = @Content(schema = @Schema(implementation = RoomWebsitePricing.class))),
        @ApiResponse(responseCode = "404", description = "Room not found")
    })
  @GetMapping("/hotel/{hotelId}/price/min")
  public ResponseEntity<RoomPricing> getRoomWithMinPriceByHotel(@PathVariable int hotelId) {
    RoomPricing result = roomService.getRoomWithMinPriceByHotel(hotelId);
    if (result == null) {
      return ResponseEntity.notFound().build();
    }
    return ResponseEntity.ok(result);
  }

  /**
   * Get the room with the maximum price for a specific hotel.
   */
  @Operation(summary = "Get room with the maximum price for a specific hotel")
  @GetMapping("/hotel/{hotelId}/price/max")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Room with maximum price found",
        content = @Content(schema = @Schema(implementation = RoomWebsitePricing.class))),
        @ApiResponse(responseCode = "404", description = "Room not found")
    })
  public ResponseEntity<RoomPricing> getRoomWithMaxPriceByHotel(@PathVariable int hotelId) {
    RoomPricing result = roomService.getRoomWithMaxPriceByHotel(hotelId);
    if (result == null) {
      return ResponseEntity.notFound().build();
    }
    return ResponseEntity.ok(result);
  }

  /**
   * Get the average price of all rooms in a specific hotel.
   */
  @Operation(summary = "Get average price of all rooms in a specific hotel")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Average price found",
        content = @Content(schema = @Schema(implementation = AveragePriceResponse.class))),
        @ApiResponse(responseCode = "404", description = "Hotel not found")
    })
  @GetMapping("/hotel/{hotelId}/price/avg")

  public ResponseEntity<AveragePriceResponse> getAveragePriceByHotel(@PathVariable int hotelId) {
    Map<String, Object> result = roomService.getAveragePriceByHotel(hotelId);

    if (result == null || result.isEmpty() || !result.containsKey("averagePrice")) {
      return ResponseEntity.notFound().build();
    }

    Double averagePrice = (Double) result.get("averagePrice");
    String currencyCode = (String) result.get("currencyCode");

    AveragePriceResponse response = new AveragePriceResponse(averagePrice, currencyCode);
    return ResponseEntity.ok(response);
  }

  /**
   * Get all room prices for a specific hotel.
   */
  @Operation(summary = "Get all room prices for a specific hotel")
  @GetMapping("/hotel/{hotelId}/prices")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "List of room prices found",
        content = @Content(schema = @Schema(implementation = RoomPricing.class))),
        @ApiResponse(responseCode = "404", description = "Hotel not found")
    })
  public ResponseEntity<List<RoomPricing>> getAllRoomPricesByHotel(@PathVariable int hotelId) {
    List<RoomPricing> results = roomService.getAllRoomPricesByHotel(hotelId);
    return ResponseEntity.ok(results);
  }

  /**
   * Get room prices for a specific hotel filtered by room type.
   */
  @Operation(summary = "Get room prices for a specific hotel filtered by room type")
  @GetMapping("/hotel/{hotelId}/type/{roomTypeId}/prices")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "List of room prices found",
        content = @Content(schema = @Schema(implementation = RoomPricing.class))),
        @ApiResponse(responseCode = "404", description = "Hotel or room type not found")
    })
  public ResponseEntity<List<RoomPricing>> getRoomPricesByHotelAndRoomType(
    @PathVariable int hotelId,
    @PathVariable int roomTypeId) {
    List<RoomPricing> results = roomService.getRoomPricesByHotelAndRoomType(hotelId, roomTypeId);
    return ResponseEntity.ok(results);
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
        @ApiResponse(responseCode = "200", description = "List of rooms matching criteria")
    })
    @GetMapping("/hotel/{hotelId}/capacity/{capacity}")
    public ResponseEntity<Object> getRoomsByHotelIdAndCapacity(@PathVariable int hotelId, @PathVariable int capacity) {
      try {
        logger.debug("Received request to fetch rooms for hotelId: {} and capacity: {}", hotelId, capacity);
        List<Room> rooms = roomService.getRoomsByHotelIdAndCapacity(hotelId, capacity);
        return ResponseEntity.ok(rooms);
      } catch (IllegalArgumentException e) {
        logger.error("Error: {}", e.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Hotel not found");
      }
    }

  /**
   * Get summarized room pricing for a specific hotel.
   *
   * @param hotelId the ID of the hotel
   * @return a list of maps containing room type, website name, and price
   */
  @GetMapping("/hotel/{hotelId}/pricing-summary")
  public ResponseEntity<List<RoomPricingSummary>> getPricingSummary(@PathVariable int hotelId) {
    List<RoomPricingSummary> summaries = roomService.getRoomPricingSummary(hotelId);
    return ResponseEntity.ok(summaries);
  }

}



