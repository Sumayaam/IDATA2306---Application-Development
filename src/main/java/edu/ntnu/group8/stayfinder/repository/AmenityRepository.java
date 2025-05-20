package edu.ntnu.group8.stayfinder.repository;

import edu.ntnu.group8.stayfinder.entity.Amenity;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository interface for managing amenities in the database.
 */
@Repository
public interface AmenityRepository extends JpaRepository<Amenity, Integer> {

  /**
   * Find all amenities ordered by name in ascending order.
   *
   * @return List of all amenities ordered by name.
   */
  List<Amenity> findAllByOrderByAmenityNameAsc();

  /**
   * Find amenities by name (case-insensitive).
   *
   * @param amenityName Name of the amenity to search for.
   * @return List of matching amenities.
   */
  List<Amenity> findByAmenityNameContainingIgnoreCase(String amenityName);

  /**
   * Find amenities by description (case-insensitive).
   *
   * @param description Description to search for.
   * @return List of matching amenities.
   */
  List<Amenity> findByAmenityDescriptionContainingIgnoreCase(String description);

  /**
   * Save an amenity (insert or update).
   *
   * @param amenity The amenity to save.
   * @return The saved amenity.
   */
  Amenity save(Amenity amenity);

}
