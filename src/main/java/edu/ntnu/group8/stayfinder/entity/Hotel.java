package edu.ntnu.group8.stayfinder.entity;

import jakarta.persistence.*;

/**
 * Class to represent a hotel.
 */
@Entity
@Table(name = "hotels")

public class Hotel {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "hotel_id")
  private int id;

  @Column(name = "name", nullable = false)
  private String name;

  @Column(name = "established_year")
  private int establishedYear;

  @Column(name = "city", length = 100)
  private String city;

  @Column(name = "country")
  private String country;

  @Column(name = "location_type")
  private String locationType;

  @Column(name = "photo_folder_path")
  private String photoFolderPath;

  @Column(name = "description", columnDefinition = "TEXT")
  private String description;

  /**
   * Default constructor
   */
  public Hotel() {}

  /**
   * Constructs a new Hotel object.
   *
   * @param name Hotel name
   * @param establishedYear Year the hotel was established
   * @param city City where the hotel is located
   * @param country Country where the hotel is located
   * @param locationType Type of location (e.g. city, beach, mountain)
   * @param photoFolderPath edu.ntnu.group8.stayfinder.entity.Folder path to photos of the hotel
   * @param description Description of the hotel
   */
  public Hotel(String name, int establishedYear, String city, String country, String locationType, String photoFolderPath, String description) {
    this.name = name;
    this.establishedYear = establishedYear;
    this.city = city;
    this.country = country;
    this.locationType = locationType;
    this.photoFolderPath = photoFolderPath;
    this.description = description;
  }

  /**
   * Gets the hotel ID.
   *
   * @return hotel ID
   */
  public int getId() { return id; }

    /**
     * Sets the hotel ID.
     *
     * @param id hotel ID
     */
    public void setId(int id) { this.id = id; }

  /**
   * Gets the hotel name.
   *
   * @return hotel name
   */
  public String getName() { return name; }

  /**
   * Sets the hotel name.
   *
   * @param name hotel name
   */
  public void setName(String name) { this.name = name; }

  /**
   * Gets the year the hotel was established.
   *
   * @return year the hotel was established
   */
  public int getEstablishedYear() { return establishedYear; }

  /**
   * Sets the year the hotel was established.
   *
   * @param establishedYear year the hotel was established
   */
  public void setEstablishedYear(int establishedYear) { this.establishedYear = establishedYear; }

  /**
   * Gets the city where the hotel is located.
   *
   * @return city where the hotel is located
   */
  public String getCity() { return city; }

  /**
   * Sets the city where the hotel is located.
   *
   * @param city city where the hotel is located
   */
  public void setCity(String city) { this.city = city; }

  /**
   * Gets the country where the hotel is located.
   *
   * @return country where the hotel is located
   */
  public String getCountry() { return country; }

  /**
   * Sets the country where the hotel is located.
   *
   * @param country country where the hotel is located
   */
  public void setCountry(String country) { this.country = country; }

  /**
   * Gets the type of location.
   *
   * @return type of location.
   */
  public String getLocationType() { return locationType; }

  /**
   * Sets the type of location.
   *
   * @param locationType type of location
   */
  public void setLocationType(String locationType) { this.locationType = locationType; }

  /**
   * Gets the folder path to photos of the hotel.
   *
   * @return folder path to photos of the hotel
   */
  public String getPhotoFolderPath() { return photoFolderPath; }

  /**
   * Sets the folder path to photos of the hotel.
   *
   * @param photoFolderPath folder path to photos of the hotel
   */
  public void setPhotoFolderPath(String photoFolderPath) { this.photoFolderPath = photoFolderPath; }

  /**
   * Gets the description of the hotel.
   *
   * @return description of the hotel
   */
  public String getDescription() { return description; }

  /**
   * Sets the description of the hotel.
   *
   * @param description description of the hotel
   */
  public void setDescription(String description) { this.description = description; }
}
