package edu.ntnu.group8.stayfinder.service;

import edu.ntnu.group8.stayfinder.entity.Hotel;
import edu.ntnu.group8.stayfinder.repository.HotelRepository;
import java.util.HashSet;
import java.util.Set;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class HotelService {

  private final HotelRepository hotelRepository;
  private static final Logger logger = LoggerFactory.getLogger(HotelService.class);

  @Autowired
  public HotelService(HotelRepository hotelRepository) {
    this.hotelRepository = hotelRepository;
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
    existingHotel.setPhotoFolderPath(updatedHotel.getPhotoFolderPath());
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
    return hotelRepository.findByNameContainingIgnoreCase(name);
  }

  /**
   * Search hotels by city.
   *
   * @param city City name.
   * @return List of matching hotels.
   */
  public List<Hotel> searchHotelsByCity(String city) {
    return hotelRepository.findByCityContainingIgnoreCase(city);
  }

  /**
   * Search hotels by country.
   *
   * @param country Country name.
   * @return List of matching hotels.
   */
  public List<Hotel> searchHotelsByCountry(String country) {
    return hotelRepository.findByCountryContainingIgnoreCase(country);
  }

  /**
   * Search hotels by location type.
   *
   * @param locationType Location type (e.g., Urban, Mountain).
   * @return List of matching hotels.
   */
  public List<Hotel> searchHotelsByLocationType(String locationType) {
    return hotelRepository.findByLocationTypeContainingIgnoreCase(locationType);
  }

  /**
   * Search hotels by description.
   *
   * @param description Description keyword.
   * @return List of matching hotels.
   */
  public List<Hotel> searchHotelsByDescription(String description) {
    return hotelRepository.findByDescriptionContainingIgnoreCase(description);
  }

  /**
   * Search hotels by star rating.
   *
   * @param stars Star rating (1-5).
   * @return List of matching hotels.
   */
  public List<Hotel> searchHotelsByStars(int stars) {
    return hotelRepository.findByStars(stars);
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
      result.addAll(hotelRepository.findByNameContainingIgnoreCase(name));
    }
    return new ArrayList<>(result);
  }


}
