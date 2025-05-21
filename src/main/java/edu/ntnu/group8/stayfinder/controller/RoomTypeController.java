package edu.ntnu.group8.stayfinder.controller;

import edu.ntnu.group8.stayfinder.service.RoomTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * Controller for handling requests related to RoomType entities.
 * Will be used to manage room types in the system, later in the development phase.
 * But currently, it is not implemented.
 */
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


}
