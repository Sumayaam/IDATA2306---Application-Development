package edu.ntnu.group8.stayfinder.service;

import edu.ntnu.group8.stayfinder.entity.Amenity;
import edu.ntnu.group8.stayfinder.repository.AmenityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AmenityService {

  private final AmenityRepository amenityRepository;

  @Autowired
  public AmenityService(AmenityRepository amenityRepository) {
    this.amenityRepository = amenityRepository;
  }

  /**
   * Find amenities by name.
   *
   * @param amenityName The name of the amenity to search for.
   * @return List of amenities matching the name.
   */
  public List<Amenity> findAmenitiesByName(String amenityName) {
    return amenityRepository.findByAmenityNameContainingIgnoreCase(amenityName);
  }

}
