package edu.ntnu.group8.stayfinder.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.time.LocalTime;

/**
 * Represents a folder that can contain favorites.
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
  private LocalDateTime createdAt;

  @ManyToOne
  @JoinColumn(name = "user_id", nullable = false) //foreign key
  private User user;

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
    public Folder(String name, LocalDateTime createdAt) {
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
  public LocalDateTime getCreatedAt() {
    return createdAt;
  }

  /**
   * Sets the creation timestamp of the folder.
   *
   * @param createdAt the new creation timestamp
   */
  public void setCreatedAt(LocalDateTime createdAt) {
    this.createdAt = createdAt;
  }

  /**
   * Gets the unique ID of the folder.
   *
   * @return the folder ID
   */
  public int getFolderId() {
    return id;
  }

  /**
   * Sets the unique ID of the folder.
   *
   * @param id the new folder ID
   */
  public void setFolderId(int id) {
    this.id = id;
  }

  /**
   * Gets the user associated with the folder.
   *
   * @return the user object
   */
  public User getUser() {
    return user;
  }

  /**
   * Sets the user associated with the folder.
   *
   * @param user the user object
   */
  public void setUser(User user) {
    this.user = user;
  }




}
