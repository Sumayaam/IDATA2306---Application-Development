package edu.ntnu.group8.stayfinder.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.util.Objects;

/**
 * Represents the pricing information of a room on a specific website.
 * This entity is mapped to the "room_website_pricing" table in the database.
 */
@Entity
@Table(name = "room_website_pricing")
public class RoomWebsitePricing {

  /**
   * Unique identifier for the RoomWebsitePricing record.
   */
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id")
  private int id;

  /**
   * The website where the room pricing is listed.
   */
  @ManyToOne
  @JoinColumn(name = "website_id", nullable = false)
  private Website website;

  /**
   * The room associated with the pricing.
   */
  @ManyToOne
  @JoinColumn(name = "room_id", nullable = false)
  private Room room;

  /**
   * The price of the room.
   */
  @Column(name = "price")
  private double price;

  /**
   * The currency in which the price is stated.
   */
  @Column(name = "currency")
  private String currency;

  /**
   * Default constructor for RoomWebsitePricing.
   * Initializes an empty object.
   */
  public RoomWebsitePricing() {}

  /**
   * Parameterized constructor for RoomWebsitePricing.
   * Initializes the object with specific website, room, price, and currency.
   *
   * @param website The website where the room pricing is listed.
   * @param room The room associated with the pricing.
   * @param price The price of the room.
   * @param currency The currency in which the price is stated.
   */
  public RoomWebsitePricing(Website website, Room room, double price, String currency) {
    this.website = website;
    this.room = room;
    this.price = price;
    this.currency = currency;
  }

  /**
   * Gets the unique identifier of the RoomWebsitePricing.
   *
   * @return the id of the RoomWebsitePricing object.
   */
  public int getId() {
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
  public String getCurrency() {
    return currency;
  }

  /**
   * Sets the unique identifier for the RoomWebsitePricing.
   *
   * @param id the id to set.
   */
  public void setId(int id) {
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
  public void setCurrency(String currency) {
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

  /**
   * Provides a string representation of the RoomWebsitePricing object.
   * This is helpful for logging and debugging.
   *
   * @return a string representing the RoomWebsitePricing object.
   */
  @Override
  public String toString() {
    return String.format("RoomWebsitePricing{id=%d, website=%s, room=%s, price=%.2f, currency='%s'}",
        id, website != null ? website.getWebsiteName() : "null", room != null ? room.getRoomNumber()
            : "null", price, currency);
  }

}
