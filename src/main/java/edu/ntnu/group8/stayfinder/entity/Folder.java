package edu.ntnu.group8.stayfinder.entity;

import jakarta.persistence.*;
import java.time.LocalTime;

/**
 * edu.ntnu.group8.stayfinder.entity.Folder class
 */

@Entity
@Table (name = "folders")
public class Folder {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "folder_id")
  private int id;

  @Column(name = "folder_name")
  private String name;

  @Column(name = "created_at")
  private LocalTime createdAt;

  //TODO: Add user_id as foreign key when creating user class


  /**
   * Default constructor
   */
    public Folder() {
    }

    /**
     * Constructs a new Folder object.
     *
     * @param name the name of the folder
     * @param createdAt the timestamp when the folder was created
     */
    public Folder(String name, LocalTime createdAt) {
        this.name = name;
        this.createdAt = createdAt;
    }

  /**
   * Gets the name of the folder.
   *
   * @return the folder name
   */
  public String getName() {
    return name;
  }

  /**
   * Sets the name of the folder.
   *
   * @param name the new folder name
   */
  public void setName(String name) {
    this.name = name;
  }

  /**
   * Gets the creation timestamp of the folder.
   *
   * @return the timestamp when the folder was created
   */
  public LocalTime getCreatedAt() {
    return createdAt;
  }

  /**
   * Sets the creation timestamp of the folder.
   *
   * @param createdAt the new creation timestamp
   */
  public void setCreatedAt(LocalTime createdAt) {
    this.createdAt = createdAt;
  }

  /**
   * Gets the unique ID of the folder.
   *
   * @return the folder ID
   */
  public int getId() {
    return id;
  }




}
