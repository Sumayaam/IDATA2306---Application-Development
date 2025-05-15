package edu.ntnu.group8.stayfinder.dto;

import java.time.LocalDate;
import java.util.List;
/**
 * Data Transfer Object (DTO) for booking requests.
 * This class is used to transfer booking request data between the client and server.
 */

public class BookingRequest {
  private int userId;
  private List<Integer> roomIds;
  private LocalDate from;
  private LocalDate to;

  /**
   * Gets the user ID.
   *
   * @return the user ID
   */
  public int getUserId() {
    return userId;
  }

  /**
   * Sets the user ID.
   *
   * @param userId the user ID
   */
  public void setUserId(int userId) {
    this.userId = userId;
  }

  /**
   * Gets the list of room IDs.
   *
   * @return the list of room IDs
   */
  public List<Integer> getRoomIds() {
    return roomIds;
  }

  /**
   * Sets the list of room IDs.
   *
   * @param roomIds the list of room IDs
   */
  public void setRoomIds(List<Integer> roomIds) {
    this.roomIds = roomIds;
  }

  /**
   * Gets the start date of the booking.
   *
   * @return the start date of the booking
   */
  public LocalDate getFrom() {
    return from;
  }

  /**
   * Sets the start date of the booking.
   *
   * @param from the start date of the booking
   */
  public void setFrom(LocalDate from) {
    this.from = from;
  }

  /**
   * Gets the end date of the booking.
   *
   * @return the end date of the booking
   */
  public LocalDate getTo() {
    return to;
  }

  /**
   * Sets the end date of the booking.
   *
   * @param to the end date of the booking
   */
  public void setTo(LocalDate to) {
    this.to = to;
  }

}
