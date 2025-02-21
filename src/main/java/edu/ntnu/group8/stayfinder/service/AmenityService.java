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

  /**
   * Find amenities by description.
   *
   * @param description The description to search for.
   * @return List of amenities matching the description.
   */
  public List<Amenity> findAmenitiesByDescription(String description) {
    return amenityRepository.findByAmenityDescriptionContainingIgnoreCase(description);
  }

  /**
   * Find an amenity by its ID.
   *
   * @param id The ID of the amenity.
   * @return Optional of the amenity.
   */
  public Optional<Amenity> findAmenityById(Integer id) {
    return amenityRepository.findById(id);
  }

  /**
   * Save a new amenity or update an existing one.
   *
   * @param amenity The amenity entity to save or update.
   * @return The saved amenity.
   */
  public Amenity saveAmenity(Amenity amenity) {
    return amenityRepository.save(amenity);
  }

  /**
   * Delete an amenity by ID.
   *
   * @param id The ID of the amenity to delete.
   */
  public void deleteAmenity(Integer id) {
    amenityRepository.deleteById(id);
  }
}
