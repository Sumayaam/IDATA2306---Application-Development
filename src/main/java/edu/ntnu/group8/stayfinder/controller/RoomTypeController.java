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

  @Autowired
  private RoomTypeService roomTypeService;

  /**
   * Get all room types.
   * @return List of all room types.
   */
  @GetMapping
  public ResponseEntity<List<RoomType>> getAllRoomTypes() {
    List<RoomType> roomTypes = roomTypeService.getAllRoomTypes();
    return new ResponseEntity<>(roomTypes, HttpStatus.OK);
  }

  /**
   * Get a room type by its ID.
   * @param id Room type ID.
   * @return Room type if found, otherwise 404.
   */
  @GetMapping("/{id}")
  public ResponseEntity<RoomType> getRoomTypeById(@PathVariable int id) {
    Optional<RoomType> roomType = roomTypeService.getRoomTypeById(id);
    return roomType.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
        .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
  }

  /**
   * Find a room type by its name.
   * @param name Room type name.
   * @return Room type if found, otherwise 404.
   */
  @GetMapping("/search")
  public ResponseEntity<RoomType> getRoomTypeByName(@RequestParam String name) {
    Optional<RoomType> roomType = roomTypeService.getRoomTypeByName(name);
    return roomType.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
        .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
  }

  /**
   * Create a new room type.
   * @param roomType RoomType object.
   * @return Created room type.
   */
  @PostMapping
  public ResponseEntity<RoomType> createRoomType(@RequestBody RoomType roomType) {
    if (roomTypeService.roomTypeExists(roomType.getName())) {
      return new ResponseEntity<>(HttpStatus.CONFLICT);
    }
    RoomType savedRoomType = roomTypeService.saveRoomType(roomType);
    return new ResponseEntity<>(savedRoomType, HttpStatus.CREATED);
  }

  /**
   * Update an existing room type.
   * @param id Room type ID.
   * @param roomType Updated room type object.
   * @return Updated room type or 404 if not found.
   */
  @PutMapping("/{id}")
  public ResponseEntity<RoomType> updateRoomType(@PathVariable int id, @RequestBody RoomType roomType) {
    if (roomTypeService.getRoomTypeById(id).isPresent()) {
      roomType.setId(id);
      RoomType updatedRoomType = roomTypeService.saveRoomType(roomType);
      return new ResponseEntity<>(updatedRoomType, HttpStatus.OK);
    } else {
      return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
  }

  /**
   * Delete a room type by its ID.
   * @param id Room type ID.
   * @return No content if deleted, 404 if not found.
   */
  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteRoomType(@PathVariable int id) {
    if (roomTypeService.getRoomTypeById(id).isPresent()) {
      roomTypeService.deleteRoomType(id);
      return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    } else {
      return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
  }
}
