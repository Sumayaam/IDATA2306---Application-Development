package edu.ntnu.group8.stayfinder.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;


/**
 * Represents a booked room in the system.
 * If two rooms have the same booking_number, they are part of the same booking.
 */
@Entity
@Table(name = "booked_rooms")
public class BookedRoom {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Integer id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "user_id", nullable = false)
  private User user;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "room_id", nullable = false)
  private Room room;

  @Column(name = "booked_from", nullable = false)
  private LocalDate bookedFrom;

  @Column(name = "booked_to", nullable = false)
  private LocalDate bookedTo;

  @Column(name = "booking_number", nullable = false)
  private int bookingNumber;

  @Column(name = "created_at", nullable = false, updatable = false)
  private LocalDateTime createdAt;

  /**
   * Sets the createdAt field to the current date and time before persisting the entity.
   */
  @PrePersist
  protected void onCreate() {
    this.createdAt = LocalDateTime.now();
  }

  /**
   * Default constructor.
   */
  public BookedRoom() {
  }

  /**
   * Constructs a BookedRoom object.
   *
   * @param user          the user who booked the room
   * @param room          the room that was booked
   * @param bookedFrom    the start date of the booking
   * @param bookedTo      the end date of the booking
   * @param bookingNumber the booking number
   */
  public BookedRoom(User user, Room room, LocalDate bookedFrom, LocalDate bookedTo,
                    int bookingNumber) {
    this.user = user;
    this.room = room;
    this.bookedFrom = bookedFrom;
    this.bookedTo = bookedTo;
    this.bookingNumber = bookingNumber;
  }

  /**
   * Gets the ID of the booked room.
   *
   * @return the ID of the booked room
   */
  public Integer getId() {
    return id;
  }

  /**
   * Gets the user who booked the room.
   *
   * @return the user who booked the room
   */
  public User getUser() {
    return user;
  }

  /**
   * Sets the user who booked the room.
   *
   * @param user the user who booked the room
   */
  public void setUser(User user) {
    this.user = user;
  }

  /**
   * Gets the room that was booked.
   *
   * @return the room that was booked
   */
  public Room getRoom() {
    return room;
  }

  /**
   * Sets the room that was booked.
   *
   * @param room the room that was booked
   */
  public void setRoom(Room room) {
    this.room = room;
  }

  /**
   * Gets the start date of the booking. This is the date when the customer checks in.
   *
   * @return the start date of the booking
   */
  public LocalDate getBookedFrom() {
    return bookedFrom;
  }

  /**
   * Sets the start date of the booking.
   *
   * @param bookedFrom the start date of the booking
   */
  public void setBookedFrom(LocalDate bookedFrom) {
    this.bookedFrom = bookedFrom;
  }

  /**
   * Gets the end date of the booking. This is the date when the customer checks out.
   *
   * @return the end date of the booking
   */
  public LocalDate getBookedTo() {
    return bookedTo;
  }

  /**
   * Sets the end date of the booking.
   *
   * @param bookedTo the end date of the booking
   */
  public void setBookedTo(LocalDate bookedTo) {
    this.bookedTo = bookedTo;
  }

  /**
   * Gets the booking number.
   *
   * @return the booking number
   */
  public int getBookingNumber() {
    return bookingNumber;
  }

  /**
   * Sets the booking number.
   *
   * @param bookingNumber the booking number
   */
  public void setBookingNumber(int bookingNumber) {
    this.bookingNumber = bookingNumber;
  }

  /**
   * Gets the date and time when the booking was created.
   *
   * @return the date and time when the booking was created
   */
  public LocalDateTime getCreatedAt() {
    return createdAt;
  }
}
