package edu.ntnu.group8.stayfinder.composite;

import jakarta.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;

/**
 * Represents the composite primary key for RoomWebsitePricing.
 */
@Embeddable
public class RoomWebsitePricingId implements Serializable {
  private int websiteId;
  private int roomId;

  /** Default constructor*/
  public RoomWebsitePricingId() {}

  /**
   * Constructs a new RoomWebsitePricingId object.
   *
   * @param websiteId the website id
   * @param roomId the room id
   */
  public RoomWebsitePricingId(int websiteId, int roomId) {
    this.websiteId = websiteId;
    this.roomId = roomId;
  }

  /**
   * Get the website id.
   *
   * @return the website id
   */
  public int getWebsiteId() {
    return websiteId;
  }

  /**
   * Set the website id.
   *
   * @param websiteId the website id
   */
  public void setWebsiteId(int websiteId) {
    this.websiteId = websiteId;
  }

  /**
   * Get the room id.
   *
   * @return the room id
   */
  public int getRoomId() {
    return roomId;
  }

  /**
   * Set the room id.
   *
   * @param roomId the room id
   */
  public void setRoomId(int roomId) {
    this.roomId = roomId;
  }

  /**
   * Check if two RoomWebsitePricingId objects are equal.
   *
   * @param o the object to compare
   * @return true if they are equal, false otherwise
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    RoomWebsitePricingId that = (RoomWebsitePricingId) o;
    return websiteId == that.websiteId && roomId == that.roomId;
  }

  /**
   * Get the hash code of the RoomWebsitePricingId object.
   *
   * @return the hash code
   */
  @Override
  public int hashCode() {
    return Objects.hash(websiteId, roomId);
  }
}