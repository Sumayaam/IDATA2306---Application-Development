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

  /**
   * Get the folder ID.
   *
   * @return the folder ID
   */
  public int getFolderId() {
    return folderId;
  }

  /**
   * Set the folder ID.
   *
   * @param folderId the folder ID
   */
  public void setFolderId(int folderId) {
    this.folderId = folderId;
  }

  /**
   * Get the hotel ID.
   *
   * @return the hotel ID
   */
  public int getHotelId() {
    return hotelId;
  }

  /**
   * Set the hotel ID.
   *
   * @param hotelId the hotel ID
   */
  public void setHotelId(int hotelId) {
    this.hotelId = hotelId;
  }
}
