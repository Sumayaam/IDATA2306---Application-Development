package edu.ntnu.group8.stayfinder.dto;

public class AddFavoriteDTO {

  private int folderId;
  private int hotelId;

  public AddFavoriteDTO(int folderId, int hotelId) {
    this.folderId = folderId;
    this.hotelId = hotelId;
  }

  public int getFolderId() {
    return folderId;
  }

  public void setFolderId(int folderId) {
    this.folderId = folderId;
  }

  public int getHotelId() {
    return hotelId;
  }

  public void setHotelId(int hotelId) {
    this.hotelId = hotelId;
  }
}
