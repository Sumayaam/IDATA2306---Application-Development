package edu.ntnu.group8.stayfinder.dto;

/**
 * Data Transfer Object (DTO) for adding a hotel to a favorite folder.
 */
public class AddFavoriteDTO {

  private int folderId;
  private int hotelId;

  /**
   * Default constructor.
   *
   * @param folderId folder id
   * @param hotelId hotel id
   */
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
