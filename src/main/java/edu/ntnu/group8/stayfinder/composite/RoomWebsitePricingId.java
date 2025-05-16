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

  /** Default constructor for RoomWebsitePricingId. */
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

  public int getWebsiteId() {
    return websiteId;
  }

  public void setWebsiteId(int websiteId) {
    this.websiteId = websiteId;
  }

  public int getRoomId() {
    return roomId;
  }

  public void setRoomId(int roomId) {
    this.roomId = roomId;
  }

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

  @Override
  public int hashCode() {
    return Objects.hash(websiteId, roomId);
  }
}