package edu.ntnu.group8.stayfinder.service;

import edu.ntnu.group8.stayfinder.dto.HotelFilterRequest;
import edu.ntnu.group8.stayfinder.entity.Amenity;
import edu.ntnu.group8.stayfinder.entity.Hotel;
import edu.ntnu.group8.stayfinder.entity.Room;
import edu.ntnu.group8.stayfinder.repository.HotelRepository;
import edu.ntnu.group8.stayfinder.repository.RoomRepository;
import jakarta.annotation.Nullable;
import jakarta.transaction.Transactional;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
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

  @Autowired
  public HotelService(HotelRepository hotelRepository, RoomRepository roomRepository,
                      BookingService bookingService, RoomWebsitePricingService roomWebsitePricingService) {
    this.hotelRepository = hotelRepository;
    this.roomRepository = roomRepository;
    this.bookingService = bookingService;
    this.roomWebsitePricingService = roomWebsitePricingService;
  }

  /**
   * Find hotels based on destination and availability for the specified dates.
   *
   * @param destination the destination to search for (hotel name, city, or country)
   * @param fromDate the start date for the booking
   * @param toDate the end date for the booking
   * @return a list of hotels with available rooms during the specified dates
   */
  public List<Hotel> findAvailableHotelsByDestinationAndDate(String destination, LocalDate fromDate, LocalDate toDate) {
    logger.debug("Searching for hotels at '{}' from {} to {}", destination, fromDate, toDate);

    validateBookingDates(fromDate, toDate);

    return hotelRepository.findHotelsWithAvailableRoomsByDestinationAndDate(destination, fromDate, toDate);
  }

  /**
   * Check if a hotel has enough available rooms for the requested number of guests.
   *
   * @param hotelId the ID of the hotel to check
   * @param fromDate the start date for the booking
   * @param toDate the end date for the booking
   * @param numberOfRooms the number of rooms requested
   * @param guests the total number of guests
   * @return {@code true} if the hotel has enough available rooms with sufficient capacity, {@code false} otherwise
   */
  private boolean isHotelAvailableForGuests(int hotelId, LocalDate fromDate, LocalDate toDate, int numberOfRooms, int guests) {
    logger.debug("Checking availability for Hotel ID {} for {} guests requiring {} rooms from {} to {}",
      hotelId, guests, numberOfRooms, fromDate, toDate);

    List<Room> rooms = roomRepository.findByHotelId(hotelId);
    List<Room> availableRooms = rooms.stream()
      .filter(room -> bookingService.isRoomAvailable(room.getId(), fromDate, toDate))
      .collect(Collectors.toList());

    boolean enoughRooms = availableRooms.size() >= numberOfRooms;
    boolean sufficientCapacity = availableRooms.stream()
      .allMatch(room -> room.getRoomType().getCapacity() >= (guests + numberOfRooms - 1) / numberOfRooms);

    if (!enoughRooms) {
      logger.debug("Hotel ID {} does not have enough available rooms.", hotelId);
    }
    if (!sufficientCapacity) {
      logger.debug("Hotel ID {} does not have sufficient capacity per room.", hotelId);
    }

    return enoughRooms && sufficientCapacity;
  }

  /**
   * Find hotels based on destination, availability, number of rooms, and number of guests.
   *
   * @param destination the destination to search for
   * @param fromDate the start date for the booking
   * @param toDate the end date for the booking
   * @param numberOfRooms the number of rooms requested
   * @param guests the number of guests
   * @return a list of hotels that meet the search criteria
   */
  public List<Hotel> findAvailableHotelsByDestinationAndGuestCriteria(
    String destination, LocalDate fromDate, LocalDate toDate, int numberOfRooms, int guests) {
    logger.debug("Finding hotels for '{}' from {} to {} with {} rooms for {} guests",
      destination, fromDate, toDate, numberOfRooms, guests);

    validateBookingDates(fromDate, toDate);

    List<Hotel> prelimHotels = findAvailableHotelsByDestinationAndDate(destination, fromDate, toDate);
    List<Hotel> matchingHotels = prelimHotels.stream()
      .filter(hotel -> isHotelAvailableForGuests(hotel.getId(), fromDate, toDate, numberOfRooms, guests))
      .collect(Collectors.toList());

    logger.debug("Found {} matching hotels.", matchingHotels.size());
    return matchingHotels;
  }

  public List<Hotel> getFilteredHotels(HotelFilterRequest request) {
    // convert request fields to query parameters
    return hotelRepository.findFilteredHotels(
      request.getDestination(),
      request.getFromDate(),
      request.getToDate(),
      request.getMinAveragePrice(),
      request.getMaxAveragePrice(),
      request.getRequiredAmenities(),
      request.getSortBy(),
      request.getSortDirection()
    );
  }



  /**
   * Validates that the dates are not in the past and that the end date is after the start date.
   *
   * @param fromDate the start date
   * @param toDate the end date
   * @throws IllegalArgumentException if the dates are invalid
   */
  private void validateBookingDates(LocalDate fromDate, LocalDate toDate) {
    LocalDate today = LocalDate.now();
    if (fromDate.isBefore(today) || toDate.isBefore(today)) {
      logger.warn("Booking dates are in the past: fromDate={}, toDate={}, today={}", fromDate, toDate, today);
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
   * @param id the ID of the hotel to update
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
}
