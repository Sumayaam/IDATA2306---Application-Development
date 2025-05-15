package edu.ntnu.group8.stayfinder.dto;

public class RoomInfo {
  private final int roomId;
  private final int hotelId;
  private final int roomNumber;

  public RoomInfo(int roomId, int hotelId, int roomNumber) {
    this.roomId = roomId;
    this.hotelId = hotelId;
    this.roomNumber = roomNumber;
  }

  public int getRoomId() {
    return roomId;
  }

  public int getHotelId() {
    return hotelId;
  }

  public int getRoomNumber() {
    return roomNumber;
  }
}
