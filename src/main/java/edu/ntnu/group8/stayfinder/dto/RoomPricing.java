package edu.ntnu.group8.stayfinder.dto;

public class RoomPricing {
  private int roomId;
  private String roomNumber;
  private String roomType;
  private int websiteId;
  private String websiteName;
  private double price;
  private String currencyCode;
  private String hotelName;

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

  // Getters and setters
  public int getRoomId() {
    return roomId;
  }

  public void setRoomId(int roomId) {
    this.roomId = roomId;
  }

  public String getRoomNumber() {
    return roomNumber;
  }

  public void setRoomNumber(String roomNumber) {
    this.roomNumber = roomNumber;
  }

  public String getRoomType() {
    return roomType;
  }

  public void setRoomType(String roomType) {
    this.roomType = roomType;
  }

  public int getWebsiteId() {
    return websiteId;
  }

  public void setWebsiteId(int websiteId) {
    this.websiteId = websiteId;
  }

  public String getWebsiteName() {
    return websiteName;
  }

  public void setWebsiteName(String websiteName) {
    this.websiteName = websiteName;
  }

  public double getPrice() {
    return price;
  }

  public void setPrice(double price) {
    this.price = price;
  }

  public String getCurrencyCode() {
    return currencyCode;
  }

  public void setCurrencyCode(String currencyCode) {
    this.currencyCode = currencyCode;
  }

  public String getHotelName() {
    return hotelName;
  }

  public void setHotelName(String hotelName) {
    this.hotelName = hotelName;
  }


  public String getCurrency() {
    return currencyCode;
  }
}
