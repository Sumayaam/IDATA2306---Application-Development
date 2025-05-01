package edu.ntnu.group8.stayfinder.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import java.util.Collection;
import java.util.Set;

/**
 * Represents a hotel listed on StayFinder.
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

  @Schema(description = "Introduction of the hotel")
  @Column(name = "introduction", columnDefinition = "TEXT")
  private String introduction;

  @Schema(description = "Rating of the hotel in number of stars", example = "4")
  @Column(name = "stars")
  private int stars;

  @Schema(description = "Folder where the hotel photos are located, based on the hotel name", example = "andante")
  @Column(name = "photo_folder")
  private String photoFolder;

  @Schema(description = "Visibility of the hotel", example = "true")
  @Column(name = "visible", columnDefinition = "BOOLEAN DEFAULT true")
  private boolean visible;

  @Schema(description = "Latitude of the hotel location", example = "59.9139")
  @Column(name = "latitude")
  private Double latitude;

  @Schema(description = "Longitude of the hotel location", example = "10.7522")
  @Column(name = "longitude")
  private Double longitude;


  @ManyToMany
  @JoinTable(
      name = "hotel_amenities",
      joinColumns = @JoinColumn(name = "hotel_id"),
      inverseJoinColumns = @JoinColumn(name = "amenity_id")
  )
  private Set<Amenity> amenities;

  /**
   * Default constructor.
   */
  public Hotel() {
  }

  /**
   * Constructs a new Hotel object. ID is generated automatically.
   *
   * @param name            Hotel name
   * @param establishedYear Year the hotel was established
   * @param city            City where the hotel is located
   * @param country         Country where the hotel is located
   * @param locationType    Type of location (e.g. city, beach, mountain)
   * @param description     Description of the hotel
   * @param stars           Rating of the hotel in number of stars (1-5)
   * @param photoFolder     Folder where the hotel photos are located
   * @param latitude        Latitude of the hotel location
   * @param longitude       Longitude of the hotel location
   */
  public Hotel(String name, int establishedYear, String city, String country,
               String locationType, String description, int stars, String photoFolder,
               double latitude, double longitude) {
    this.name = name;
    this.establishedYear = establishedYear;
    this.city = city;
    this.country = country;
    this.locationType = locationType;
    this.description = description;
    this.introduction = description;
    this.setStars(stars);
    this.photoFolder = photoFolder;
    this.latitude = latitude;
    this.longitude = longitude;
  }

  /**
   * Returns the unique hotel ID.
   *
   * @return hotel ID
   */
  public int getId() {
    return id;
  }

  /**
   * Sets the unique hotel ID.
   *
   * @param id hotel ID
   */
  public void setId(int id) {
    this.id = id;
  }

  /**
   * Returns the name of the hotel.
   *
   * @return hotel name
   */
  public String getName() {
    return name;
  }

  /**
   * Sets the name of the hotel.
   *
   * @param name hotel name
   */
  public void setName(String name) {
    this.name = name;
  }

  /**
   * Returns the year the hotel was established.
   *
   * @return year of establishment
   */
  public int getEstablishedYear() {
    return establishedYear;
  }

  /**
   * Sets the year the hotel was established.
   *
   * @param establishedYear year of establishment
   */
  public void setEstablishedYear(int establishedYear) {
    this.establishedYear = establishedYear;
  }

  /**
   * Returns the city where the hotel is located.
   *
   * @return city name
   */
  public String getCity() {
    return city;
  }

  /**
   * Sets the city where the hotel is located.
   *
   * @param city city name
   */
  public void setCity(String city) {
    this.city = city;
  }

  /**
   * Returns the country where the hotel is located.
   *
   * @return country name
   */
  public String getCountry() {
    return country;
  }

  /**
   * Sets the country where the hotel is located.
   *
   * @param country country name
   */
  public void setCountry(String country) {
    this.country = country;
  }

  /**
   * Returns the type of location (e.g. Urban, Rural).
   *
   * @return location type
   */
  public String getLocationType() {
    return locationType;
  }

  /**
   * Sets the type of location.
   *
   * @param locationType type of location
   */
  public void setLocationType(String locationType) {
    this.locationType = locationType;
  }

  /**
   * Returns the description of the hotel.
   *
   * @return hotel description
   */
  public String getDescription() {
    return description;
  }

  /**
   * Sets the description of the hotel.
   *
   * @param description hotel description
   */
  public void setDescription(String description) {
    this.description = description;
  }


  /**
   * Returns the introduction of the hotel.
   *
   * @return hotel introduction
   */
  public String getIntroduction() {
    return introduction;
  }

  /**
   * Sets the introduction of the hotel.
   *
   * @param introduction hotel introduction
   */
  public void setIntroduction(String introduction) {
    this.introduction = introduction;
  }

  /**
   * Returns the star rating of the hotel (1-5).
   *
   * @return star rating
   */
  public int getStars() {
    return stars;
  }

  /**
   * Sets the star rating of the hotel. Must be between 1 and 5.
   *
   * @param stars rating in stars
   * @throws IllegalArgumentException if stars is not in the range 1 to 5
   */
  public void setStars(int stars) {
    if (stars < 1 || stars > 5) {
      throw new IllegalArgumentException(
          "Stars must be a whole number between 1 and 5 (including)."
      );
    }
    this.stars = stars;
  }

  /**
   * Returns the latitude of the hotel location.
   *
   * @return latitude
   */
  public double getLatitude() {
    return latitude;
  }

  /**
   * Sets the latitude of the hotel location.
   *
   * @param latitude latitude
   */
  public void setLatitude(double latitude) {
    this.latitude = latitude;
  }

  /**
   * Returns the longitude of the hotel location.
   *
   * @return longitude
   */
  public double getLongitude() {
    return longitude;
  }

  /**
   * Sets the longitude of the hotel location.
   *
   * @param longitude longitude
   */
  public void setLongitude(double longitude) {
    this.longitude = longitude;
  }

  /**
   * Returns the collection of amenities offered by the hotel.
   *
   * @return collection of amenities
   */
  public Collection<? extends Amenity> getAmenities() {
    return amenities;
  }

  /**
   * Sets the amenities available at the hotel.
   *
   * @param amenities collection of amenities
   */
  public void setAmenities(Set<Amenity> amenities) {
    this.amenities = amenities;
  }

  /**
   * Returns the folder path where hotel photos are stored.
   *
   * @return photo folder path
   */
  public String getPhotoFolder() {
    return photoFolder;
  }

  /**
   * Sets the folder path where hotel photos are stored.
   *
   * @param photoFolder folder name
   */
  public void setPhotoFolder(String photoFolder) {
    this.photoFolder = photoFolder;
  }

  /**
   * Checks whether the hotel is currently visible.
   *
   * @return {@code true} if visible, otherwise {@code false}
   */
  public boolean isVisible() {
    return visible;
  }

  /**
   * Sets the visibility status of the hotel.
   *
   * @param visibility {@code true} to make hotel visible, {@code false} to hide it
   */
  public void setVisibility(boolean visibility) {
    this.visible = visibility;
  }
}

