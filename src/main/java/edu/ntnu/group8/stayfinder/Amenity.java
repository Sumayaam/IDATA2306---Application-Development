package edu.ntnu.group8.stayfinder;

public class Amenity {
  private int amenityId;
  private String amenityName;

  // Constructor
  public Amenity(int amenityId, String amenityName) {
    this.amenityId = amenityId;
    this.amenityName = amenityName;
  }

  // Getters
  public int getAmenityId() {
    return amenityId;
  }

  public String getAmenityName() {
    return amenityName;
  }

  // Setters
  public void setAmenityId(int amenityId) {
    this.amenityId = amenityId;
  }

  public void setAmenityName(String amenityName) {
    this.amenityName = amenityName;
  }

  // toString method for easy printing
  @Override
  public String toString() {
    return "Amenity{" +
        "amenityId=" + amenityId +
        ", amenityName='" + amenityName + '\'' +
        '}';
  }
}
