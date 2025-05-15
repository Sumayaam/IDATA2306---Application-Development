package edu.ntnu.group8.stayfinder.dto;

/**
 * Data Transfer Object (DTO) for adding a hotel to a favorite folder.
 */
public class AveragePriceResponse {
  private Double averagePrice;
  private String currencyCode;

  /**
   * Default constructor.
   *
   * @param averagePrice the average price of the hotel
   * @param currencyCode the currency code of the hotel
   */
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
