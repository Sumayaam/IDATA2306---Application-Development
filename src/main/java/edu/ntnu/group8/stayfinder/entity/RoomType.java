package edu.ntnu.group8.stayfinder.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class RoomType {
  @Id
  @Column(name = "type_id")
  @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(name = "type_name")
    private String name;
    @Column(name = "description")
    private String description;


  /**
   * Default constructor
   */
    public RoomType() {}

  public RoomType( String name, String description) {
    this.name = name;
    this.description = description;
  }



  /**
   * Gets the room type ID.
   * @return the room type ID
   */
  public String getName() {
    return name;
  }

  /**
   * Sets the room type ID.
   * @param name the room type ID
   */
  public void setName(String name) {
    this.name = name;
  }

  /**
   * Gets the room type name.
   * @return the room type name
   */
  public String getDescription() {
    return description;
  }

    /**
     * Sets the room type name.
     * @param description the room type name
     */
  public void setDescription(String description) {
    this.description = description;
  }

  /**
   * Gets the room type ID.
   * @return the room type ID
   */
    public int getId() {
        return id;
    }

    /**
     * Sets the room type ID.
     * @param id the room type ID
     */
    public void setId(int id) {
        this.id = id;
}
}
