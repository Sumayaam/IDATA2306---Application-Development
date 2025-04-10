package edu.ntnu.group8.stayfinder.repository;

import edu.ntnu.group8.stayfinder.entity.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository interface for Hotel entity.
 */
@Repository
public interface HotelRepository extends JpaRepository<Hotel, Integer> {

  /**
   * Find hotels by name (case-insensitive, partial match).
   *
   * @param name Name to search for.
   * @return List of matching hotels.
   */
  List<Hotel> findByNameContainingIgnoreCase(String name);

  /**
   * Find hotels by city (case-insensitive, partial match).
   *
   * @param city City to search for.
   * @return List of matching hotels.
   */
  List<Hotel> findByCityContainingIgnoreCase(String city);

  /**
   * Find hotels by country (case-insensitive, partial match).
   *
   * @param country Country to search for.
   * @return List of matching hotels.
   */
  List<Hotel> findByCountryContainingIgnoreCase(String country);

  /**
   * Find hotels by location type (case-insensitive, partial match).
   *
   * @param locationType Location type to search for.
   * @return List of matching hotels.
   */
  List<Hotel> findByLocationTypeContainingIgnoreCase(String locationType);

  /**
   * Find hotels by description (case-insensitive, partial match).
   *
   * @param description Description to search for.
   * @return List of matching hotels.
   */
  List<Hotel> findByDescriptionContainingIgnoreCase(String description);

  /**
   * Find hotels by star rating.
   *
   * @param stars Number of stars.
   * @return List of matching hotels.
   */
  List<Hotel> findByStars(int stars);
}
