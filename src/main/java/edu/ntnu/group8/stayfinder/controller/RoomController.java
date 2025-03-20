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
  private RoomService roomService;
  private static final Logger logger = LoggerFactory.getLogger(RoomController.class);

  /**
   * Constructor for the RoomController.
   *
   * @param roomService the service class for managing Room entities
   */
  @Autowired
  public RoomController(RoomService roomService) {
    this.roomService = roomService;
  }

  // TODO: Implement the methods for the RoomController here!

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
}
