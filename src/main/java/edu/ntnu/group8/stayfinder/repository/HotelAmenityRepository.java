package edu.ntnu.group8.stayfinder.repository;

import edu.ntnu.group8.stayfinder.entity.HotelAmenity;
import java.util.List;

public interface HotelAmenityRepository {
  List<HotelAmenity> findByHotelId(int hotelId);

  List<HotelAmenity> findByAmenityId(int amenityId);
}
