package edu.ntnu.group8.stayfinder.controller;

import edu.ntnu.group8.stayfinder.entity.Amenity;
import edu.ntnu.group8.stayfinder.service.AmenityService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/amenities")
public class AmenityController {

  private AmenityService amenityService;
  private static final Logger logger = LoggerFactory.getLogger(AmenityController.class);


  /**
   * Constructor for the AmenityController
   *
   * @param amenityService the service class for managing Amenity entities
   */
  @Autowired
  public AmenityController(AmenityService amenityService) {
    this.amenityService = amenityService;
  }

  /**
   * Get all amenities.
   *
   * @return List of all amenities.
   */
  @Operation(summary = "Get all amenities", description = "Returns a list of all amenities available.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Successfully fetched amenities"),
    @ApiResponse(responseCode = "500", description = "Internal server error") //TODO: Double check responses
  })
  @GetMapping
  @CrossOrigin(origins = "http://localhost:63343")  // TODO: Temporary for testing
  public ResponseEntity<List<Amenity>> getAllAmenities() {
    List<Amenity> amenities = amenityService.getAllAmenities();
    return new ResponseEntity<>(amenities, HttpStatus.OK);
  }

  /**
   * Get amenities whose name contains any of the given search terms.
   *
   * @param amenityNames The list of search terms.
   * @return List of matching amenities.
   */
  @Operation(summary = "Get amenities by name", description = "Returns a list of amenities whose name contains any of the given search terms.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Successfully fetched amenities"),
    @ApiResponse(responseCode = "500", description = "Internal server error")
  })
  @CrossOrigin(origins = "http://localhost:63343")  // TODO: Temporary for testing
  @GetMapping("/search")
  public ResponseEntity<List<Amenity>> getAmenitiesByNames(@RequestParam List<String> amenityNames) {
    List<Amenity> amenities = amenityService.getAmenitiesByNames(amenityNames);
    return new ResponseEntity<>(amenities, HttpStatus.OK);
  }

  /**
   * Add a new amenity.
   *
   * @param amenity The amenity object to be added.
   * @return The created amenity.
   */
  @Operation(summary = "Add a new amenity", description = "Adds a new amenity to the database.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "201", description = "Amenity successfully created"),
    @ApiResponse(responseCode = "400", description = "Invalid input")
  })
  @PostMapping
  public ResponseEntity<Amenity> addAmenity(@RequestBody Amenity amenity) {
    logger.info("Received amenity_name: {}", amenity.getAmenityName());
    logger.info("Received amenity_description: {}", amenity.getAmenityDescription());

    try {
      Amenity createdAmenity = amenityService.addAmenity(amenity);
      logger.info("Successfully created amenity: {}", createdAmenity.getAmenityName());
      return new ResponseEntity<>(createdAmenity, HttpStatus.CREATED);
    } catch (Exception e) {
      logger.error("Error while creating amenity: {}", e.getMessage(), e);
      return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
    }
  }

  /**
   * Update an existing amenity.
   */
  @Operation(summary = "Update an existing amenity", description = "Updates an existing amenity in the database.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Amenity successfully updated"),
    @ApiResponse(responseCode = "400", description = "Invalid input")
  })
  @PutMapping("/{id}")
  public Amenity updateAmenity(@PathVariable int id, @RequestBody Amenity amenity) {
    return amenityService.updateAmenity(id, amenity);
  }

  /**
   * Delete an amenity.
   */
  @DeleteMapping("/{id}")
  public ResponseEntity<String> deleteAmenity(@PathVariable int id) {
    try {
      amenityService.deleteAmenity(id);
      return ResponseEntity.ok("Amenity deleted successfully");
    } catch (Exception e) {
      return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
        .body("Error deleting amenity");
    }
  }




  // TODO: Implement the methods for the AmenityController here!

}
