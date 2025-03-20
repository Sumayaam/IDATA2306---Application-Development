package edu.ntnu.group8.stayfinder.entity;



import jakarta.persistence.*;
import java.util.Set;

/**
 * Class to represent a room.
 */

@Entity

@Table(name = "rooms")
public class Room {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "room_id")
  private int id;

  @ManyToOne
  @JoinColumn(name = "hotel_id", nullable = false) //foreign key
  private Hotel hotel;

  @ManyToOne
  @JoinColumn(name = "type_id", nullable = false) //foreign key
    private RoomType roomType;

  @Column(name = "room_number")
  private int roomNumber;

  @Column(name = "availability_status")
  private boolean availabilityStatus;

  @ManyToMany
  @JoinTable(
    name = "room_amenity",
    joinColumns = @JoinColumn(name = "room_id"),
    inverseJoinColumns = @JoinColumn(name = "amenity_id")
  )
  private Set<Amenity> amenities;



  /**
   * Constructs a new Room object.
   */

  public Room() {
  }

  /**
   * Constructs a new Room object.
   *
   * @param hotel              Hotel object
   * @param roomNumber         Room number
   * @param availabilityStatus Availability status
   */

  public Room(Hotel hotel,RoomType roomtype, int roomNumber, boolean availabilityStatus) {
    this.hotel = hotel;
    this.roomType = roomtype;
    this.roomNumber = roomNumber;
    this.availabilityStatus = availabilityStatus;
  }

  /**
   * Gets the room ID.
   *
   * @return the room ID
   */
  public int getId() {
    return id;
  }


  /**
   * Gets the room type.
   * @param id the room type
   */
  public void setId(int id) {
    this.id = id;
  }
  /**
   * Gets the hotel associated with the room.
   *
   * @return the hotel object
   */
  public Hotel getHotel() {
    return hotel;
  }

  /**
   * Sets the hotel for this room.
   *
   * @param hotel the hotel object
   */
  public void setHotel(Hotel hotel) {
    this.hotel = hotel;
  }

  /**
   * Gets the room number.
   *
   * @return the room number
   */
  public int getRoomNumber() {
    return roomNumber;
  }

  /**
   * Sets the room number.
   *
   * @param roomNumber the room number
   */
  public void setRoomNumber(int roomNumber) {
    this.roomNumber = roomNumber;
  }

  /**
   * Checks if the room is available.
   *
   * @return true if available, false otherwise
   */
  public boolean isAvailabilityStatus() {
    return availabilityStatus;
  }

  /**
   * Sets the availability status of the room.
   *
   * @param availabilityStatus true if available, false otherwise
   */
  public void setAvailabilityStatus(boolean availabilityStatus) {
    this.availabilityStatus = availabilityStatus;
  }
}





