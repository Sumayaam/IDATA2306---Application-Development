package edu.ntnu.group8.stayfinder;



import jakarta.persistence.*;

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

  @Column (name = "room_number")
    private int roomNumber;

  @Column (name = "availability_status")
    private boolean availabilityStatus;



}

