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

  /**
   * Get the average price of the hotel.
   *
   * @return the average price of the hotel
   */
  public Double getAveragePrice() {
    return averagePrice;
  }

  /**
   * Set the average price of the hotel.
   *
   * @param averagePrice the average price of the hotel
   */
  public void setAveragePrice(Double averagePrice) {
    this.averagePrice = averagePrice;
  }

  /**
   * Get the currency code of the hotel.
   *
   * @return the currency code of the hotel
   */
  public String getCurrencyCode() {
    return currencyCode;
  }

  /**
   * Set the currency code of the hotel.
   *
   * @param currencyCode the currency code of the hotel
   */
  public void setCurrencyCode(String currencyCode) {
    this.currencyCode = currencyCode;
  }
}
