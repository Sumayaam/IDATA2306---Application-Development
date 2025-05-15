package edu.ntnu.group8.stayfinder.controller;

import edu.ntnu.group8.stayfinder.dto.HotelSummary;
import edu.ntnu.group8.stayfinder.entity.Hotel;
import edu.ntnu.group8.stayfinder.service.ViewedHotelService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controller for handling hotel view tracking and retrieval of popular hotels.
 */
@CrossOrigin(origins = "http://localhost:63342")
@RestController
@RequestMapping("/api/viewed-hotels")
public class ViewedHotelController {

  private static final Logger logger = LoggerFactory.getLogger(ViewedHotelController.class);

  @Autowired
  private ViewedHotelService viewedHotelService;

  /**
   * Track a hotel view for a user.
   *
   * @param payload a map containing userId and hotelId
   * @return ResponseEntity indicating the result of the operation
   */
  @Operation(summary = "Track a hotel view for a user")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "View tracked successfully"),
    @ApiResponse(responseCode = "400", description = "Invalid input", content = @Content)
  })
  @PostMapping
  public ResponseEntity<Void> trackView(@RequestBody Map<String, Integer> payload) {
    Integer userId = payload.get("userId"); // NULL allowed
    Integer hotelId = payload.get("hotelId");

    logger.info("Tracking hotel view: userId={}, hotelId={}", userId, hotelId);

    viewedHotelService.trackHotelView(userId, hotelId);
    return ResponseEntity.ok().build();
  }

  /**
   * Get the most popular hotels based on view count.
   *
   * @param limit the maximum number of hotels to return
   * @return a list of popular hotels
   */
  @Operation(summary = "Get the most popular hotels by view count")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "List of popular hotels")
  })
  @CrossOrigin(origins = "http://localhost:63342")  // TODO: Temporary for testing
  @GetMapping("/popular-hotels")
  public List<HotelSummary> getPopularHotels(@RequestParam(defaultValue = "10") int limit) {
    logger.info("Fetching top {} most viewed hotels", limit);
    List<Hotel> hotels = viewedHotelService.getMostViewedHotels(limit);
    return convertToHotelSummaries(hotels);
  }

  /**
   * Get recently viewed hotels for a specific user.
   *
   *
   * @param userId the ID of the user
   *
   * @param limit the maximum number of hotels to return
   * @return a list of recently viewed hotels
   */
  @Operation(summary = "Get recently viewed hotels for a specific user")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "List of recently viewed hotels"),
    @ApiResponse(responseCode = "404", description = "User not found")
  })
  @GetMapping("/users/{userId}/recent-views")
  public List<HotelSummary> getRecentViews(@PathVariable int userId,
                                           @RequestParam(defaultValue = "10") int limit) {
    logger.info("Fetching {} most recent views for userId={}", limit, userId);
    List<Hotel> hotels = viewedHotelService.getRecentHotelsForUser(userId, limit);
    return convertToHotelSummaries(hotels);
  }

  /**
   * Convert a list of Hotel entities to a list of HotelSummary DTOs.
   *
   * <p>HotelSummaryDTOs include hotel name, location (city + country), and the
   * name of the folder where images are stored.</p>
   *
   * @param hotels the list of Hotel entities
   * @return a list of HotelSummary DTOs
   */
  private List<HotelSummary> convertToHotelSummaries(List<Hotel> hotels) {
    return hotels.stream()
      .map(hotel -> new HotelSummary(
        hotel.getId(),
        hotel.getName(),
        hotel.getCity(),
        hotel.getCountry(),
        hotel.getPhotoFolder()
      ))
      .toList();
  }

}
