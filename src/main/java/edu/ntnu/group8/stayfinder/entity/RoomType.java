package edu.ntnu.group8.stayfinder.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * Represents a room type in the system.
 */
@Entity
@Table(name = "room_types")
public class RoomType {
  @Id
  @Column(name = "type_id")
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private int id;
  @Column(name = "type_name")
  private String name;
  @Column(name = "description")
  private String description;
  @Column(name = "capacity")
  private int capacity;


  /**
   * Default constructor.
   */
  public RoomType() {
  }

  /**
   * Constructs a new RoomType object.
   *
   * @param name        the name of the room type, e.g. "Single room"
   * @param description the description of the room type
   */
  public RoomType(String name, String description, int capacity) {
    this.name = name;
    this.description = description;
    this.capacity = capacity;
  }

  /**
   * Gets the room type name.
   *
   * @return the room type name
   */
  public String getName() {
    return name;
  }

  /**
   * Sets the room type name.
   *
   * @param name the room type name
   */
  public void setName(String name) {
    this.name = name;
  }

  /**
   * Gets the room type description.
   *
   * @return the room type description
   */
  public String getDescription() {
    return description;
  }

  /**
   * Sets the room type description.
   *
   * @param description the room type description
   */
  public void setDescription(String description) {
    this.description = description;
  }

  /**
   * Gets the room type capacity.
   *
   * @return the room type capacity
   */
  public int getCapacity() {
    return capacity;
  }

  /**
   * Sets the room type capacity.
   *
   * @param capacity the room type capacity
   */
  public void setCapacity(int capacity) {
    this.capacity = capacity;
  }

  /**
   * Gets the room type ID.
   *
   * @return the room type ID
   */
  public int getId() {
    return id;
  }

  /**
   * Sets the room type ID.
   *
   * @param id the room type ID
   */
  public void setId(int id) {
    this.id = id;
  }


}
