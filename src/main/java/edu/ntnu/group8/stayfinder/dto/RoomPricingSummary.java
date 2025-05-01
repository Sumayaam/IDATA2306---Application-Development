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

}
