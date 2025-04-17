package edu.ntnu.group8.stayfinder.controller;

import edu.ntnu.group8.stayfinder.entity.BookedRoom;
import edu.ntnu.group8.stayfinder.service.BookingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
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
  public ResponseEntity<String> createBooking(
    @RequestParam int userId,
    @RequestParam List<Integer> roomIds,
    @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
    @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to) {

    int bookingNumber = bookingService.createBooking(userId, roomIds, from, to);
    return ResponseEntity.ok("Booking successful. Booking number: " + bookingNumber);
  }

  @Operation(
    summary = "Get all bookings for a user",
    description = "Returns a list of all rooms booked by the specified user."
  )
  @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Successfully fetched user bookings"),
    @ApiResponse(responseCode = "404", description = "User not found"),
    @ApiResponse(responseCode = "500", description = "Internal server error")
  })
  @GetMapping("/user/{userId}")
  public ResponseEntity<List<BookedRoom>> getUserBookings(@PathVariable int userId) {
    List<BookedRoom> bookings = bookingService.getBookingsForUser(userId);
    return ResponseEntity.ok(bookings);
  }
}
