package edu.ntnu.group8.stayfinder.service;

import edu.ntnu.group8.stayfinder.entity.Amenity;
import edu.ntnu.group8.stayfinder.entity.BookedRoom;
import edu.ntnu.group8.stayfinder.entity.Hotel;
import edu.ntnu.group8.stayfinder.entity.Room;
import edu.ntnu.group8.stayfinder.entity.RoomType;
import edu.ntnu.group8.stayfinder.repository.HotelRepository;
import edu.ntnu.group8.stayfinder.repository.RoomRepository;
import edu.ntnu.group8.stayfinder.repository.RoomTypeRepository;
import jakarta.transaction.Transactional;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class HotelService { //TODO: Consider using a DTO for hotel data transfer
  private final HotelRepository hotelRepository;
  private final RoomRepository roomRepository;
  private final BookingService bookingService;
  private static final Logger logger = LoggerFactory.getLogger(HotelService.class);

  @Autowired
  public HotelService(HotelRepository hotelRepository, RoomRepository roomRepository,
                      BookingService bookingService) {
    this.hotelRepository = hotelRepository;
    this.roomRepository = roomRepository;
    this.bookingService = bookingService;
  }

  /**
   * Find hotels based on the destination and availability for the specified dates.
   *
   * @param destination The destination to search for (hotel name, city, or country).
   * @param fromDate The start date for the booking.
   * @param toDate The end date for the booking.
   * @return A list of hotels with available rooms during the specified dates.
   */
  public List<Hotel> findAvailableHotelsByDestinationAndDate(String destination, LocalDate fromDate, LocalDate toDate) {
    return hotelRepository.findHotelsWithAvailableRoomsByDestinationAndDate(destination, fromDate, toDate);
  }


  /**
   * Check if a hotel has enough available rooms for the requested number of guests.
   *
   * @param hotelId The ID of the hotel to check.
   * @param fromDate The start date for the booking.
   * @param toDate The end date for the booking.
   * @param numberOfRooms The number of rooms requested.
   * @param guests The number of guests.
   *
   * @return true if the hotel has enough available rooms for the requested number of guests, false otherwise.
   */
  private boolean isHotelAvailableForGuests(int hotelId, LocalDate fromDate, LocalDate toDate, int numberOfRooms, int guests) {
    // Fetch all rooms for the hotel
    List<Room> rooms = roomRepository.findByHotelId(hotelId);

    // Filter rooms based on availability
    List<Room> availableRooms = rooms.stream()
      .filter(room -> bookingService.isRoomAvailable(room.getId(), fromDate, toDate))
      .collect(Collectors.toList());

    // Check if there are enough rooms and if they can accommodate the guests
    boolean enoughRooms = availableRooms.size() >= numberOfRooms;
    boolean sufficientCapacity = availableRooms.stream()
      .allMatch(room -> room.getRoomType().getCapacity() >= (guests + numberOfRooms - 1) / numberOfRooms);

    return enoughRooms && sufficientCapacity;
  }

  /**
   * Find hotels based on the destination, availability for the specified dates,
   * number of rooms, and number of guests.
   *
   * @param destination The destination to search for (hotel name, city, or country).
   * @param fromDate The start date for the booking.
   * @param toDate The end date for the booking.
   * @param numberOfRooms The number of rooms requested.
   * @param guests The number of guests.
   *
   * @return A list of hotels that meet the criteria.
   */
  public List<Hotel> findAvailableHotelsByDestinationAndGuestCriteria(
    String destination,
    LocalDate fromDate,
    LocalDate toDate,
    int numberOfRooms,
    int guests
  ) {
    // Get all hotels that match destination + have at least one available room
    List<Hotel> prelimHotels = this.findAvailableHotelsByDestinationAndDate(destination, fromDate, toDate);

    // Filter by whether they have enough available rooms and sufficient capacity
    return prelimHotels.stream()
      .filter(hotel -> isHotelAvailableForGuests(hotel.getId(), fromDate, toDate, numberOfRooms, guests))
      .collect(Collectors.toList());
  }





  /**
   * Get all hotels.
   *
   * @return List of all hotels.
   */
  public List<Hotel> getAllHotels() {
    return hotelRepository.findAll();
  }

  /**
   * Get all visible hotels.
   *
   * @return List of visible hotels.
   */
  public List<Hotel> getAllVisibleHotels() {
    return hotelRepository.findByVisibleTrue();
  }

  /**
   * Get a hotel by ID.
   *
   * @param id Hotel ID.
   * @return The hotel with the given ID.
   */
  public Hotel getHotelById(int id) {
    return hotelRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Hotel not found"));
  }

  /**
   * Add a new hotel.
   *
   * @param hotel Hotel to add.
   * @return The saved hotel.
   */
  public Hotel addHotel(Hotel hotel) {
    logger.info("Adding hotel: {}", hotel.getName());
    return hotelRepository.save(hotel);
  }

  /**
   * Update an existing hotel.
   *
   * @param id ID of the hotel to update.
   * @param updatedHotel New hotel data.
   * @return The updated hotel.
   */
  public Hotel updateHotel(int id, Hotel updatedHotel) {
    Hotel existingHotel = getHotelById(id);

    existingHotel.setName(updatedHotel.getName());
    existingHotel.setEstablishedYear(updatedHotel.getEstablishedYear());
    existingHotel.setCity(updatedHotel.getCity());
    existingHotel.setCountry(updatedHotel.getCountry());
    existingHotel.setLocationType(updatedHotel.getLocationType());
    existingHotel.setDescription(updatedHotel.getDescription());
    existingHotel.setStars(updatedHotel.getStars());

    return hotelRepository.save(existingHotel);
  }

  /**
   * Delete a hotel by ID.
   *
   * @param id Hotel ID.
   */
  public void deleteHotel(int id) {
    if (!hotelRepository.existsById(id)) {
      throw new RuntimeException("Hotel not found");
    }
    hotelRepository.deleteById(id);
    logger.info("Deleted hotel with ID: {}", id);
  }

  /**
   * Search hotels by name (partial match, case-insensitive).
   *
   * @param name Name keyword.
   * @return List of matching hotels.
   */
  public List<Hotel> searchHotelsByName(String name) {
    return hotelRepository.findByNameContainingIgnoreCaseAndVisibleTrue(name);
  }

  /**
   * Search hotels by city.
   *
   * @param city City name.
   * @return List of matching hotels.
   */
  public List<Hotel> searchHotelsByCity(String city) {
    return hotelRepository.findByCityContainingIgnoreCaseAndVisibleTrue(city);
  }
  public List<Amenity> getAmenitiesForHotel(int hotelId) {
    Hotel hotel = hotelRepository.findById(hotelId)
        .orElseThrow(() -> new IllegalArgumentException("Hotel not found with id: " + hotelId));
    return List.copyOf(hotel.getAmenities());
  }

  /**
   * Search hotels by country.
   *
   * @param country Country name.
   * @return List of matching hotels.
   */
  public List<Hotel> searchHotelsByCountry(String country) {
    return hotelRepository.findByCountryContainingIgnoreCaseAndVisibleTrue(country);
  }

  /**
   * Search hotels by location type.
   *
   * @param locationType Location type (e.g., Urban, Mountain).
   * @return List of matching hotels.
   */
  public List<Hotel> searchHotelsByLocationType(String locationType) {
    return hotelRepository.findByLocationTypeContainingIgnoreCaseAndVisibleTrue(locationType);
  }

  /**
   * Search hotels by description.
   *
   * @param description Description keyword.
   * @return List of matching hotels.
   */
  public List<Hotel> searchHotelsByDescription(String description) {
    return hotelRepository.findByDescriptionContainingIgnoreCaseAndVisibleTrue(description);
  }

  /**
   * Search hotels by star rating.
   *
   * @param stars Star rating (1-5).
   * @return List of matching hotels.
   */
  public List<Hotel> searchHotelsByStars(int stars) {
    return hotelRepository.findByStarsAndVisibleTrue(stars);
  }

    /**
     * Get hotels by a list of names.
     *
     * @param hotelNames List of hotel names.
     * @return List of hotels matching the names.
     */
  public List<Hotel> getHotelsByNames(List<String> hotelNames) {
    Set<Hotel> result = new HashSet<>();
    for (String name : hotelNames) {
      result.addAll(hotelRepository.findByNameContainingIgnoreCaseAndVisibleTrue(name));
    }
    return new ArrayList<>(result);
  }

  /**
   * Update the visibility of a hotel.
   *
   * @param hotelId The ID of the hotel to update.
   * @param visible The new visibility status (true for visible, false for hidden).
   *
   * @return The updated hotel.
   */
  @Transactional
  public Hotel updateHotelVisibility(int hotelId, boolean visible) {
    Hotel hotel = hotelRepository.findById(hotelId)
      .orElseThrow(() -> new RuntimeException("Hotel not found"));
    hotel.setVisibility(visible);
    return hotelRepository.save(hotel);
  }



}
