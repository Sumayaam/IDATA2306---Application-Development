package edu.ntnu.group8.stayfinder.dto;

public class RoomPricing {
  private final int roomId;
  private final String roomNumber;
  private String roomType;
  private final int websiteId;
  private String websiteName;
  private double price;
  private String currencyCode;
  private final String hotelName;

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
   * Gets website nam
   * @return
   */
  public String getWebsiteName() {
    return websiteName;
  }

  /**
   * Sets the website name
   * @param websiteName
   */
  public void setWebsiteName(String websiteName) {
    this.websiteName = websiteName;
  }

  /**
   * Gets the price
   * @return price
   */
  public double getPrice() {
    return price;
  }

  /**
   * Sets the prive of a room
   * @param price
   */
  public void setPrice(double price) {
    this.price = price;
  }

  /**
   * Set the curreny of
   * @param currencyCode code
   */
  public void setCurrencyCode(String currencyCode) {
    this.currencyCode = currencyCode;
  }

  /**
   * Gets the currency
   * @return the currency
   */
  public String getCurrency() {
    return currencyCode;
  }

  public String getRoomType() {
    return roomType;
  }
  public void setRoomType(String roomType) {
    this.roomType = roomType;
  }


}
