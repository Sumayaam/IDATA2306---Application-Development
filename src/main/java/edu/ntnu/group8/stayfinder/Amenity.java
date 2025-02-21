package edu.ntnu.group8.stayfinder;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * Class to represent an amenity.
 */
@Entity
@Table(name = "amenities")
public class Amenity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "amenity_id")
  private int amenityId;

  @Column(name = "amenity_name", nullable = false, length = 100)
  private String amenityName;

  @Column(name = "amenity_description", columnDefinition = "TEXT")
  private String amenityDescription; //to be added at about hotel

  /**
   * Default constructor.
   */
  public Amenity() {}

  /**
   * Constructs a new Amenity object.
   *
   * @param amenityName Name of the amenity.
   */
  public Amenity(String amenityName) {
    this.amenityName = amenityName;
  }

  /**
   * Gets the amenity ID.
   *
   * @return Amenity ID.
   */
  public int getAmenityId() {
    return amenityId;
  }

  /**
   * Sets the amenity ID.
   *
   * @param amenityId Amenity ID.
   */
  public void setAmenityId(int amenityId) {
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

  @Override
  public String toString() {
    return "Amenity{" +
        "amenityId=" + amenityId +
        ", amenityName='" + amenityName + '\'' +
        '}';
  }
}
