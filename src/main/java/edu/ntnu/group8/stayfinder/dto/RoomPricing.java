package edu.ntnu.group8.stayfinder.dto;

/**
 * Data Transfer Object (DTO) for room pricing information.
 */
public class RoomPricing {
  private final int roomId;
  private final String roomNumber;
  private String roomType;
  private final int websiteId;
  private String websiteName;
  private double price;
  private String currencyCode;
  private final String hotelName;

  /**
   * Constructs a RoomPricing DTO.
   *
   * @param roomId       the ID of the room
   * @param roomNumber   the number of the room
   * @param roomType     the type of the room
   * @param websiteId    the ID of the website
   * @param websiteName  the name of the website
   * @param price        the price of the room
   * @param currencyCode the currency code for the price
   * @param hotelName    the name of the hotel
   */
  public RoomPricing(int roomId, String roomNumber, String roomType,
                     int websiteId, String websiteName, double price,
                     String currencyCode, String hotelName) {
    this.roomId = roomId;
    this.roomNumber = roomNumber;
    this.roomType = roomType;
    this.websiteId = websiteId;
    this.websiteName = websiteName;
    this.price = price;
    this.currencyCode = currencyCode;
    this.hotelName = hotelName;
  }

  /**
   * Constructs a RoomPricing DTO by copying another RoomPricing object.
   *
   * @param other the RoomPricing object to copy
   */
  public RoomPricing(RoomPricing other) {
    this.roomId = other.roomId;
    this.roomNumber = other.roomNumber;
    this.roomType = other.roomType;
    this.websiteId = other.websiteId;
    this.websiteName = other.websiteName;
    this.price = other.price;
    this.currencyCode = other.currencyCode;
    this.hotelName = other.hotelName;
  }

  /**
   * Gets the room id
   * @return room id
   */
  public int getRoomId() {
    return roomId;
  }

  /**
   * Gets the room number
   * @return room number
   */
  public String getRoomNumber() {
    return roomNumber;
  }

  /**
   * Gets website name
   *
   * @return the name of the website
   */
  public String getWebsiteName() {
    return websiteName;
  }

  /**
   * Sets the website name
   *
   * @param websiteName the name of the website
   */
  public void setWebsiteName(String websiteName) {
    this.websiteName = websiteName;
  }

  /**
   * Gets the price
   *
   * @return price of the room
   */
  public double getPrice() {
    return price;
  }

  /**
   * Sets the price of a room
   *
   * @param price price of the room
   */
  public void setPrice(double price) {
    this.price = price;
  }

  /**
   * Set the currency
   *
   * @param currencyCode the currency code
   */
  public void setCurrencyCode(String currencyCode) {
    this.currencyCode = currencyCode;
  }

  /**
   * Gets the currency
   *
   * @return the currency code
   */
  public String getCurrency() {
    return currencyCode;
  }

  /**
   * Gets the hotel name
   *
   * @return the name of the hotel
   */
  public String getRoomType() {
    return roomType;
  }

  /**
   * Sets the room type
   *
   * @param roomType the type of the room
   */
  public void setRoomType(String roomType) {
    this.roomType = roomType;
  }


}
