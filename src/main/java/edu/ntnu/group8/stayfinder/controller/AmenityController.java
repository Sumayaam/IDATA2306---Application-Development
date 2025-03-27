package edu.ntnu.group8.stayfinder.controller;

import edu.ntnu.group8.stayfinder.entity.Amenity;
import edu.ntnu.group8.stayfinder.service.AmenityService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/amenities")
public class AmenityController {

  private AmenityService amenityService;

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
  @GetMapping("/search")
  public ResponseEntity<List<Amenity>> getAmenitiesByNames(@RequestParam List<String> amenityNames) {
    List<Amenity> amenities = amenityService.getAmenitiesByNames(amenityNames);
    return new ResponseEntity<>(amenities, HttpStatus.OK);
  }



  // TODO: Implement the methods for the AmenityController here!

}
