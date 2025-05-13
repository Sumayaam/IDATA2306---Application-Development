package edu.ntnu.group8.stayfinder.repository;

import edu.ntnu.group8.stayfinder.entity.Hotel;
import java.time.LocalDate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository interface for Hotel entity.
 */
@Repository
public interface HotelRepository extends JpaRepository<Hotel, Integer> {

  /**
   * Retrieves a list of hotels based on the provided filters.
   *
   * This query filters hotels based on the following parameters, allowing any or all of them to be null:
   * - Destination: If provided, will search for hotels that match the given destination (name, city, or country).
   * - Date Range: If both fromDate and toDate are provided, it will exclude rooms that are already booked within the specified range.
   * - Price Range: If provided, it will filter hotels with an average room price within the specified range.
   * - Amenities: If provided, only hotels that have all of the specified amenities will be included.
   * - Sorting: Hotels can be sorted by price, stars, or name, with the direction (ascending/descending) specified.
   *
   * If a parameter is not provided (i.e., it's null), the corresponding filter will be ignored.
   *
   * @param destination The destination to search for (hotel name, city, or country). Can be null.
   * @param fromDate The start date for the booking. Can be null.
   * @param toDate The end date for the booking. Can be null.
   * @param minAvgPrice The minimum average price of rooms. Can be null.
   * @param maxAvgPrice The maximum average price of rooms. Can be null.
   * @param requiredAmenities A list of required amenities for the hotel. Can be null.
   * @param requiredAmenitiesCount The number of amenities in the requiredAmenities list. Should match the size of the list. Can be null if requiredAmenities is null.
   * @param sortBy The field by which to sort the results (e.g., 'price', 'stars', 'name'). Can be null.
   * @param sortDirection The direction for sorting (e.g., 'asc', 'desc'). Can be null.
   *
   * @return A list of hotels that match the provided filters, ordered based on the specified sorting.
   */

  @Query(value = """
  SELECT h.hotel_id, h.name, h.city, h.country, h.photo_folder, h.latitude, h.longitude 
  FROM hotels h
  JOIN rooms r ON r.hotel_id = h.hotel_id
  JOIN room_website_pricing rwp ON rwp.room_id = r.room_id
  WHERE h.visible = true

    -- Destination filter
    AND (:destination IS NULL OR LOWER(h.name) LIKE LOWER(CONCAT('%', :destination, '%'))
         OR LOWER(h.city) LIKE LOWER(CONCAT('%', :destination, '%'))
         OR LOWER(h.country) LIKE LOWER(CONCAT('%', :destination, '%')))

    -- Date availability filter (exclude rooms that are booked)
    AND (:fromDate IS NULL OR :toDate IS NULL OR r.room_id NOT IN (
         SELECT br.room_id FROM booked_rooms br
         WHERE :fromDate < br.booked_to AND :toDate > br.booked_from
    ))

  GROUP BY h.hotel_id
  HAVING
    -- Price filtering (average across all room prices in hotel)
    (:minAvgPrice IS NULL OR AVG(rwp.price) >= :minAvgPrice)
    AND (:maxAvgPrice IS NULL OR AVG(rwp.price) <= :maxAvgPrice)

    -- ALL required amenities must be present
  AND (
    :requiredAmenitiesCount = 0 OR
    (
      SELECT COUNT(DISTINCT a.amenity_name)
      FROM hotel_amenities ha2
      JOIN amenities a ON ha2.amenity_id = a.amenity_id
      WHERE ha2.hotel_id = h.hotel_id AND a.amenity_name IN (:requiredAmenities)
    ) = :requiredAmenitiesCount
  )

  ORDER BY
    CASE WHEN :sortBy = 'price' AND :sortDirection = 'asc' THEN AVG(rwp.price) END ASC,
    CASE WHEN :sortBy = 'price' AND :sortDirection = 'desc' THEN AVG(rwp.price) END DESC,
    CASE WHEN :sortBy = 'stars' AND :sortDirection = 'asc' THEN h.stars END ASC,
    CASE WHEN :sortBy = 'stars' AND :sortDirection = 'desc' THEN h.stars END DESC,
    CASE WHEN :sortBy = 'name' AND :sortDirection = 'asc' THEN h.name END ASC,
    CASE WHEN :sortBy = 'name' AND :sortDirection = 'desc' THEN h.name END DESC,
    h.hotel_id ASC  -- default fallback
""", nativeQuery = true)
  List<Object[]> findFilteredHotels(
    @Param("destination") String destination,
    @Param("fromDate") LocalDate fromDate,
    @Param("toDate") LocalDate toDate,
    @Param("minAvgPrice") Double minAvgPrice,
    @Param("maxAvgPrice") Double maxAvgPrice,
    @Param("requiredAmenities") List<String> requiredAmenities,
    @Param("requiredAmenitiesCount") Integer requiredAmenitiesCount,
    @Param("sortBy") String sortBy,
    @Param("sortDirection") String sortDirection
  );



  /**
   * Find hotels by name (case-insensitive, partial match), excluding hidden hotels.
   *
   * @param name Name to search for.
   * @return List of matching hotels.
   */
  List<Hotel> findByNameContainingIgnoreCaseAndVisibleTrue(String name);

  /**
   * Find hotels by city (case-insensitive, partial match), excluding hidden hotels.
   *
   * @param city City to search for.
   * @return List of matching hotels.
   */
  List<Hotel> findByCityContainingIgnoreCaseAndVisibleTrue(String city);

  /**
   * Find hotels by country (case-insensitive, partial match), excluding hidden hotels.
   *
   * @param country Country to search for.
   * @return List of matching hotels.
   */
  List<Hotel> findByCountryContainingIgnoreCaseAndVisibleTrue(String country);

  /**
   * Find hotels by location type (case-insensitive, partial match), excluding hidden hotels.
   *
   * @param locationType Location type to search for.
   * @return List of matching hotels.
   */
  List<Hotel> findByLocationTypeContainingIgnoreCaseAndVisibleTrue(String locationType);

  /**
   * Find hotels by description (case-insensitive, partial match), excluding hidden hotels.
   *
   * @param description Description to search for.
   * @return List of matching hotels.
   */
  List<Hotel> findByDescriptionContainingIgnoreCaseAndVisibleTrue(String description);


  /**
   * Find hotels by star rating, excluding hidden hotels.
   *
   * @param stars Number of stars.
   * @return List of matching hotels.
   */
  List<Hotel> findByStarsAndVisibleTrue(int stars);

  /**
   * Find all hotels, including hidden ones, for admin purposes.
   *
   * @return List of all hotels, including hidden ones.
   */
  @Query("SELECT h FROM Hotel h")
  List<Hotel> findAllHotelsForAdmin();

  /**
   * Find all hotels that are visible (not hidden).
   *
   * @return List of visible hotels.
   */
  List<Hotel> findByVisibleTrue();


  /**
   * Check if a hotel exists by its ID.
   *
   * @param id The ID of the hotel.
   * @return true if the hotel exists, false otherwise.
   */
  boolean existsById(int id);
}
