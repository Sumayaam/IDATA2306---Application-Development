package edu.ntnu.group8.stayfinder.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import java.util.Collection;
import java.util.Set;

/**
 * Class to represent a hotel.
 */
@Entity
@Schema(description = "Represents a hotel listed on StayFinder")
@Table(name = "hotels")

public class Hotel {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Schema(description = "Unique ID")
  @Column(name = "hotel_id")
  private int id;

  @Schema(description = "Name of the hotel", example = "Grand Hotel")
  @Column(name = "name", nullable = false)
  private String name;

  @Schema(description = "Year the hotel was established", example = "1890")
  @Column(name = "established_year")
  private int establishedYear;

  @Schema(description = "City where the hotel is located", example = "Oslo")
  @Column(name = "city", length = 100)
  private String city;

  @Schema(description = "Country where the hotel is located", example = "Norway")
  @Column(name = "country")
  private String country;

  @Schema(description = "Type of location", example = "Urban")
  @Column(name = "location_type")
  private String locationType;

  @Schema(description = "Description of the hotel")
  @Column(name = "description", columnDefinition = "TEXT")
  private String description;

  @Schema(description = "Rating of the hotel in number of stars", example = "4")
  @Column(name = "stars")
  private int stars;

  @Schema(description = "Folder where the hotel photos are located, based on the hotel name", example = "andante")
  @Column(name = "photo_folder")
  private String photoFolder;

  @Schema(description = "Visibility of the hotel", example = "true")
  @Column(name = "visible", columnDefinition = "BOOLEAN DEFAULT true")
  private boolean visible;

  @ManyToMany
  @JoinTable(
      name = "hotel_amenities",
      joinColumns = @JoinColumn(name = "hotel_id"),
      inverseJoinColumns = @JoinColumn(name = "amenity_id")
  )
  private Set<Amenity> amenities;

  /**
   * Default constructor
   */
  public Hotel() {}

  /**
   * Constructs a new Hotel object. ID is generated automatically.
   *
   * @param name Hotel name
   * @param establishedYear Year the hotel was established
   * @param city City where the hotel is located
   * @param country Country where the hotel is located
   * @param locationType Type of location (e.g. city, beach, mountain)
   * @param description Description of the hotel
   * @param stars Rating of the hotel in number of stars (1-5)
   * @param photoFolder Folder where the hotel photos are located
   */
  public Hotel(String name, int establishedYear, String city, String country,
               String locationType, String description, int stars, String photoFolder) {
    this.name = name;
    this.establishedYear = establishedYear;
    this.city = city;
    this.country = country;
    this.locationType = locationType;
    this.description = description;
    this.setStars(stars);
    this.photoFolder = photoFolder;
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

  /**
   * Gets the rating of the hotel in number of stars.
   *
   * @return rating of the hotel in number of stars.
   */
  public int getStars() { return stars; }

  /**
   * Sets the rating of the hotel in number of stars.
   *
   * @param stars rating of the hotel in number of stars.
   *             Must be a whole number between 1 and 5 (including).
   */
  public void setStars(int stars) {
    if (stars < 1 || stars > 5) {
      throw new IllegalArgumentException(
          "Stars must be a whole number between 1 and 5 (including).");
    }
    this.stars = stars;
  }

  /**
   * Gets the amenities of the hotel.
   *
   * @return a collection of amenities
   */
  public Collection<? extends Amenity> getAmenities() {
    return amenities;
  }

  /**
   * Sets the amenities of the hotel.
   * @param amenities a set of amenities
   */
    public void setAmenities(Set<Amenity> amenities) {
        this.amenities = amenities;
    }

  /**
   * Gets the folder where the hotel photos are located.
   *
   * @return folder where the hotel photos are located
   */
  public String getPhotoFolder() { return photoFolder; }

  /**
   * Sets the folder where the hotel photos are located.
   *
   * @param photoFolder folder where the hotel photos are located
   */
  public void setPhotoFolder(String photoFolder) { this.photoFolder = photoFolder; }

  /**
   * Gets the visibility of the hotel.
   *
   * @return true if the hotel is visible, false if it is hidden
   */
  public boolean isVisible() { return visible; }

  /**
   * Sets the visibility of the hotel.
   *
   * @param visibility true if the hotel is visible, false if it is hidden
   */
  public void setVisibility(boolean visibility) { this.visible = visibility; }


}
