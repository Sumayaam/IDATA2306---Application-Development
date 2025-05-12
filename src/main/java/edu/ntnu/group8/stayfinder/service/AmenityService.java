package edu.ntnu.group8.stayfinder.service;

import edu.ntnu.group8.stayfinder.controller.AmenityController;
import edu.ntnu.group8.stayfinder.entity.Amenity;
import edu.ntnu.group8.stayfinder.entity.Hotel;
import edu.ntnu.group8.stayfinder.repository.AmenityRepository;
import java.util.ArrayList;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AmenityService {

  private final AmenityRepository amenityRepository;
  private static final Logger logger = LoggerFactory.getLogger(AmenityService.class);


  @Autowired
  public AmenityService(AmenityRepository amenityRepository) {
    this.amenityRepository = amenityRepository;
  }

  /**
   * Get all amenities.
   *
   * @return List of all amenities.
   */
  public List<Amenity> getAllAmenities() {
    return amenityRepository.findAllByOrderByAmenityNameAsc();
  }

  /**
   * Get all amenities whose name contains any of the provided search terms.
   *
   * @param amenityNames The list of search terms.
   * @return List of matching amenities.
   */
  public List<Amenity> getAmenitiesByNames(List<String> amenityNames) {
    List<Amenity> amenities = new ArrayList<>();
    for (String name : amenityNames) {
      amenities.addAll(amenityRepository.findByAmenityNameContainingIgnoreCase(name));
    }
    return amenities.stream().distinct().collect(Collectors.toList());  // Remove duplicates
  }

  /**
   * Get an amenity by ID.
   *
   * @param id The ID of the amenity to get.
   * @return The amenity with the given ID.
   */
  public Amenity getAmenityById(int id) {
    return amenityRepository.findById(id)
      .orElseThrow(() -> new RuntimeException("Amenity not found")); //TODO: Consider custom exception
  }

  /**
   * Add a new amenity.
   *
   * @param amenity The amenity to be added.
   * @return The created amenity.
   */
  public Amenity addAmenity(Amenity amenity) {
    logger.info("Attempting to save amenity: {}", amenity);
    return amenityRepository.save(amenity);
  }

  /**
   * Update an existing amenity.
   *
   * @param id The ID of the amenity to update.
   * @param amenity The updated amenity.
   *
   * @return The updated amenity.
   */
  public Amenity updateAmenity(int id, Amenity amenity) {
    // Find the existing amenity by ID
    Amenity existingAmenity = this.getAmenityById(id);

    // Update the amenity fields
    existingAmenity.setAmenityName(amenity.getAmenityName());
    existingAmenity.setAmenityDescription(amenity.getAmenityDescription());

    // Save the updated amenity to the database
    return amenityRepository.save(existingAmenity);
  }

  /**
   * Delete an amenity.
   *
   * @param id The ID of the amenity to delete.
   */
  public void deleteAmenity(int id) {
    // Check if the amenity exists
    if (!amenityRepository.existsById(id)) {
      throw new RuntimeException("Amenity not found");
    }

    // Delete the amenity
    amenityRepository.deleteById(id);
  }


}
