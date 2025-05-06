package edu.ntnu.group8.stayfinder.controller;

import edu.ntnu.group8.stayfinder.dto.HotelFilterRequest;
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

  /**
   * Get all hotels (not hidden).
   *
   * @return all hotels that are not hidden.
   */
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

  /**
   * Get all hotels (including hidden).
   *
   * @return all hotels, with any visibility status.
   */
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

  /**
   * Update hotel visibility.
   *
   * @param id the ID of the hotel to update.
   * @param visible {@code true} to show the hotel, {@code false} to hide it.
   * @return the updated hotel.
   */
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

  @PostMapping("/filter")
  public ResponseEntity<List<Hotel>> filterHotels(@RequestBody HotelFilterRequest request) {
    List<Hotel> filteredHotels = hotelService.getFilteredHotels(request);
    return ResponseEntity.ok(filteredHotels);
  }


  /**
   * Search hotels by destination, check-in and check-out date, number of rooms, and guests.
   *
   * @param destination the destination to search for. Can be a hotel name, a city, or country.
   * @param fromDate the check-in date.
   * @param toDate the check-out date.
   * @param numberOfRooms the number of rooms to book.
   * @param guests the total number of guests.
   * @return a list of hotels that match the search criteria.
   */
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

  /**
   * Get hotels by name.
   *
   * @param hotelNames the list of hotel names to search for.
   * @return a list of hotels whose names contain any of the given search terms.
   */
  @Operation(summary = "Get hotels by name", description = "Returns a list of hotels whose name contains any of the given search terms.")
  @ApiResponses(value = {
      @ApiResponse(responseCode = "200", description = "Successfully fetched hotels"),
      @ApiResponse(responseCode = "500", description = "Internal server error")
  })
  @GetMapping("/search/by-names")
  public ResponseEntity<List<Hotel>> getHotelsByNames(@RequestParam List<String> hotelNames) {
    List<Hotel> hotels = hotelService.getHotelsByNames(hotelNames);
    return new ResponseEntity<>(hotels, HttpStatus.OK);
  }

  /**
   * Get a hotel by ID.
   *
   * @param id the ID of the hotel to retrieve.
   * @return the hotel with the specified ID.
   */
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

  /**
   * Add a new hotel.
   *
   * @param hotel the hotel to add.
   * @return the created hotel.
   */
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

  /**
   * Update an existing hotel.
   *
   * @param id the ID of the hotel to update.
   * @param hotel the updated hotel information.
   * @return the updated hotel.
   */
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


  /**
   * Delete a hotel.
   *
   * @param id the ID of the hotel to delete.
   * @return a message indicating the result of the operation.
   */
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


  @GetMapping("/search/city")
  public ResponseEntity<List<Hotel>> searchByCity(@RequestParam String city) {
    return ResponseEntity.ok(hotelService.searchHotelsByCity(city));
  }

  @GetMapping("/search/country")
  public ResponseEntity<List<Hotel>> searchByCountry(@RequestParam String country) {
    return ResponseEntity.ok(hotelService.searchHotelsByCountry(country));
  }

  /**
   * Get amenities for a specific hotel.
   *
   * @param hotelId the ID of the hotel for which to fetch amenities.
   * @return a ResponseEntity containing a list of amenities.
   * @throws ResponseStatusException if the hotel is not found.
   */
  @Operation(summary = "Get amenities for a specific hotel", description = "Returns a list of amenities for the specified hotel.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Successfully fetched amenities"),
    @ApiResponse(responseCode = "404", description = "Hotel not found"),
    @ApiResponse(responseCode = "500", description = "Internal server error")
  })
  @GetMapping("/{hotelId}/amenities")
  public ResponseEntity<List<Amenity>> getAmenitiesForHotel(@PathVariable int hotelId) {
    try {
      List<Amenity> amenities = hotelService.getAmenitiesForHotel(hotelId);
      return ResponseEntity.ok(amenities);
    } catch (RuntimeException e) {
      throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Hotel not found", e);
    } catch (Exception e) {
      return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
    }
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
