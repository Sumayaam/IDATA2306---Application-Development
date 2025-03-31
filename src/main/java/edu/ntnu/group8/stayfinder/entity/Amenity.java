package edu.ntnu.group8.stayfinder.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.util.Set;

/**
 * Class to represent an amenity.
 */
@Entity
@Schema(description = "Represents an amenity that a hotel can have")
@Table(name = "amenities")
public class Amenity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Schema(description = "Unique ID")
  @Column(name = "amenity_id")
  private int amenityId;

  @Schema(description = "Name of the amenity", example = "Free Wi-Fi")
  @Column(name = "amenity_name", nullable = false, length = 100)
  private String amenityName;

  @Schema(description = "Description of the amenity")
  @Column(name = "amenity_description", columnDefinition = "TEXT")
  private String amenityDescription;

  @ManyToMany(mappedBy = "amenities")
  private Set<Hotel> hotels;

  /**
   * Default constructor.
   */
  public Amenity() {}

  /**
   * Constructs a new Amenity object.
   *
   * @param amenityName Name of the amenity.
   * @param amenityDescription Description of the amenity.
   */
  public Amenity(String amenityName, String amenityDescription) {
    this.amenityName = amenityName;
    this.amenityDescription = amenityDescription;
  }

  /**
   * Gets the amenity ID.
   *
   * @return Amenity ID.
   */
  public int getId() {
    return amenityId;
  }

  /**
   * Sets the amenity ID.
   *
   * @param amenityId Amenity ID.
   */
  public void setId(int amenityId) {
    this.amenityId = amenityId;
  }

  /**
   * Gets the amenity name.
   *
   * @return Amenity name.
   */
  public String getAmenityName() {
    return amenityName;
  }

  /**
   * Sets the amenity name.
   *
   * @param amenityName Amenity name.
   */
  public void setAmenityName(String amenityName) {
    this.amenityName = amenityName;
  }

    /**
     * Gets the amenity description.
     *
     * @return Amenity description.
     */
    public String getAmenityDescription() {
        return amenityDescription;
    }

    /**
     * Sets the amenity description.
     *
     * @param amenityDescription Amenity description.
     */
    public void setAmenityDescription(String amenityDescription) {
        this.amenityDescription = amenityDescription;
    }
}
