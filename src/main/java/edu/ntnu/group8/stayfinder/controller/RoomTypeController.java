package edu.ntnu.group8.stayfinder.controller;

import edu.ntnu.group8.stayfinder.entity.RoomType;
import edu.ntnu.group8.stayfinder.service.RoomTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/room-types")
public class RoomTypeController {

  private RoomTypeService roomTypeService;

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
