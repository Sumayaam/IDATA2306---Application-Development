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
   * for the given date range.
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
    ")")
  List<Hotel> findHotelsWithAvailableRoomsByDestinationAndDate(
    @Param("destination") String destination,
    @Param("fromDate") LocalDate fromDate,
    @Param("toDate") LocalDate toDate
  );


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

  boolean existsById(int id);
}
