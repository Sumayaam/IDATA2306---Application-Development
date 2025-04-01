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

  /*
   * Default constructor
   */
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

  /*
   * Gets the website id.
   *
   * @return the website id
   */
  public int getWebsiteId() {
    return websiteId;
  }

  /*
   * Sets the website id.
   *
   * @param websiteId the website id
   */
  public void setWebsiteId(int websiteId) {
    this.websiteId = websiteId;
  }

  /*
   * Gets the room id.
   *
   * @return the room id
   */
  public int getRoomId() {
    return roomId;
  }

  /*
   * Sets the room id.
   *
   * @param roomId the room id
   */
  public void setRoomId(int roomId) {
    this.roomId = roomId;
  }

  // Override equals and hashCode for proper comparison
  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    RoomWebsitePricingId that = (RoomWebsitePricingId) o;
    return websiteId == that.websiteId && roomId == that.roomId;
  }

  @Override
  public int hashCode() {
    return Objects.hash(websiteId, roomId);
  }
}
