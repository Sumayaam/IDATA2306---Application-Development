package edu.ntnu.group8.stayfinder.dto;

import java.time.LocalDate;
import java.util.List;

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

  private List<Integer> hotelIds; // optional: if filtering from already reduced set (e.g. from /search)


  public HotelFilterRequest() {}

  public HotelFilterRequest(String destination, LocalDate fromDate, LocalDate toDate,
                             Integer numberOfRooms, Integer guests, List<String> requiredAmenities,
                             Double minAveragePrice, Double maxAveragePrice, String sortBy,
                             String sortDirection, List<Integer> hotelIds) {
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
    this.hotelIds = hotelIds;
  }


  // getters and setters
  public String getDestination() {
    return destination;
  }
  public void setDestination(String destination) {
    this.destination = destination;
  }
  public LocalDate getFromDate() {
    return fromDate;
  }
  public void setFromDate(LocalDate fromDate) {
    this.fromDate = fromDate;
  }
  public LocalDate getToDate() {
    return toDate;
  }
  public void setToDate(LocalDate toDate) {
    this.toDate = toDate;
  }
  public Integer getNumberOfRooms() {
    return numberOfRooms;
  }
  public void setNumberOfRooms(Integer numberOfRooms) {
    this.numberOfRooms = numberOfRooms;
  }
  public Integer getGuests() {
    return guests;
  }
  public void setGuests(Integer guests) {
    this.guests = guests;
  }
  public List<String> getRequiredAmenities() {
    return requiredAmenities;
  }
  public void setRequiredAmenities(List<String> requiredAmenities) {
    this.requiredAmenities = requiredAmenities;
  }
  public Double getMinAveragePrice() {
    return minAveragePrice;
  }
  public void setMinAveragePrice(Double minAveragePrice) {
    this.minAveragePrice = minAveragePrice;
  }
  public Double getMaxAveragePrice() {
    return maxAveragePrice;
  }
  public void setMaxAveragePrice(Double maxAveragePrice) {
    this.maxAveragePrice = maxAveragePrice;
  }

  public String getSortBy() {
    return sortBy;
  }
  public void setSortBy(String sortBy) {
    this.sortBy = sortBy;
  }
  public String getSortDirection() {
    return sortDirection;
  }
  public void setSortDirection(String sortDirection) {
    this.sortDirection = sortDirection;
  }
  public List<Integer> getHotelIds() {
    return hotelIds;
  }
  public void setHotelIds(List<Integer> hotelIds) {
    this.hotelIds = hotelIds;
  }

}
