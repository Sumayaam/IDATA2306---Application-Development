package edu.ntnu.group8.stayfinder.controller;

import edu.ntnu.group8.stayfinder.entity.Amenity;
import edu.ntnu.group8.stayfinder.service.AmenityService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

/**
 * Controller for managing amenities.
 */
@RestController
@RequestMapping("/api/amenities")
@CrossOrigin(origins = "http://localhost:63343") // TODO: Remove before production
public class AmenityController {

  private final AmenityService amenityService;
  private static final Logger logger = LoggerFactory.getLogger(AmenityController.class);

  /**
   * Constructs an AmenityController with the provided AmenityService.
   *
   * @param amenityService service for managing amenities
   */
  @Autowired
  public AmenityController(AmenityService amenityService) {
    this.amenityService = amenityService;
  }

  /**
   * Retrieves all amenities.
   *
   * @return List of all amenities.
   */
  @Operation(summary = "Get all amenities",
      description = "Returns a list of all amenities available.")
  @ApiResponses({@ApiResponse(responseCode = "200", description = "Successfully fetched amenities"),
    @ApiResponse(responseCode = "500", description = "Internal server error")})
  @GetMapping
  @CrossOrigin(origins = "http://localhost:63342") // TODO: Remove before production
  public ResponseEntity<List<Amenity>> getAllAmenities() {
    logger.info("Fetching all amenities");
    List<Amenity> amenities = amenityService.getAllAmenities();
    return ResponseEntity.ok(amenities);
  }

  /**
   * Retrieves amenities whose name contains any of the given search terms.
   *
   * @param amenityNames The list of search terms.
   * @return List of matching amenities.
   */
  @Operation(summary = "Search amenities by name", description = "Returns a list of amenities "
      +
      "matching any given name.")
  @ApiResponses({
    @ApiResponse(responseCode = "200", description = "Successfully fetched matching amenities"),
    @ApiResponse(responseCode = "500", description = "Internal server error")})
  @GetMapping("/search")
  @CrossOrigin(origins = "http://localhost:63342") // TODO: Remove before production
  public ResponseEntity<List<Amenity>> getAmenitiesByNames(
      @RequestParam List<String> amenityNames) {
    logger.info("Searching for amenities with names: {}", amenityNames);
    List<Amenity> amenities = amenityService.getAmenitiesByNames(amenityNames);
    return ResponseEntity.ok(amenities);
  }

  /**
   * Retrieves an amenity by its ID.
   *
   * @param id The ID of the amenity.
   * @return The amenity with the given ID.
   */
  @Operation(summary = "Get amenity by ID",
      description = "Retrieves a specific amenity from the database.")
  @ApiResponses({@ApiResponse(responseCode = "200", description = "Amenity found"),
    @ApiResponse(responseCode = "404", description = "Amenity not found")})
  @GetMapping("/{id}")
  public ResponseEntity<Amenity> getAmenityById(@PathVariable int id) {
    logger.info("Fetching amenity with ID: {}", id);
    try {
      Amenity amenity = amenityService.getAmenityById(id);
      return ResponseEntity.ok(amenity);
    } catch (RuntimeException e) {
      logger.error("Amenity with ID {} not found", id, e);
      throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Amenity not found", e);
    }
  }

  /**
   * Adds a new amenity.
   *
   * @param amenity The amenity to be added.
   * @return The created amenity.
   */
  @PreAuthorize("hasRole('ADMIN')")
  @Operation(summary = "Admin: Add new amenity",
      description = "Adds a new amenity to the database.")
  @ApiResponses({@ApiResponse(responseCode = "201", description = "Amenity successfully created"),
    @ApiResponse(responseCode = "400", description = "Invalid input"),
    @ApiResponse(responseCode = "403", description = "Forbidden - Admins only")})
  @PostMapping
  public ResponseEntity<Amenity> addAmenity(@RequestBody Amenity amenity) {
    logger.info("Adding new amenity: {}", amenity.getAmenityName());
    try {
      Amenity createdAmenity = amenityService.addAmenity(amenity);
      logger.info("Amenity created with ID: {}", createdAmenity.getId());
      return new ResponseEntity<>(createdAmenity, HttpStatus.CREATED);
    } catch (Exception e) {
      logger.error("Error adding amenity", e);
      return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
    }
  }

  /**
   * Updates an existing amenity.
   *
   * @param id      The ID of the amenity to update.
   * @param amenity The updated amenity data.
   * @return The updated amenity.
   */
  @PreAuthorize("hasRole('ADMIN')")
  @Operation(summary = "Admin: Update existing amenity",
      description = "Updates an existing amenity in the database.")
  @ApiResponses({@ApiResponse(responseCode = "200", description = "Amenity successfully updated"),
    @ApiResponse(responseCode = "400", description = "Invalid input"),
    @ApiResponse(responseCode = "403", description = "Forbidden - Admins only"),
    @ApiResponse(responseCode = "404", description = "Amenity not found")})
  @PutMapping("/{id}")
  public ResponseEntity<Amenity> updateAmenity(@PathVariable int id, @RequestBody Amenity amenity) {
    logger.info("Updating amenity with ID: {}", id);
    try {
      Amenity updatedAmenity = amenityService.updateAmenity(id, amenity);
      logger.info("Successfully updated amenity with ID: {}", id);
      return ResponseEntity.ok(updatedAmenity);
    } catch (RuntimeException e) {
      logger.error("Error updating amenity with ID: {}", id, e);
      throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Amenity not found", e);
    }
  }

  /**
   * Deletes an amenity.
   *
   * @param id The ID of the amenity to delete.
   * @return A success message if deletion was successful.
   */
  @PreAuthorize("hasRole('ADMIN')")
  @Operation(summary = "Admin: Delete amenity",
      description = "Deletes an amenity from the database.")
  @ApiResponses({@ApiResponse(responseCode = "204", description = "Amenity successfully deleted"),
    @ApiResponse(responseCode = "403", description = "Forbidden - Admins only"),
    @ApiResponse(responseCode = "500", description = "Internal server error")})
  @DeleteMapping("/{id}")
  public ResponseEntity<String> deleteAmenity(@PathVariable int id) {
    logger.info("Deleting amenity with ID: {}", id);
    try {
      amenityService.deleteAmenity(id);
      logger.info("Successfully deleted amenity with ID: {}", id);
      return ResponseEntity.noContent().build();
    } catch (Exception e) {
      logger.error("Error deleting amenity with ID: {}", id, e);
      return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error deleting amenity");
    }
  }
}