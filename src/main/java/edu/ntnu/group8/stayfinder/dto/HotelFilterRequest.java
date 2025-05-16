package edu.ntnu.group8.stayfinder.dto;

import java.time.LocalDate;
import java.util.List;

/**
 * Data Transfer Object (DTO) for filtering hotel search requests.
 * <p>
 *   This class encapsulates the filters used to request a list of hotels based on user-specified
 * criteria.
 * All parameters in this class are optional and can be set to {@code null}. When a parameter is
 * {@code null},
 * it will be ignored during the filtering process.<p>
 * Filters:
 * - {@code destination}: If provided, hotels will be filtered by name, city, or country. Can be
 * {@code null}.
 * - {@code fromDate} and {@code toDate}: If provided, only hotels with available rooms in the
 * specified date range are included. Both dates must be provided for the filter to be applied.
 * Can be {@code null}.
 * - {@code numberOfRooms} and {@code guests}: If provided, the system will ensure the hotel
 * has enough rooms and capacity for the requested number of rooms and guests. Can be {@code null}.
 * - {@code requiredAmenities}: If provided, only hotels that have all the specified amenities
 * will be included. Can be {@code null}.
 * - {@code minAveragePrice} and {@code maxAveragePrice}: If provided, hotels will be filtered
 * based on their average room price. Can be {@code null}.
 * - {@code sortBy}: Specifies the field by which the result should be sorted
 * (e.g., "price", "stars", "name"). Can be {@code null}.
 * - {@code sortDirection}: Specifies the direction of sorting, either "asc" (ascending) or
 * "desc" (descending). Can be {@code null}.
 * <p>
 * If any parameter is {@code null}, the corresponding filter is not applied to the query.
 */
@SuppressWarnings({"checkstyle:SummaryJavadoc", "checkstyle:JavadocParagraph",
  "checkstyle:LineLength"})
public class HotelFilterRequest {

  private String destination;
  private LocalDate fromDate;
  private LocalDate toDate;
  private Integer numberOfRooms;
  private Integer guests;
  private List<String> requiredAmenities;
  private Double minAveragePrice;
  private Double maxAveragePrice;
  private String sortBy; // "price", "stars", "name"
  private String sortDirection; // "asc" or "desc"

  /**
   * Default constructor
   */
  public HotelFilterRequest() {
  }

  /**
   * Constructor to create a filter request with specific criteria.
   *
   * @param destination       the destination to filter by (e.g., hotel name, city, or country). Can be {@code null}.
   * @param fromDate          the start date for the booking. Can be {@code null}.
   * @param toDate            the end date for the booking. Can be {@code null}.
   * @param numberOfRooms     the number of rooms requested. Can be {@code null}.
   * @param guests            the total number of guests. Can be {@code null}.
   * @param requiredAmenities a list of amenities that must be present in the hotels. Can be {@code null}.
   * @param minAveragePrice   the minimum average room price filter. Can be {@code null}.
   * @param maxAveragePrice   the maximum average room price filter. Can be {@code null}.
   * @param sortBy            the field by which the results should be sorted (e.g., "price", "stars", "name"). Can be {@code null}.
   * @param sortDirection     the direction of sorting, either "asc" for ascending or "desc" for descending. Can be {@code null}.
   */
  @SuppressWarnings("checkstyle:LineLength")
  public HotelFilterRequest(String destination, LocalDate fromDate, LocalDate toDate,
                            Integer numberOfRooms, Integer guests, List<String> requiredAmenities,
                            Double minAveragePrice, Double maxAveragePrice, String sortBy,
                            String sortDirection) {
    this.destination = destination;
    this.fromDate = fromDate;
    this.toDate = toDate;
    this.numberOfRooms = numberOfRooms;
    this.guests = guests;
    this.requiredAmenities = requiredAmenities;
    this.minAveragePrice = minAveragePrice;
    this.maxAveragePrice = maxAveragePrice;
    this.sortBy = sortBy;
    this.sortDirection = sortDirection;
  }

  /**
   * Gets the destination filter.
   *
   * @return the destination filter, or {@code null} if not set.
   */
  public String getDestination() {
    return destination;
  }

  /**
   * Sets the destination filter.
   *
   * @param destination the destination to filter by (e.g., hotel name, city, or country). Can be {@code null}.
   */
  @SuppressWarnings("checkstyle:LineLength")
  public void setDestination(String destination) {
    this.destination = destination;
  }

  /**
   * Gets the start date for the booking filter.
   *
   * @return the start date for the booking, or {@code null} if not set.
   */
  public LocalDate getFromDate() {
    return fromDate;
  }

  /**
   * Sets the start date for the booking filter.
   *
   * @param fromDate the start date for the booking. Can be {@code null}.
   */
  public void setFromDate(LocalDate fromDate) {
    this.fromDate = fromDate;
  }

  /**
   * Gets the end date for the booking filter.
   *
   * @return the end date for the booking, or {@code null} if not set.
   */
  public LocalDate getToDate() {
    return toDate;
  }

  /**
   * Sets the end date for the booking filter.
   *
   * @param toDate the end date for the booking. Can be {@code null}.
   */
  public void setToDate(LocalDate toDate) {
    this.toDate = toDate;
  }

  /**
   * Gets the number of rooms requested.
   *
   * @return the number of rooms requested, or {@code null} if not set.
   */
  public Integer getNumberOfRooms() {
    return numberOfRooms;
  }

  /**
   * Sets the number of rooms requested.
   *
   * @param numberOfRooms the number of rooms requested. Can be {@code null}.
   */
  public void setNumberOfRooms(Integer numberOfRooms) {
    this.numberOfRooms = numberOfRooms;
  }

  /**
   * Gets the total number of guests.
   *
   * @return the total number of guests, or {@code null} if not set.
   */
  public Integer getGuests() {
    return guests;
  }

  /**
   * Sets the total number of guests.
   *
   * @param guests the total number of guests. Can be {@code null}.
   */
  public void setGuests(Integer guests) {
    this.guests = guests;
  }

  /**
   * Gets the list of required amenities.
   *
   * @return the list of required amenities, or {@code null} if not set.
   */
  public List<String> getRequiredAmenities() {
    return requiredAmenities;
  }

  /**
   * Sets the list of required amenities.
   *
   * @param requiredAmenities a list of amenities that must be present in the hotels. Can be {@code null}.
   */
  @SuppressWarnings("checkstyle:LineLength")
  public void setRequiredAmenities(List<String> requiredAmenities) {
    this.requiredAmenities = requiredAmenities;
  }

  /**
   * Gets the minimum average price filter.
   *
   * @return the minimum average price, or {@code null} if not set.
   */
  public Double getMinAveragePrice() {
    return minAveragePrice;
  }

  /**
   * Sets the minimum average price filter.
   *
   * @param minAveragePrice the minimum average price filter. Can be {@code null}.
   */
  public void setMinAveragePrice(Double minAveragePrice) {
    this.minAveragePrice = minAveragePrice;
  }

  /**
   * Gets the maximum average price filter.
   *
   * @return the maximum average price, or {@code null} if not set.
   */
  public Double getMaxAveragePrice() {
    return maxAveragePrice;
  }

  /**
   * Sets the maximum average price filter.
   *
   * @param maxAveragePrice the maximum average price filter. Can be {@code null}.
   */
  public void setMaxAveragePrice(Double maxAveragePrice) {
    this.maxAveragePrice = maxAveragePrice;
  }

  /**
   * Gets the field by which the results should be sorted.
   *
   * @return the field to sort by, or {@code null} if not set.
   */
  public String getSortBy() {
    return sortBy;
  }

  /**
   * Sets the field by which the results should be sorted.
   *
   * @param sortBy the field to sort by (e.g., "price", "stars", "name"). Can be {@code null}.
   */
  public void setSortBy(String sortBy) {
    this.sortBy = sortBy;
  }

  /**
   * Gets the direction of sorting (ascending or descending).
   *
   * @return the sort direction, or {@code null} if not set.
   */
  public String getSortDirection() {
    return sortDirection;
  }

  /**
   * Sets the direction of sorting (ascending or descending).
   *
   * @param sortDirection the sort direction ("asc" or "desc"). Can be {@code null}.
   */
  public void setSortDirection(String sortDirection) {
    this.sortDirection = sortDirection;
  }

  /**
   * Returns a string representation of the filter request.
   *
   * @return a string representation of the filter request
   */
  @SuppressWarnings("checkstyle:OperatorWrap")
  @Override
  public String toString() {
    return "HotelFilterRequest{" +
      "destination='" + destination + '\'' +
      ", fromDate=" + fromDate +
      ", toDate=" + toDate +
      ", numberOfRooms=" + numberOfRooms +
      ", guests=" + guests +
      ", requiredAmenities=" + requiredAmenities +
      ", minAveragePrice=" + minAveragePrice +
      ", maxAveragePrice=" + maxAveragePrice +
      ", sortBy='" + sortBy + '\'' +
      ", sortDirection='" + sortDirection + '\'' +
      '}';
  }
}
