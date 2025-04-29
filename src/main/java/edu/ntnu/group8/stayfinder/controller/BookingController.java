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
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

  private final BookingService bookingService;

  @Autowired
  public BookingController(BookingService bookingService) {
    this.bookingService = bookingService;
  }

  @Operation(
    summary = "Create a new booking",
    description = "Creates a booking for one or more rooms for a given user and date range. Returns a booking number."
  )
  @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Booking successfully created"),
    @ApiResponse(responseCode = "400", description = "Invalid input or unavailable room"),
    @ApiResponse(responseCode = "500", description = "Internal server error")
  })
  @PostMapping
  public ResponseEntity<String> createBooking(@RequestBody BookingRequest request) {
    int bookingNumber = bookingService.createBooking(
      request.getUserId(),
      request.getRoomIds(),
      request.getFrom(),
      request.getTo()
    );
    return ResponseEntity.ok("Booking successful. Booking number: " + bookingNumber);
  }

  @Operation(
    summary = "Get all bookings for a user",
    description = "Returns a list of all room bookings for the specified user. "
      + "Only the user themself or an admin can access this endpoint."
  )
  @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Successfully fetched user bookings"),
    @ApiResponse(responseCode = "403", description = "Forbidden – user not authorized to access this resource"),
    @ApiResponse(responseCode = "404", description = "No bookings found for the user"),
    @ApiResponse(responseCode = "500", description = "Internal server error")
  })
  @GetMapping("/user/{userId}")
  public ResponseEntity<List<BookingResponse>> getUserBookings(
    @PathVariable int userId,
    @AuthenticationPrincipal AccessUserDetails userDetails) {

    boolean isOwner = userDetails.getUserId() == userId;
    boolean isAdmin = userDetails.getAuthorities().stream()
      .anyMatch(auth -> auth.getAuthority().equals("ROLE_ADMIN"));

    if (!isOwner && !isAdmin) {
      return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
    }

    List<BookingResponse> bookings = bookingService.getBookingsForUser(userId);
    if (bookings.isEmpty()) {
      return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Collections.emptyList());
    }
    return ResponseEntity.ok(bookings);
  }


}
