package edu.ntnu.group8.stayfinder.entity;

import edu.ntnu.group8.stayfinder.CompositeKey.HotelAmenityKey;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;

@Entity
@Table(name = "hotel_amenities")
public class HotelAmenity {
  @EmbeddedId
  @GeneratedValue(strategy = GenerationType.IDENTITY)
    private HotelAmenityKey id;

  @ManyToOne
  @MapsId("hotelId")
  @JoinColumn(name = "hotel_id")
    private Hotel hotel;

    @ManyToOne
    @MapsId("amenityId")
    @JoinColumn(name = "amenity_id")
    private Amenity amenity;

  /**
   * Default constructor
   */
    public HotelAmenity() {
    }


    public HotelAmenity(Hotel hotel, Amenity amenity) {
        this.hotel = hotel;
        this.amenity = amenity;
        this.id = new HotelAmenityKey(hotel.getId(), amenity.getAmenityId());
    }

    public HotelAmenityKey getId() {
        return id;
    }

    public void setId(HotelAmenityKey id) {
        this.id = id;
    }

    public Hotel getHotel() {
        return hotel;
    }

    public void setHotel(Hotel hotel) {
        this.hotel = hotel;
    }

    public Amenity getAmenity() {
        return amenity;
    }

    public void setAmenity(Amenity amenity) {
        this.amenity = amenity;
    }


}
