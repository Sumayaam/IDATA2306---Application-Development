package edu.ntnu.group8.stayfinder.controller;

import edu.ntnu.group8.stayfinder.service.RoomTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@SuppressWarnings("checkstyle:MissingJavadocType")
@RestController
@RequestMapping("/api/room-types")
public class RoomTypeController {

  private final RoomTypeService roomTypeService;

  /**
   * Constructor for the RoomTypeController.
   *
   * @param roomTypeService the service class for managing RoomType entities
   */
  @Autowired
  public RoomTypeController(RoomTypeService roomTypeService) {
    this.roomTypeService = roomTypeService;
  }

  // TODO: Implement the methods for the RoomTypeController here!

}
