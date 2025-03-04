package edu.ntnu.group8.stayfinder.compositeKey;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.io.Serializable;

@Embeddable

public class HotelAmenityKey implements Serializable {
  @Column(name = "amenity_id")
    private int amenityId;

    @Column(name = "hotel_id")

  private int hotelId;
    public HotelAmenityKey() {
    }
    public HotelAmenityKey(int amenityId, int hotelId) {
        this.amenityId = amenityId;
        this.hotelId = hotelId;
    }

    public int getAmenityId() {
        return amenityId;
    }

    public void setAmenityId(int amenityId) {
        this.amenityId = amenityId;
    }

    public int getHotelId() {
        return hotelId;
    }
    public void setHotelId(int hotelId) {
        this.hotelId = hotelId;
    }
}
