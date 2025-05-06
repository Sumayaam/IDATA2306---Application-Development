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
   * Search for hotels by destination (Hotel name, city, or country) and availability
   * for the given date range, excluding hidden hotels.
   *
   * @param destination The destination to search for.
   * @param fromDate The start date for the booking.
   * @param toDate The end date for the booking.
   *
   * @return List of hotels with available rooms in the specified date range.
   */
  @Query("SELECT DISTINCT h FROM Hotel h JOIN Room r ON r.hotel.id = h.id " +
    "WHERE (LOWER(h.name) LIKE LOWER(CONCAT('%', :destination, '%')) " +
    "   OR LOWER(h.city) LIKE LOWER(CONCAT('%', :destination, '%')) " +
    "   OR LOWER(h.country) LIKE LOWER(CONCAT('%', :destination, '%'))) " +
    "AND r.id NOT IN (" +
    "SELECT br.room.id FROM BookedRoom br " +
    "WHERE :fromDate < br.bookedTo AND :toDate > br.bookedFrom" +
    ") AND h.visible = true")
  List<Hotel> findHotelsWithAvailableRoomsByDestinationAndDate(
    @Param("destination") String destination,
    @Param("fromDate") LocalDate fromDate,
    @Param("toDate") LocalDate toDate
  );

  @Query(value = """
    SELECT h.*
    FROM hotel h
    JOIN room r ON r.hotel_id = h.id
    JOIN room_website_pricing rwp ON rwp.room_id = r.id
    LEFT JOIN hotel_amenities ha ON ha.hotel_id = h.id
    LEFT JOIN amenity a ON ha.amenity_id = a.id
    WHERE h.visible = true
    /* destination search */
    AND (:destination IS NULL OR LOWER(h.name) LIKE LOWER(CONCAT('%', :destination, '%'))
         OR LOWER(h.city) LIKE LOWER(CONCAT('%', :destination, '%'))
         OR LOWER(h.country) LIKE LOWER(CONCAT('%', :destination, '%')))
    /* booked rooms exclusion */
    AND (:fromDate IS NULL OR :toDate IS NULL OR r.id NOT IN (
         SELECT br.room_id FROM booked_room br
         WHERE :fromDate < br.booked_to AND :toDate > br.booked_from
    ))
    /* price filter */
    GROUP BY h.id
    HAVING (:minAvgPrice IS NULL OR AVG(rwp.price) >= :minAvgPrice)
       AND (:maxAvgPrice IS NULL OR AVG(rwp.price) <= :maxAvgPrice)
    /* amenities filter */
    AND (:requiredAmenities IS NULL OR EXISTS (
        SELECT 1
        FROM hotel_amenities ha2
        JOIN amenity a2 ON ha2.amenity_id = a2.id
        WHERE ha2.hotel_id = h.id
        AND a2.name IN (:requiredAmenities)
    ))
    ORDER BY
      CASE WHEN :sortBy = 'price' AND :sortDirection = 'asc' THEN AVG(rwp.price) END ASC,
      CASE WHEN :sortBy = 'price' AND :sortDirection = 'desc' THEN AVG(rwp.price) END DESC,
      CASE WHEN :sortBy = 'stars' AND :sortDirection = 'asc' THEN h.stars END ASC,
      CASE WHEN :sortBy = 'stars' AND :sortDirection = 'desc' THEN h.stars END DESC,
      CASE WHEN :sortBy = 'name' AND :sortDirection = 'asc' THEN h.name END ASC,
      CASE WHEN :sortBy = 'name' AND :sortDirection = 'desc' THEN h.name END DESC
""", nativeQuery = true)
  List<Hotel> findFilteredHotels(
    @Param("destination") String destination,
    @Param("fromDate") LocalDate fromDate,
    @Param("toDate") LocalDate toDate,
    @Param("minAvgPrice") Double minAvgPrice,
    @Param("maxAvgPrice") Double maxAvgPrice,
    @Param("requiredAmenities") List<String> requiredAmenities,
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
