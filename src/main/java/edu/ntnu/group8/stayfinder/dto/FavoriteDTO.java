package edu.ntnu.group8.stayfinder.dto;

import java.time.LocalDateTime;

/**
 * Data Transfer Object (DTO) for a favorite hotel.
 */

public class FavoriteDTO {
  private int favoriteId;
  private LocalDateTime favoritedAt;
  private HotelSummary hotel;

  /**
   * Constructs a new FavoriteDTO.
   */
  public FavoriteDTO(int favoriteId, LocalDateTime favoritedAt, HotelSummary hotel) {
    this.favoriteId = favoriteId;
    this.favoritedAt = favoritedAt;
    this.hotel = hotel;
  }

  /**
   * Gets the ID of the favorite.
   *
   * @return the favorite ID
   */
  public int getFavoriteId() {
    return favoriteId;
  }

  /**
   * Sets the ID of the favorite.
   *
   * @param favoriteId the new favorite ID
   */
  public void setFavoriteId(int favoriteId) {
    this.favoriteId = favoriteId;
  }

  /**
   * Gets the timestamp when the favorite was created.
   *
   * @return the timestamp of when the favorite was created
   */
  public LocalDateTime getFavoritedAt() {
    return favoritedAt;
  }

  /**
   * Sets the timestamp when the favorite was created.
   *
   * @param favoritedAt the new timestamp of when the favorite was created
   */
  public void setFavoritedAt(LocalDateTime favoritedAt) {
    this.favoritedAt = favoritedAt;
  }

  /**
   * Gets the hotel associated with the favorite.
   *
   * @return the hotel associated with the favorite
   */
  public HotelSummary getHotel() {
    return hotel;
  }

  /**
   * Sets the hotel associated with the favorite.
   *
   * @param hotel the new hotel associated with the favorite
   */
  public void setHotel(HotelSummary hotel) {
    this.hotel = hotel;
  }
}
