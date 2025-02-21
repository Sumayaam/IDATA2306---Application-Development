package edu.ntnu.group8.stayfinder;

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

  @Column(name = "country", length = 255)
  private String country;

  @Column(name = "location_type", length = 255)
  private String locationType;

  @Column(name = "photo_folder_path", length = 255)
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
   * @param photoFolderPath Folder path to photos of the hotel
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

  // Getters & Setters
  public int getId() { return id; }
  public String getName() { return name; }
  public void setName(String name) { this.name = name; }
  public int getEstablishedYear() { return establishedYear; }
  public void setEstablishedYear(int establishedYear) { this.establishedYear = establishedYear; }
  public String getCity() { return city; }
  public void setCity(String city) { this.city = city; }
  public String getCountry() { return country; }
  public void setCountry(String country) { this.country = country; }
  public String getLocationType() { return locationType; }
  public void setLocationType(String locationType) { this.locationType = locationType; }
  public String getPhotoFolderPath() { return photoFolderPath; }
  public void setPhotoFolderPath(String photoFolderPath) { this.photoFolderPath = photoFolderPath; }
  public String getDescription() { return description; }
  public void setDescription(String description) { this.description = description; }
}
