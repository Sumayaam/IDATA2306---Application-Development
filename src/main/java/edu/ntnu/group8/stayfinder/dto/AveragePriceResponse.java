package edu.ntnu.group8.stayfinder.dto;

public class AveragePriceResponse {
  private Double averagePrice;
  private String currencyCode;

  // Constructor
  public AveragePriceResponse(Double averagePrice, String currencyCode) {
    this.averagePrice = averagePrice;
    this.currencyCode = currencyCode;
  }

  // Getters and Setters
  public Double getAveragePrice() {
    return averagePrice;
  }

  public void setAveragePrice(Double averagePrice) {
    this.averagePrice = averagePrice;
  }

  public String getCurrencyCode() {
    return currencyCode;
  }

  public void setCurrencyCode(String currencyCode) {
    this.currencyCode = currencyCode;
  }
}
