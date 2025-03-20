package edu.ntnu.group8.stayfinder.entity;

import jakarta.persistence.*;
import java.util.Objects;
import java.util.Set;

/**
 * Represents a website associated with a hotel. This entity is mapped to the "websites" table in the database.
 * A single website can have multiple associated RoomWebsitePricing entries.
 */
@Entity
@Table(name = "websites")
public class Website {

  /**
   * Unique identifier for the website.
   * This serves as the primary key for the website entity in the database.
   */
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "website_id")
  private int websiteId;

  /**
   * The name of the website (e.g., Booking.com, Expedia).
   * This field cannot be null and must have a length of 100 characters or less.
   */
  @Column(name = "website_name", nullable = false, length = 100)
  private String websiteName;

  /**
   * The URL of the website.
   * This field cannot be null and must have a length of 255 characters or less.
   */
  @Column(name = "website_url", nullable = false, length = 255)
  private String websiteUrl;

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
   * @param websiteName The name of the website.
   * @param websiteUrl  The URL of the website.
   */
  public Website(String websiteName, String websiteUrl) {
    this.websiteName = websiteName;
    this.websiteUrl = websiteUrl;
  }

  /**
   * Gets the unique identifier for the website.
   *
   * @return The website's unique ID.
   */
  public int getWebsiteId() {
    return websiteId;
  }

  /**
   * Sets the unique identifier for the website.
   *
   * @param websiteId The website's unique ID.
   */
  public void setWebsiteId(int websiteId) {
    this.websiteId = websiteId;
  }

  /**
   * Gets the name of the website.
   *
   * @return The name of the website.
   */
  public String getWebsiteName() {
    return websiteName;
  }

  /**
   * Sets the name of the website.
   *
   * @param websiteName The name of the website.
   */
  public void setWebsiteName(String websiteName) {
    this.websiteName = websiteName;
  }

  /**
   * Gets the URL of the website.
   *
   * @return The URL of the website.
   */
  public String getWebsiteUrl() {
    return websiteUrl;
  }

  /**
   * Sets the URL of the website.
   *
   * @param websiteUrl The URL of the website.
   */
  public void setWebsiteUrl(String websiteUrl) {
    this.websiteUrl = websiteUrl;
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
   * @param roomWebsitePricingSet A set of RoomWebsitePricing objects to associate with this website.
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
    if (this == o) return true;

    // Check if the object is null or not of the same class
    if (o == null || getClass() != o.getClass()) return false;

    // Cast the object to Website and compare the primary key
    Website website = (Website) o;
    return websiteId == website.websiteId;
  }

  /**
   * Generates a hash code based on the websiteId.
   *
   * @return The hash code for the website.
   */
  @Override
  public int hashCode() {
    // Return a hash based on the websiteId
    return Objects.hash(websiteId);
  }
}
