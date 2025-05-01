package edu.ntnu.group8.stayfinder.dto;

public class AveragePriceResponse {
  private Double averagePrice;
  private String currencyCode;


  public AveragePriceResponse(Double averagePrice, String currencyCode) {
    this.averagePrice = averagePrice;
    this.currencyCode = currencyCode;
  }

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
