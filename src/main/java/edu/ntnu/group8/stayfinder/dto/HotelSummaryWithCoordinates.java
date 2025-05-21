package edu.ntnu.group8.stayfinder.dto;

/**
 * Data Transfer Object (DTO) for adding a hotel to a favorite folder.
 */
public class HotelSummaryWithCoordinates extends HotelSummary {
  private double latitude;
  private double longitude;

  /**
   * Default constructor.
   *
   * @param hotel_id hotel ID
   * @param name name of the hotel
   * @param city city where the hotel is located
   * @param country country where the hotel is located
   * @param photoFolder name of the folder where the hotel images are stored
   * @param latitude latitude of the hotel
   * @param longitude longitude of the hotel
   */
  public HotelSummaryWithCoordinates(int hotel_id, String name, String city, String country,
                                     String photoFolder,
                                     double latitude, double longitude) {
    super(hotel_id, name, city, country, photoFolder);
    this.latitude = latitude;
    this.longitude = longitude;
  }

  /**
   * Gets the latitude of the hotel.
   *
   * @return the latitude of the hotel
   */
  public double getLatitude() {
    return latitude;
  }

  /**
   * Sets the latitude of the hotel.
   *
   * @param latitude the latitude of the hotel
   */
  public void setLatitude(double latitude) {
    this.latitude = latitude;
  }

  /**
   * Gets the longitude of the hotel.
   *
   * @return the longitude of the hotel
   */
  public double getLongitude() {
    return longitude;
  }

  /**
   * Sets the longitude of the hotel.
   *
   * @param longitude the longitude of the hotel
   */
  public void setLongitude(double longitude) {
    this.longitude = longitude;
  }
}
