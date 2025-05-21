package edu.ntnu.group8.stayfinder.dto;

/**
 * Data Transfer Object (DTO) for hotel summary, showing only the most needed information about
 * a hotel.
 *
 * <p>ncludes name, city, country, and the name of the folder where the hotel images are stored.
 */
public class HotelSummary {
  private int hotel_id;
  private String name;
  private String city;
  private String country;
  private String photoFolder;

  /**
   * Default constructor.
   */
  public HotelSummary() {
  }

  /**
   * Constructs a HotelSummary DTO.
   *
   * @param hotel_id    the ID of the hotel
   * @param name        the name of the hotel
   * @param city        the city where the hotel is located
   * @param country     the country where the hotel is located
   * @param photoFolder the name of the folder where the hotel images are stored
   */
  public HotelSummary(int hotel_id, String name, String city, String country, String photoFolder) {
    this.hotel_id = hotel_id;
    this.name = name;
    this.city = city;
    this.country = country;
    this.photoFolder = photoFolder;
  }

  /**
   * Gets the ID of the hotel.
   *
   * @return the hotel ID
   */
  public int getId() {
    return hotel_id;
  }

  /**
   * Sets the ID of the hotel.
   *
   * @param hotel_id the hotel ID
   */
  public void setId(int hotel_id) {
    this.hotel_id = hotel_id;
  }

  /**
   * Gets the name of the hotel.
   *
   * @return the hotel name
   */
  public String getName() {
    return name;
  }

  /**
   * Sets the name of the hotel.
   *
   * @param name the hotel name
   */
  public void setName(String name) {
    this.name = name;
  }

  /**
   * Gets the city where the hotel is located.
   *
   * @return the city
   */
  public String getCity() {
    return city;
  }

  /**
   * Sets the city where the hotel is located.
   *
   * @param city the city
   */
  public void setCity(String city) {
    this.city = city;
  }

  /**
   * Gets the country where the hotel is located.
   *
   * @return the country
   */
  public String getCountry() {
    return country;
  }

  /**
   * Sets the country where the hotel is located.
   *
   * @param country the country
   */
  public void setCountry(String country) {
    this.country = country;
  }

  /**
   * Gets the name of the folder where the hotel images are stored.
   *
   * @return the photo folder
   */
  public String getPhotoFolder() {
    return photoFolder;
  }

  /**
   * Sets the name of the folder where the hotel images are stored.
   *
   * @param photoFolder the photo folder
   */
  public void setPhotoFolder(String photoFolder) {
    this.photoFolder = photoFolder;
  }
}
