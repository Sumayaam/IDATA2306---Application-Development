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
