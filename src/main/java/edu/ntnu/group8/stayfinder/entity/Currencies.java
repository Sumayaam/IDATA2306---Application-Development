package edu.ntnu.group8.stayfinder.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

/**
 * Class to represent a currency.
 */
@Entity
public class Currencies {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "currency_id")
  private int id;

  @Column(name = "currency_code")
  private String currencyCode;

  /**
   * Default constructor.
   */
  public Currencies() {
  }

  /**
   * Constructs a new Currency object.
   *
   * @param currencyCode The currency code (e.g., USD, EUR)
   */
  public Currencies(String currencyCode) {
    this.currencyCode = currencyCode;

  }

  /**
   * Gets the currency ID.
   *
   * @return the currency ID
   */
  public int getId() {
    return id;
  }

  /**
   * Sets the currency ID.
   *
   * @param id the currency ID
   */
  public void setId(int id) {
    this.id = id;
  }

  /**
   * Gets the currency code.
   *
   * @return the currency code
   */
  public String getCurrencyCode() {
    return currencyCode;
  }

  /**
   * Sets the currency code.
   *
   * @param currencyCode the currency code
   */
  public void setCurrencyCode(String currencyCode) {
    this.currencyCode = currencyCode;
  }

}

