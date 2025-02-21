package edu.ntnu.group8.stayfinder.controller;

import edu.ntnu.group8.stayfinder.entity.Amenity;
import edu.ntnu.group8.stayfinder.service.AmenityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/amenities")
public class AmenityController {

  @Autowired
  private AmenityService amenityService;

  // GET all amenities
  @GetMapping
  public ResponseEntity<List<Amenity>> getAllAmenities() {
    List<Amenity> amenities = amenityService.findAmenitiesByName(""); // Fetch all amenities by passing an empty string
    return new ResponseEntity<>(amenities, HttpStatus.OK);
  }

  // GET amenities by name
  @GetMapping("/search/name")
  public ResponseEntity<List<Amenity>> getAmenitiesByName(@RequestParam String name) {
    List<Amenity> amenities = amenityService.findAmenitiesByName(name);
    return new ResponseEntity<>(amenities, HttpStatus.OK);
  }

  // GET amenities by description
  @GetMapping("/search/description")
  public ResponseEntity<List<Amenity>> getAmenitiesByDescription(@RequestParam String description) {
    List<Amenity> amenities = amenityService.findAmenitiesByDescription(description);
    return new ResponseEntity<>(amenities, HttpStatus.OK);
  }

  // GET amenity by ID
  @GetMapping("/{id}")
  public ResponseEntity<Amenity> getAmenityById(@PathVariable Integer id) {
    Optional<Amenity> amenity = amenityService.findAmenityById(id);
    if (amenity.isPresent()) {
      return new ResponseEntity<>(amenity.get(), HttpStatus.OK);
    } else {
      return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
  }

  // POST a new amenity
  @PostMapping
  public ResponseEntity<Amenity> createAmenity(@RequestBody Amenity amenity) {
    Amenity savedAmenity = amenityService.saveAmenity(amenity);
    return new ResponseEntity<>(savedAmenity, HttpStatus.CREATED);
  }

  // PUT (update) an existing amenity
  @PutMapping("/{id}")
  public ResponseEntity<Amenity> updateAmenity(@PathVariable Integer id, @RequestBody Amenity amenity) {
    Optional<Amenity> existingAmenity = amenityService.findAmenityById(id);
    if (existingAmenity.isPresent()) {
      amenity.setAmenityId(id); // Ensure the ID is set for the update
      Amenity updatedAmenity = amenityService.saveAmenity(amenity);
      return new ResponseEntity<>(updatedAmenity, HttpStatus.OK);
    } else {
      return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
  }

  // DELETE an amenity by ID
  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteAmenity(@PathVariable Integer id) {
    Optional<Amenity> amenity = amenityService.findAmenityById(id);
    if (amenity.isPresent()) {
      amenityService.deleteAmenity(id);
      return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    } else {
      return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
  }
}
