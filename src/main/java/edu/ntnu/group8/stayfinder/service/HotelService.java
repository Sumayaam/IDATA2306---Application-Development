package edu.ntnu.group8.stayfinder.service;

import edu.ntnu.group8.stayfinder.dto.HotelFilterRequest;
import edu.ntnu.group8.stayfinder.dto.HotelSummaryWithCoordinates;
import edu.ntnu.group8.stayfinder.entity.Amenity;
import edu.ntnu.group8.stayfinder.entity.Hotel;
import edu.ntnu.group8.stayfinder.repository.HotelRepository;
import edu.ntnu.group8.stayfinder.repository.RoomRepository;
import jakarta.transaction.Transactional;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

/**
 * Service class for managing hotels and hotel-related operations.
 */
@Service
public class HotelService {
  private final HotelRepository hotelRepository;
  private final RoomRepository roomRepository;
  private final BookingService bookingService;
  private final RoomWebsitePricingService roomWebsitePricingService;
  private static final Logger logger = LoggerFactory.getLogger(HotelService.class);

  /**
   * Constructor for HotelService.
   *
   * @param hotelRepository           The repository for hotels.
   * @param roomRepository            The repository for rooms.
   * @param bookingService            The service for booking operations.
   * @param roomWebsitePricingService The service for room pricing operations.
   */
  public HotelService(HotelRepository hotelRepository, RoomRepository roomRepository,
                      BookingService bookingService,
                      RoomWebsitePricingService roomWebsitePricingService) {
    this.hotelRepository = hotelRepository;
    this.roomRepository = roomRepository;
    this.bookingService = bookingService;
    this.roomWebsitePricingService = roomWebsitePricingService;
  }

  /**
   * Filters and retrieves a list of hotels based on the provided filtering criteria, such as destination, date range,
   * guests and room info, price range, required amenities, and sorting preferences.
   * This method integrates hotel availability checks directly
   * into the database query, ensuring that only hotels with available rooms within the requested date range are returned.
   *
   * @param request the {@link HotelFilterRequest} containing all the filtering criteria such as destination, dates,
   *                number of rooms, guests, price range, required amenities, and sorting options.
   * @return a list of {@link Hotel} objects that match the filtering criteria, including available rooms for the
   * requested date range, sorted by the specified sorting options.
   * If no hotels match the criteria, an empty list is returned.
   */
  public List<HotelSummaryWithCoordinates> getFilteredHotels(HotelFilterRequest request) {
    logger.debug("Filtering hotels with request: {}", request);

    // Validate dates if present
    if (request.getFromDate() != null && request.getToDate() != null) {
      validateBookingDates(request.getFromDate(), request.getToDate());
    }

    // Get the size of requiredAmenities, defaulting to 0 if null
    int requiredAmenitiesSize =
      (request.getRequiredAmenities() != null) ? request.getRequiredAmenities().size() : 0;

    // Perform DB-level filtering
    List<Object[]> rawResults = hotelRepository.findFilteredHotels(
      request.getDestination(),
      request.getFromDate(),
      request.getToDate(),
      request.getMinAveragePrice(),
      request.getMaxAveragePrice(),
      request.getRequiredAmenities(),
      requiredAmenitiesSize,
      request.getSortBy(),
      request.getSortDirection()
    );

    // Map the raw results to HotelSummaryWithCoordinates DTOs
    return rawResults.stream()
      .map(row -> new HotelSummaryWithCoordinates(
        ((Number) row[0]).intValue(), // hotel_id
        (String) row[1],              // name
        (String) row[2],              // city
        (String) row[3],              // country
        (String) row[4],              // photo_folder_path
        ((BigDecimal) row[5]).doubleValue(), // latitude (converted from BigDecimal)
        ((BigDecimal) row[6]).doubleValue()  // longitude (converted from BigDecimal)
      ))
      .toList();
  }

  /**
   * Validates that the dates are not in the past and that the end date is after the start date.
   *
   * @param fromDate the start date
   * @param toDate   the end date
   * @throws IllegalArgumentException if the dates are invalid
   */
  private void validateBookingDates(LocalDate fromDate, LocalDate toDate) {
    LocalDate today = LocalDate.now();
    if (fromDate.isBefore(today) || toDate.isBefore(today)) {
      logger.warn("Booking dates are in the past: fromDate={}, toDate={}, today={}", fromDate,
        toDate, today);
      throw new IllegalArgumentException("Booking dates cannot be in the past.");
    }
    if (toDate.isBefore(fromDate)) {
      logger.warn("Invalid date range: fromDate={} is after toDate={}", fromDate, toDate);
      throw new IllegalArgumentException("End date must be after or equal to start date.");
    }
  }

  /**
   * Retrieve all hotels.
   *
   * @return a list of all hotels
   */
  public List<Hotel> getAllHotels() {
    logger.debug("Fetching all hotels.");
    return hotelRepository.findAll();
  }

  /**
   * Retrieve all visible hotels.
   *
   * @return a list of hotels marked as visible
   */
  public List<Hotel> getAllVisibleHotels() {
    logger.debug("Fetching all visible hotels.");
    return hotelRepository.findByVisibleTrue();
  }

  /**
   * Retrieve a hotel by its ID.
   *
   * @param id the hotel ID
   * @return the hotel with the given ID
   * @throws RuntimeException if the hotel is not found
   */
  public Hotel getHotelById(int id) {
    logger.debug("Fetching hotel with ID {}", id);
    return hotelRepository.findById(id)
      .orElseThrow(() -> {
        logger.warn("Hotel with ID {} not found.", id);
        return new RuntimeException("Hotel not found");
      });
  }

  /**
   * Add a new hotel.
   *
   * @param hotel the hotel to add
   * @return the saved hotel
   */
  public Hotel addHotel(Hotel hotel) {
    logger.info("Adding hotel '{}'", hotel.getName());
    return hotelRepository.save(hotel);
  }

  /**
   * Update an existing hotel.
   *
   * @param id           the ID of the hotel to update
   * @param updatedHotel the updated hotel data
   * @return the updated hotel
   */
  public Hotel updateHotel(int id, Hotel updatedHotel) {
    logger.info("Updating hotel with ID {}", id);
    Hotel existingHotel = getHotelById(id);

    existingHotel.setName(updatedHotel.getName());
    existingHotel.setEstablishedYear(updatedHotel.getEstablishedYear());
    existingHotel.setCity(updatedHotel.getCity());
    existingHotel.setCountry(updatedHotel.getCountry());
    existingHotel.setLocationType(updatedHotel.getLocationType());
    existingHotel.setDescription(updatedHotel.getDescription());
    existingHotel.setStars(updatedHotel.getStars());
    existingHotel.setIntroduction(updatedHotel.getIntroduction());

    return hotelRepository.save(existingHotel);
  }


  /**
   * Delete a hotel by its ID.
   *
   * @param id the ID of the hotel to delete
   * @throws RuntimeException if the hotel is not found
   */
  public void deleteHotel(int id) {
    logger.info("Deleting hotel with ID {}", id);
    if (!hotelRepository.existsById(id)) {
      logger.warn("Attempted to delete hotel with ID {}, but it does not exist.", id);
      throw new RuntimeException("Hotel not found");
    }
    hotelRepository.deleteById(id);
  }

  /**
   * Search for hotels by name (partial match, case-insensitive).
   *
   * @param name the name keyword
   * @return a list of matching hotels
   */
  public List<Hotel> searchHotelsByName(String name) {
    logger.debug("Searching hotels by name '{}'", name);
    return hotelRepository.findByNameContainingIgnoreCaseAndVisibleTrue(name);
  }

  /**
   * Search for hotels by city (partial match, case-insensitive).
   *
   * @param city the city name
   * @return a list of matching hotels
   */
  public List<Hotel> searchHotelsByCity(String city) {
    logger.debug("Searching hotels by city '{}'", city);
    return hotelRepository.findByCityContainingIgnoreCaseAndVisibleTrue(city);
  }

  /**
   * Retrieve the amenities for a given hotel.
   *
   * @param hotelId the hotel ID
   * @return a list of amenities associated with the hotel
   * @throws IllegalArgumentException if the hotel is not found
   */
  public List<Amenity> getAmenitiesForHotel(int hotelId) {
    logger.debug("Fetching amenities for hotel ID {}", hotelId);
    logger.debug("Debugging log test");
    logger.info("Info log test");
    logger.error("Error log test");

    Hotel hotel = hotelRepository.findById(hotelId)
      .orElseThrow(() -> {
        logger.warn("Hotel with ID {} not found when fetching amenities.", hotelId);
        return new IllegalArgumentException("Hotel not found with id: " + hotelId);
      });
    return List.copyOf(hotel.getAmenities());
  }

  /**
   * Search for hotels by country (partial match, case-insensitive).
   *
   * @param country the country name
   * @return a list of matching hotels
   */
  public List<Hotel> searchHotelsByCountry(String country) {
    logger.debug("Searching hotels by country '{}'", country);
    return hotelRepository.findByCountryContainingIgnoreCaseAndVisibleTrue(country);
  }

  /**
   * Search for hotels by location type (partial match, case-insensitive).
   *
   * @param locationType the location type (e.g., Urban, Mountain)
   * @return a list of matching hotels
   */
  public List<Hotel> searchHotelsByLocationType(String locationType) {
    logger.debug("Searching hotels by location type '{}'", locationType);
    return hotelRepository.findByLocationTypeContainingIgnoreCaseAndVisibleTrue(locationType);
  }

  /**
   * Search for hotels by description (partial match, case-insensitive).
   *
   * @param description the description keyword
   * @return a list of matching hotels
   */
  public List<Hotel> searchHotelsByDescription(String description) {
    logger.debug("Searching hotels by description '{}'", description);
    return hotelRepository.findByDescriptionContainingIgnoreCaseAndVisibleTrue(description);
  }

  /**
   * Search for hotels by star rating.
   *
   * @param stars the star rating (1-5)
   * @return a list of matching hotels
   */
  public List<Hotel> searchHotelsByStars(int stars) {
    logger.debug("Searching hotels by stars '{}'", stars);
    return hotelRepository.findByStarsAndVisibleTrue(stars);
  }

  /**
   * Retrieve hotels matching a list of names.
   *
   * @param hotelNames the list of hotel names
   * @return a list of matching hotels
   */
  public List<Hotel> getHotelsByNames(List<String> hotelNames) {
    logger.debug("Fetching hotels matching names {}", hotelNames);
    Set<Hotel> result = new HashSet<>();
    for (String name : hotelNames) {
      result.addAll(hotelRepository.findByNameContainingIgnoreCaseAndVisibleTrue(name));
    }
    return new ArrayList<>(result);
  }


  /**
   * Update the visibility status of a hotel.
   *
   * @param hotelId the ID of the hotel to update
   * @param visible {@code true} to make the hotel visible, {@code false} to hide it
   * @return the updated hotel
   * @throws RuntimeException if the hotel is not found
   */
  @Transactional
  public Hotel updateHotelVisibility(int hotelId, boolean visible) {
    logger.info("Updating visibility of hotel ID {} to {}", hotelId, visible);
    Hotel hotel = hotelRepository.findById(hotelId)
      .orElseThrow(() -> {
        logger.warn("Hotel with ID {} not found when updating visibility.", hotelId);
        return new RuntimeException("Hotel not found");
      });
    hotel.setVisibility(visible);
    return hotelRepository.save(hotel);
  }

  public boolean hotelExistsById(int hotelId) {
    return hotelRepository.existsById(hotelId);
  }
}
