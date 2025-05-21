package edu.ntnu.group8.stayfinder.dto;

/**
 * Data Transfer Object (DTO) for room information.
 */
public class RoomInfo {
  private final int roomId;
  private final int hotelId;
  private final int roomNumber;

  /**
   * Constructs a RoomInfo DTO.
   */
  public RoomInfo(int roomId, int hotelId, int roomNumber) {
    this.roomId = roomId;
    this.hotelId = hotelId;
    this.roomNumber = roomNumber;
  }

  /**
   * Gets the room ID.
   *
   * @return the room ID
   */
  public int getRoomId() {
    return roomId;
  }

  /**
   * Gets the hotel ID.
   *
   * @return the hotel ID
   */
  public int getHotelId() {
    return hotelId;
  }

  /**
   * Gets the room number.
   *
   * @return the room number
   */
  public int getRoomNumber() {
    return roomNumber;
  }
}
