package edu.ntnu.group8.stayfinder.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.time.LocalTime;

/**
 * Represents a favorite hotel in a specific folder.
 */
@Entity
@Table(name = "favorites")
public class Favorite {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "favorite_id")
  private int id;

  @ManyToOne
  @JoinColumn(name = "folder_id", nullable = false) //foreign key
  private Folder folder;


  @OneToOne
  @JoinColumn(name = "hotel_id", nullable = false)
  private Hotel hotel;

  @Column(name = "favorited_at")
  private LocalDateTime favoritedAt;


  /**
   * Default constructor.
   */
  public Favorite() {

  }

  /**
   * Constructs a Favorite object.
   * @param folder the folder in which the favorite is saved
   * @param hotel the hotel that has been favorited
   * @param favoritedAt the date and time when the hotel was added to favorites
   */
  public Favorite(Folder folder, Hotel hotel, LocalDateTime favoritedAt) {
    this.folder = folder;
    this.hotel = hotel;
    this.favoritedAt = favoritedAt;
  }

  /**
   * Gets the folder associated with this favorite.
   *
   * @return the folder in which the favorite is saved
   */
  public Folder getFolder() {
    return folder;
  }

  /**
   * Sets the folder associated with this favorite.
   *
   * @param folder the folder to set
   */
  public void setFolder(Folder folder) {
    this.folder = folder;
  }

  /**
   * Gets the hotel that is marked as a favorite.
   *
   * @return the hotel that has been favorited
   */
  public Hotel getHotel() {
    return hotel;
  }

  /**
   * Sets the hotel that is marked as a favorite.
   *
   * @param hotel the hotel to set
   */
  public void setHotel(Hotel hotel) {
    this.hotel = hotel;
  }

  /**
   * Gets the timestamp when the hotel was favorited.
   *
   * @return the date and time when the hotel was added to favorites
   */
  public LocalDateTime getFavoritedAt() {
    return favoritedAt;
  }

  /**
   * Sets the timestamp when the hotel was favorited.
   *
   * @param favoritedAt the date and time to set
   */
  public void setFavoritedAt(LocalDateTime favoritedAt) {
    this.favoritedAt = favoritedAt;
  }

  /**
   * Gets the unique ID of the favorite.
   *
   * @return the favorite ID
   */
  public int getId() {
    return id;
  }

}
