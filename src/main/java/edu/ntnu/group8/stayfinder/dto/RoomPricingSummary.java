package edu.ntnu.group8.stayfinder.dto;

public class RoomPricingSummary {
  private String roomType;
  private String websiteName;
  private double price;
  private String currency;

  // Constructor
  public RoomPricingSummary(String roomType, String websiteName, double price, String currency) {
    this.roomType = roomType;
    this.websiteName = websiteName;
    this.price = price;
    this.currency = currency;
  }

  // Getters and Setters
  public String getRoomType() {
    return roomType;
  }

  public void setRoomType(String roomType) {
    this.roomType = roomType;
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

  public String getCurrency() {
    return currency;
  }

  public void setCurrency(String currency) {
    this.currency = currency;
  }
}
