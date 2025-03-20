package edu.ntnu.group8.stayfinder.controller;

import edu.ntnu.group8.stayfinder.entity.Hotel;
import edu.ntnu.group8.stayfinder.service.HotelService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/hotels")
public class HotelController {

  private HotelService hotelService;

  /**
   * Constructor for the HotelController
   *
   * @param hotelService the service class for managing Hotel entities
   */
  @Autowired
  public HotelController(HotelService hotelService) {
    this.hotelService = hotelService;
  }

  // TODO: Implement the methods for the HotelController here!

  /**
   * Get all hotels.
   *
   * @return List of all hotels.
   */
  @Operation(summary = "Get all hotels", description = "Returns a list of all hotels available.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Successfully fetched hotels"),
    @ApiResponse(responseCode = "500", description = "Internal server error") //TODO: Double check responses
  })
  @GetMapping
  public ResponseEntity<List<Hotel>> getAllHotels() {
    List<Hotel> hotels = hotelService.getAllHotels();
    return new ResponseEntity<>(hotels, HttpStatus.OK);
  }
}

