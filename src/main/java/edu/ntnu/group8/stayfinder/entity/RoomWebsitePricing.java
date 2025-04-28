package edu.ntnu.group8.stayfinder.entity;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;
import java.util.Objects;
import edu.ntnu.group8.stayfinder.composite.RoomWebsitePricingId;

/**
 * Represents the pricing information of a room on a specific website.
 * This entity is mapped to the "room_website_pricing" table in the database.
 */
@Entity
@Table(name = "room_website_pricing")
public class RoomWebsitePricing {

  /**
   * Composite primary key for RoomWebsitePricing.
   */
  @EmbeddedId
  private RoomWebsitePricingId id;

  @ManyToOne
  @MapsId("websiteId")  // Links to websiteId in RoomWebsitePricingId
  @JoinColumn(name = "website_id", nullable = false)
  private Website website;

  @ManyToOne
  @MapsId("roomId")  // Links to roomId in RoomWebsitePricingId
  @JoinColumn(name = "room_id", nullable = false)
  private Room room;

  @Column(name = "price")
  private double price;

  @ManyToOne
  @JoinColumn(name = "currency_id", nullable = false)
  private Currency currency;

  /**
   * Default constructor for RoomWebsitePricing.
   */
  public RoomWebsitePricing() {}

  /**
   * Parameterized constructor for RoomWebsitePricing.
   *
   * @param website The website where the room pricing is listed.
   * @param room The room associated with the pricing.
   * @param price The price of the room.
   * @param currency The currency in which the price is stated.
   */
  public RoomWebsitePricing(Website website, Room room, double price, Currency currency) {
    this.website = website;
    this.room = room;
    this.id = new RoomWebsitePricingId(website.getId(), room.getId()); // Initialize composite key
    this.price = price;
    this.currency = currency;
  }

  /**
   * Gets the unique identifier of the RoomWebsitePricing.
   *
   * @return the id of the RoomWebsitePricing object.
   */
  public RoomWebsitePricingId getId() {
    return id;
  }

  /**
   * Gets the website where the room pricing is listed.
   *
   * @return the website associated with the room pricing.
   */
  public Website getWebsite() {
    return website;
  }

  /**
   * Gets the room associated with the pricing.
   *
   * @return the room object associated with the pricing.
   */
  public Room getRoom() {
    return room;
  }

  /**
   * Gets the price of the room.
   *
   * @return the price of the room.
   */
  public double getPrice() {
    return price;
  }

  /**
   * Gets the currency in which the price is stated.
   *
   * @return the currency of the room price.
   */
  public Currency getCurrency() {
    return currency;
  }

  /**
   * Sets the unique identifier for the RoomWebsitePricing.
   *
   * @param id the id to set.
   */
  public void setId(RoomWebsitePricingId id) {
    this.id = id;
  }

  /**
   * Sets the website associated with the room pricing.
   *
   * @param website the website to set.
   */
  public void setWebsite(Website website) {
    this.website = website;
  }

  /**
   * Sets the room associated with the pricing.
   *
   * @param room the room to set.
   */
  public void setRoom(Room room) {
    this.room = room;
  }

  /**
   * Sets the price of the room.
   *
   * @param price the price to set.
   */
  public void setPrice(double price) {
    this.price = price;
  }

  /**
   * Sets the currency in which the price is stated.
   *
   * @param currency the currency to set.
   */
  public void setCurrency(Currency currency) {
    this.currency = currency;
  }

  /**
   * Checks if two RoomWebsitePricing objects are equal.
   * The comparison is based on the 'id' field.
   *
   * @param o the object to compare with.
   * @return true if the objects are equal, otherwise false.
   */
  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;
    RoomWebsitePricing that = (RoomWebsitePricing) o;
    return id == that.id;
  }

  /**
   * Generates a hash code for the RoomWebsitePricing object.
   * The hash code is based on the 'id' field.
   *
   * @return the hash code value of the object.
   */
  @Override
  public int hashCode() {
    return Objects.hash(id);
  }


}
