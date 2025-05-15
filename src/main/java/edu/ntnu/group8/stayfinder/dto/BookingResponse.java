package edu.ntnu.group8.stayfinder.dto;

import edu.ntnu.group8.stayfinder.entity.Room;
import java.time.LocalDate;
import java.util.List;

/**
 * Data Transfer Object (DTO) for booking responses.
 */

public class BookingResponse {
  private int bookingNumber;
  private LocalDate bookedFrom;
  private LocalDate bookedTo;
  private List<RoomInfo> rooms;

  /**
   * Default constructor.
   *
   * @param bookingNumber the booking number
   *
   * @param bookedFrom the start date of the booking
   * @param bookedTo the end date of the booking
   * @param rooms the list of rooms booked
   */
  public BookingResponse(int bookingNumber, LocalDate bookedFrom, LocalDate bookedTo,
                         List<RoomInfo> rooms) {
    this.bookingNumber = bookingNumber;
    this.bookedFrom = bookedFrom;
    this.bookedTo = bookedTo;
    this.rooms = rooms;
  }

  /**
   * Gets the booking number.
   *
   * @return the booking number
   */
  public int getBookingNumber() {
    return bookingNumber;
  }

  /**
   * Sets the booking number.
   *
   * @param bookingNumber the booking number
   */
  public void setBookingNumber(int bookingNumber) {
    this.bookingNumber = bookingNumber;
  }

  /**
   * Gets the start date of the booking.
   *
   * @return the start date of the booking
   */
  public LocalDate getBookedFrom() {
    return bookedFrom;
  }

  /**
   * Sets the start date of the booking.
   *
   * @param bookedFrom the start date of the booking
   */
  public void setBookedFrom(LocalDate bookedFrom) {
    this.bookedFrom = bookedFrom;
  }

  /**
   * Gets the end date of the booking.
   *
   * @return the end date of the booking
   */
  public LocalDate getBookedTo() {
    return bookedTo;
  }

  /**
   * Sets the end date of the booking.
   *
   * @param bookedTo the end date of the booking
   */
  public void setBookedTo(LocalDate bookedTo) {
    this.bookedTo = bookedTo;
  }

  /**
   * Gets the list of rooms booked.
   *
   * @return the list of rooms booked
   */
  public List<RoomInfo> getRooms() {
    return rooms;
  }

  /**
   * Sets the list of rooms booked.
   *
   * @param rooms the list of rooms booked
   */
  public void setRooms(List<RoomInfo> rooms) {
    this.rooms = rooms;
  }
}
