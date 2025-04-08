package edu.ntnu.group8.stayfinder.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * Represents a hotel that has been viewed by a user.
 *
 * <p>Holds the hotel viewed, the user who viewed it, and when.</p>
 * <p>Has a unique ID to allow multiple hotel-user pairs.</p>
 */
@Entity
@Table(name = "viewed_hotels")
public class ViewedHotel {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private int id;

  @ManyToOne
  @JoinColumn(name = "user_id", nullable = false)
  private User user;

  @ManyToOne
  @JoinColumn(name = "hotel_id", nullable = false)
  private Hotel hotel;

  @Column(name = "viewed_at", nullable = false)
  private LocalDateTime viewedAt;

  /**
   * Default constructor.
   */
  public ViewedHotel() {}

  /**
   * Constructs a new ViewedHotel object.
   *
   * @param user The user who viewed the hotel
   * @param hotel The hotel that was viewed
   * @param viewedAt The date and time when the hotel was viewed
   */
  public ViewedHotel(User user, Hotel hotel, LocalDateTime viewedAt) {
    this.user = user;
    this.hotel = hotel;
    this.viewedAt = viewedAt;
  }

  /**
   * Gets the hotel that was viewed.
   */
  public Hotel getHotel() {
    return hotel;
  }

  /**
   * Sets the hotel that was viewed.
   */
  public void setHotel(Hotel hotel) {
    this.hotel = hotel;
  }

  /**
   * Gets the user who viewed the hotel.
   */
  public User getUser() {
    return user;
  }

  /**
   * Sets the user who viewed the hotel.
   */
  public void setUser(User user) {
    this.user = user;
  }

  /**
   * Gets the date and time when the hotel was viewed.
   */
  public LocalDateTime getViewedAt() {
    return viewedAt;
  }

  /**
   * Sets the date and time when the hotel was viewed.
   */
  public void setViewedAt(LocalDateTime viewedAt) {
    this.viewedAt = viewedAt;
  }

}
