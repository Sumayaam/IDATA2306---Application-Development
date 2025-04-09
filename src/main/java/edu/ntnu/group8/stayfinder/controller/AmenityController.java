package edu.ntnu.group8.stayfinder.controller;

import edu.ntnu.group8.stayfinder.entity.Amenity;
import edu.ntnu.group8.stayfinder.service.AmenityService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/amenities")
@CrossOrigin(origins = "http://localhost:63343")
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
  @CrossOrigin(origins = "http://localhost:63342")  // TODO: Temporary for testing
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
  @CrossOrigin(origins = "http://localhost:63342")  // TODO: Temporary for testing
  @GetMapping("/search")
  public ResponseEntity<List<Amenity>> getAmenitiesByNames(@RequestParam List<String> amenityNames) {
    List<Amenity> amenities = amenityService.getAmenitiesByNames(amenityNames);
    return new ResponseEntity<>(amenities, HttpStatus.OK);
  }

  /**
   * Get an amenity by ID.
   *
   * @param id The ID of the amenity to retrieve.
   * @return The amenity with the given ID.
   */
  @Operation(summary = "Get an amenity by ID", description = "Retrieves a specific amenity from the database.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Amenity found"),
    @ApiResponse(responseCode = "404", description = "Amenity not found")
  })
  @GetMapping("/{id}")
  public ResponseEntity<Amenity> getAmenityById(@PathVariable int id) {
    try {
      Amenity amenity = amenityService.getAmenityById(id);
      return ResponseEntity.ok(amenity);
    } catch (RuntimeException e) {
      throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Amenity not found", e);
    }
  }

  /**
   * Add a new amenity.
   *
   * @param amenity The amenity object to be added.
   * @return The created amenity.
   */
  @PreAuthorize("hasRole('ADMIN')")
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
  @Operation(summary = "Delete an amenity", description = "Deletes an amenity from the database.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Amenity successfully deleted"),
    @ApiResponse(responseCode = "500", description = "Internal server error")
  })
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
