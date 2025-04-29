package edu.ntnu.group8.stayfinder.controller;

import edu.ntnu.group8.stayfinder.entity.Amenity;
import edu.ntnu.group8.stayfinder.entity.Hotel;
import edu.ntnu.group8.stayfinder.service.HotelService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import java.time.LocalDate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/hotels")
public class HotelController {

  private HotelService hotelService;

  @Autowired
  public HotelController(HotelService hotelService) {
    this.hotelService = hotelService;
  }

  @Operation(summary = "Get all hotels (not hidden)", description = "Returns a list of all hotels available (not hidden).")
  @ApiResponses(value = {
      @ApiResponse(responseCode = "200", description = "Successfully fetched hotels"),
      @ApiResponse(responseCode = "500", description = "Internal server error")
  })
  @GetMapping
  public ResponseEntity<List<Hotel>> getAllHotels() {
    List<Hotel> hotels = hotelService.getAllVisibleHotels();
    return new ResponseEntity<>(hotels, HttpStatus.OK);
  }

  @Operation(summary = "Admin: Get all hotels (including hidden)", description = "Admin endpoint to view all hotels.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Successfully fetched all hotels"),
    @ApiResponse(responseCode = "403", description = "Forbidden - Admins only"),
    @ApiResponse(responseCode = "500", description = "Internal server error")
  })
  @GetMapping("/admin/all")
  @PreAuthorize("hasRole('ADMIN')")
  public ResponseEntity<List<Hotel>> getAllHotelsAdmin() {
    List<Hotel> hotels = hotelService.getAllHotels();
    return new ResponseEntity<>(hotels, HttpStatus.OK);
  }

  @Operation(summary = "Admin: Update hotel visibility", description = "Allows admin to hide or unhide a hotel.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Hotel visibility updated successfully"),
    @ApiResponse(responseCode = "404", description = "Hotel not found"),
    @ApiResponse(responseCode = "403", description = "Forbidden - Admins only"),
    @ApiResponse(responseCode = "500", description = "Internal server error")
  })
  @PutMapping("/admin/{id}/visibility")
  @PreAuthorize("hasRole('ADMIN')")
  public ResponseEntity<Hotel> updateHotelVisibility(
    @PathVariable int id,
    @RequestParam boolean visible
  ) {
    try {
      Hotel updatedHotel = hotelService.updateHotelVisibility(id, visible);
      return ResponseEntity.ok(updatedHotel);
    } catch (RuntimeException e) {
      throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Hotel not found", e);
    }
  }


  @Operation(summary = "Search hotels by destination, check-in and check-out date, and rooms and guests",
    description = "Returns a list of hotels available for the specified criteria.")
  @ApiResponses(value = {
      @ApiResponse(responseCode = "200", description = "Successfully fetched hotels"),
      @ApiResponse(responseCode = "500", description = "Internal server error")
  })
  @GetMapping("/search")
  public ResponseEntity<List<Hotel>> searchHotels(
    @RequestParam String destination,
    @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fromDate,
    @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate toDate,
    @RequestParam int numberOfRooms,
    @RequestParam int guests
  ) {
    List<Hotel> hotels = hotelService.findAvailableHotelsByDestinationAndGuestCriteria(
      destination, fromDate, toDate, numberOfRooms, guests
    );
    return ResponseEntity.ok(hotels);
  }

  @Operation(summary = "Get hotels by name", description = "Returns a list of hotels whose name contains any of the given search terms.")
  @ApiResponses(value = {
      @ApiResponse(responseCode = "200", description = "Successfully fetched hotels"),
      @ApiResponse(responseCode = "500", description = "Internal server error")
  })
  @CrossOrigin(origins = "http://localhost:63342")
  @GetMapping("/search/by-names")
  public ResponseEntity<List<Hotel>> getHotelsByNames(@RequestParam List<String> hotelNames) {
    List<Hotel> hotels = hotelService.getHotelsByNames(hotelNames);
    return new ResponseEntity<>(hotels, HttpStatus.OK);
  }

  @Operation(summary = "Get a hotel by ID", description = "Retrieves a specific hotel from the database.")
  @ApiResponses(value = {
      @ApiResponse(responseCode = "200", description = "Hotel found"),
      @ApiResponse(responseCode = "404", description = "Hotel not found")
  })
  @GetMapping("/{id}")
  public ResponseEntity<Hotel> getHotelById(@PathVariable int id) {
    try {
      Hotel hotel = hotelService.getHotelById(id);
      return ResponseEntity.ok(hotel);
    } catch (RuntimeException e) {
      throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Hotel not found", e);
    }
  }

  @Operation(summary = "Add a new hotel", description = "Adds a new hotel to the database.")
  @ApiResponses(value = {
      @ApiResponse(responseCode = "201", description = "Hotel successfully created"),
      @ApiResponse(responseCode = "400", description = "Invalid input")
  })
  @PostMapping
  public ResponseEntity<Hotel> addHotel(@RequestBody Hotel hotel) {
    try {
      Hotel createdHotel = hotelService.addHotel(hotel);
      return new ResponseEntity<>(createdHotel, HttpStatus.CREATED);
    } catch (Exception e) {
      return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
    }
  }

  @Operation(summary = "Update an existing hotel", description = "Updates an existing hotel in the database.")
  @ApiResponses(value = {
      @ApiResponse(responseCode = "200", description = "Hotel successfully updated"),
      @ApiResponse(responseCode = "400", description = "Invalid input")
  })
  @PutMapping("/{id}")
  public ResponseEntity<Hotel> updateHotel(@PathVariable int id, @RequestBody Hotel hotel) {
    try {
      Hotel updatedHotel = hotelService.updateHotel(id, hotel);
      return new ResponseEntity<>(updatedHotel, HttpStatus.OK);
    } catch (RuntimeException e) {
      return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
  }

  @Operation(summary = "Delete a hotel", description = "Deletes a hotel from the database.")
  @ApiResponses(value = {
      @ApiResponse(responseCode = "200", description = "Hotel successfully deleted"),
      @ApiResponse(responseCode = "500", description = "Internal server error")
  })
  @DeleteMapping("/{id}")
  public ResponseEntity<String> deleteHotel(@PathVariable int id) {
    try {
      hotelService.deleteHotel(id);
      return ResponseEntity.ok("Hotel deleted successfully");
    } catch (Exception e) {
      return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
          .body("Error deleting hotel");
    }
  }

  @CrossOrigin(origins = "http://localhost:63342")
  @GetMapping("/search/city")
  public ResponseEntity<List<Hotel>> searchByCity(@RequestParam String city) {
    return ResponseEntity.ok(hotelService.searchHotelsByCity(city));
  }

  @GetMapping("/search/country")
  public ResponseEntity<List<Hotel>> searchByCountry(@RequestParam String country) {
    return ResponseEntity.ok(hotelService.searchHotelsByCountry(country));
  }

  @CrossOrigin(origins = "http://localhost:63342")
  @GetMapping("/{hotelId}/amenities")
  public ResponseEntity<List<Amenity>> getAmenitiesForHotel(@PathVariable int hotelId) {
    List<Amenity> amenities = hotelService.getAmenitiesForHotel(hotelId);
    return ResponseEntity.ok(amenities);
  }

  @GetMapping("/search/location-type")
  public ResponseEntity<List<Hotel>> searchByLocationType(@RequestParam String locationType) {
    return ResponseEntity.ok(hotelService.searchHotelsByLocationType(locationType));
  }

  @GetMapping("/search/description")
  public ResponseEntity<List<Hotel>> searchByDescription(@RequestParam String description) {
    return ResponseEntity.ok(hotelService.searchHotelsByDescription(description));
  }

  @GetMapping("/search/stars")
  public ResponseEntity<List<Hotel>> searchByStars(@RequestParam int stars) {
    return ResponseEntity.ok(hotelService.searchHotelsByStars(stars));
  }

}
