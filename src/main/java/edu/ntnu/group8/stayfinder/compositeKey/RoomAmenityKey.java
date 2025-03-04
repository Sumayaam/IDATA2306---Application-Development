package edu.ntnu.group8.stayfinder.compositeKey;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.io.Serializable;

@Embeddable
public class RoomAmenityKey implements Serializable {

  @Column(name = "amenity_id")

    private int amenityId;
  @Column(name = "room_id")
    private int roomId;

    public RoomAmenityKey() {
    }

  /**
   * Constructs a new RoomAmenity object.
   * @param amenityId amenity ID
   * @param roomId room ID
   */
    public RoomAmenityKey(int amenityId, int roomId) {
        this.amenityId = amenityId;
        this.roomId = roomId;
    }

  /**
   * Gets the amenity ID.
   * @return amenity ID
   */
    public int getAmenityId() {
        return amenityId;
    }

  /**
   * Sets the amenity ID.
   * @param amenityId amenity ID
   */
  public void setAmenityId(int amenityId) {
        this.amenityId = amenityId;
    }

  /**
   * Gets the room ID.
   * @return room ID
   */
  public int getRoomId() {
        return roomId;
    }

  /**
   * Sets the room ID.
   * @param roomId room ID
   */
  public void setRoomId(int roomId) {
        this.roomId = roomId;
    }

}
