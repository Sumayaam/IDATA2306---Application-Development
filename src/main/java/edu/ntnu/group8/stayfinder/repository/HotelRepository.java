package edu.ntnu.group8.stayfinder.repository;

import edu.ntnu.group8.stayfinder.entity.Hotel;
import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;



/**
 * Repository interface for Hotel entity.
 */
@Repository
public interface HotelRepository extends JpaRepository<Hotel, Integer> {

  /**
   * Retrieves a list of hotels based on the provided filters.
   *
   * <p>This query filters hotels based on the following parameters, allowing any or all of
   * them to be null:
   * <ul>
   *   <li><strong>Destination</strong>: If provided, searches for hotels matching the destination
   *   (name, city, or country).</li>
   *   <li><strong>Date Range</strong>: If both {@code fromDate} and {@code toDate} are provided,
   *   excludes hotels with rooms booked within the specified range.</li>
   *   <li><strong>Price Range</strong>: If provided, filters hotels by average room price within
   *   the given range.</li>
   *   <li><strong>Amenities</strong>: If provided, includes only hotels with all specified
   *   amenities.</li>
   *   <li><strong>Sorting</strong>: Hotels can be sorted by price, stars, or name, and direction
   *   (ascending or descending).</li>
   * </ul>
   *
   * <p>If a parameter is null, the corresponding filter will be ignored.
   *
   * @param destination            the destination to search for (hotel name, city, or country);
   *                              can be null
   * @param fromDate               the start date for the booking; can be null
   * @param toDate                 the end date for the booking; can be null
   * @param minAvgPrice            the minimum average price of rooms; can be null
   * @param maxAvgPrice            the maximum average price of rooms; can be null
   * @param requiredAmenities      the list of required amenities; can be null
   * @param requiredAmenitiesCount the number of amenities in {@code requiredAmenities}; can be null
   *                              if {@code requiredAmenities} is null
   * @param sortBy                 the field to sort by (e.g., "price", "stars", "name"); can be
   *                               null
   * @param sortDirection          the sorting direction (e.g., "asc", "desc"); can be null
   * @return a list of hotels matching the filters, ordered by the specified criteria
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
