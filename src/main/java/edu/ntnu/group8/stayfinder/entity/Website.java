package edu.ntnu.group8.stayfinder.entity;

import jakarta.persistence.*;
import java.util.Objects;
import java.util.Set;

/**
 * Represents a website associated with a hotel.
 * This entity is mapped to the "websites" table in the database.
 * A single website can have multiple associated RoomWebsitePricing entries.
 */
@Entity
@Table(name = "websites")
public class Website {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "site_id")
  private int id;

  @Column(name = "name", nullable = false, length = 100)
  private String name;

  @Column(name = "description")
  private String description;


  /**
   * A collection of RoomWebsitePricing entities associated with this website.
   * This represents the "one" side of a one-to-many relationship with RoomWebsitePricing.
   */
  @OneToMany(mappedBy = "website", cascade = CascadeType.ALL)
  private Set<RoomWebsitePricing> roomWebsitePricingSet;

  /**
   * Default constructor for the Website entity.
   * Initializes an empty Website object. This is required for JPA.
   */
  public Website() {
  }

  /**
   * Constructs a new Website object with the specified name and URL.
   *
   * @param name        The name of the website.
   * @param description The description of the website.
   */
  public Website(String name, String description) {
    this.name = name;
    this.description = description;
  }

  /**
   * Gets the unique identifier for the website.
   *
   * @return The website's unique ID.
   */
  public int getId() {
    return id;
  }

  /**
   * Sets the unique identifier for the website.
   *
   * @param websiteId The website's unique ID.
   */
  public void setId(int websiteId) {
    this.id = websiteId;
  }

  /**
   * Gets the name of the website.
   *
   * @return The name of the website.
   */
  public String getName() {
    return name;
  }

  /**
   * Sets the name of the website.
   *
   * @param websiteName The name of the website.
   */
  public void setName(String websiteName) {
    this.name = websiteName;
  }

  /**
   * Sets the description of the website.
   *
   * @param description The description of the website.
   */
  public void setDescription(String description) {
    this.description = description;
  }

  /**
   * Gets the description of the website.
   *
   * @return The description of the website.
   */
  public String getDescription() {
    return description;
  }

  /**
   * Gets the set of RoomWebsitePricing entities associated with this website.
   *
   * @return A set of RoomWebsitePricing objects linked to this website.
   */
  public Set<RoomWebsitePricing> getRoomWebsitePricingSet() {
    return roomWebsitePricingSet;
  }

  /**
   * Sets the set of RoomWebsitePricing entities associated with this website.
   *
   * @param roomWebsitePricingSet A set of RoomWebsitePricing objects to associate with
   *                              this website.
   */
  public void setRoomWebsitePricingSet(Set<RoomWebsitePricing> roomWebsitePricingSet) {
    this.roomWebsitePricingSet = roomWebsitePricingSet;
  }

  /**
   * Checks equality based on websiteId.
   *
   * @param o The object to compare.
   * @return True if both objects are equal, false otherwise.
   */
  @Override
  public boolean equals(Object o) {
    // Check if the objects are the same reference
    if (this == o) {
      return true;
    }

    // Check if the object is null or not of the same class
    if (o == null || getClass() != o.getClass()) {
      return false;
    }

    // Cast the object to Website and compare the primary key
    Website website = (Website) o;
    return id == website.id;
  }

  /**
   * Generates a hash code based on the websiteId.
   *
   * @return The hash code for the website.
   */
  @Override
  public int hashCode() {
    // Return a hash based on the websiteId
    return Objects.hash(id);
  }
}
