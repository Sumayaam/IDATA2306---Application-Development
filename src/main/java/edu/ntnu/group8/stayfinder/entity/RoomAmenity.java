package edu.ntnu.group8.stayfinder.entity;

import edu.ntnu.group8.stayfinder.CompositeKey.RoomAmenityKey;
import edu.ntnu.group8.stayfinder.entity.Amenity;
import edu.ntnu.group8.stayfinder.entity.Room;
import jakarta.persistence.*;


@Entity
@Table(name = "room_amenities")

public class RoomAmenity {

  @EmbeddedId
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private RoomAmenityKey id;

  @ManyToOne
  @MapsId("roomId")
  @JoinColumn(name = "room_id", nullable = false)
  private Room room;

  @ManyToOne
  @MapsId("amenityId")
  @JoinColumn(name = "amenity_id", nullable = false)
  private Amenity amenity;

  public RoomAmenity() {}

  public RoomAmenity(Room room, Amenity amenity) {
    this.id = new RoomAmenityKey(room.getId(), amenity.getAmenityId());
    this.room = room;
    this.amenity = amenity;
  }


  public RoomAmenityKey getId() {
    return id;
  }

  public void setId(RoomAmenityKey id) {
    this.id = id;
  }

  public Room getRoom() {
    return room;
  }

  public void setRoom(Room room) {
    this.room = room;
  }

  public Amenity getAmenity() {
    return amenity;
  }

  public void setAmenity(Amenity amenity) {
    this.amenity = amenity;
  }
}
