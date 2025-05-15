package edu.ntnu.group8.stayfinder.controller;

import edu.ntnu.group8.stayfinder.dto.BookingRequest;
import edu.ntnu.group8.stayfinder.dto.BookingResponse;
import edu.ntnu.group8.stayfinder.entity.BookedRoom;
import edu.ntnu.group8.stayfinder.security.AccessUserDetails;
import edu.ntnu.group8.stayfinder.service.BookingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

/**
 * Controller for handling booking-related requests.
 */
@RestController
@RequestMapping("/api/bookings")
public class BookingController {

  private final BookingService bookingService;
  private static final Logger logger = LoggerFactory.getLogger(BookingController.class);

  /**
   * Constructs a BookingController with the provided BookingService.
   *
   * @param bookingService service for managing bookings
   *
   */
  @Autowired
  public BookingController(BookingService bookingService) {
    this.bookingService = bookingService;
  }

  /**
   * Create a new booking.
   *
   * @param request     the booking request containing user ID, room IDs, and date range
   * @param userDetails the authenticated user details
   * @return a response entity with the booking number or an error message
   */
  @Operation(summary = "Create a new booking",
      description = "Creates a booking for one or more rooms for a given user and date range. "
        +
        "Returns a booking number.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "201", description = "Booking successfully created"),
    @ApiResponse(responseCode = "400", description = "Invalid input or unavailable room"),
    @ApiResponse(responseCode = "500", description = "Internal server error")})
  @PostMapping
  public ResponseEntity<Map<String, Object>> createBooking(@RequestBody BookingRequest request,
                                                           @AuthenticationPrincipal
                                                           AccessUserDetails userDetails) {

    boolean isAdmin = userDetails.hasRole("ADMIN");

    if (userDetails.getUserId() != request.getUserId() && !isAdmin) {
      logger.warn("Unauthorized booking attempt by user {}", userDetails.getUserId());
      return ResponseEntity.status(HttpStatus.FORBIDDEN)
        .body(Map.of("message", "You are not authorized to create a booking for this user."));
    }

    int bookingNumber =
        bookingService.createBooking(request.getUserId(), request.getRoomIds(), request.getFrom(),
        request.getTo());

    Map<String, Object> response = new HashMap<>();
    response.put("message", "Booking successful");
    response.put("bookingNumber", bookingNumber);

    return ResponseEntity.status(HttpStatus.CREATED).body(response);
  }


  /**
   * Get all bookings for a user.
   *
   * @param userId      the ID of the user whose bookings are to be fetched
   * @param userDetails the authenticated user details
   * @return a list of bookings for the specified user
   */
  @Operation(summary = "Get all bookings for a user",
      description = "Returns a list of all rooms booked by the specified user.")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Successfully fetched user bookings"),
    @ApiResponse(responseCode = "403",
      description = "Forbidden: User is not authorized to access this booking"),
    @ApiResponse(responseCode = "404", description = "User not found"),
    @ApiResponse(responseCode = "500", description = "Internal server error")})
  @GetMapping("/user/{userId}")
  public ResponseEntity<List<BookingResponse>> getUserBookings(@PathVariable int userId,
                                                               @AuthenticationPrincipal
                                                               AccessUserDetails userDetails) {

    boolean isAdmin = userDetails.hasRole("ADMIN");
    if (userDetails.getUserId() != userId && !isAdmin) {
      logger.warn("Unauthorized access attempt by user {} to access bookings of user {}",
          userDetails.getUserId(), userId);
      throw new ResponseStatusException(HttpStatus.FORBIDDEN,
        "User is not authorized to access this booking");
    }

    List<BookingResponse> bookings = bookingService.getBookingsForUser(userId);
    if (bookings.isEmpty()) {
      return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Collections.emptyList());
    }

    return ResponseEntity.ok(bookings);
  }


}
