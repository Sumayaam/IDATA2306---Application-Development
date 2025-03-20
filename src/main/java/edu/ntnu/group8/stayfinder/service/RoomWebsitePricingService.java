package edu.ntnu.group8.stayfinder.service;

import edu.ntnu.group8.stayfinder.entity.RoomWebsitePricing;
import edu.ntnu.group8.stayfinder.repository.RoomWebsitePricingRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RoomWebsitePricingService {

  private final RoomWebsitePricingRepository roomWebsitePricingRepository;

  public RoomWebsitePricingService(RoomWebsitePricingRepository roomWebsitePricingRepository) {
    this.roomWebsitePricingRepository = roomWebsitePricingRepository;
  }

  /**
   * Get all room pricing records.
   *
   * @return List of all RoomWebsitePricing.
   */
  public List<RoomWebsitePricing> getAllRoomPricing() {
    return roomWebsitePricingRepository.findAll();
  }

  /**
   * Get room pricing by ID.
   *
   * @param id ID of the RoomWebsitePricing.
   * @return Optional containing the RoomWebsitePricing if found.
   */
  public Optional<RoomWebsitePricing> getRoomPricingById(int id) {
    return roomWebsitePricingRepository.findById(id);
  }

  /**
   * Get room pricing by website ID.
   *
   * @param websiteId ID of the website.
   * @return List of RoomWebsitePricing for the given website.
   */
  public List<RoomWebsitePricing> getRoomPricingByWebsiteId(int websiteId) {
    return roomWebsitePricingRepository.findByWebsiteId(websiteId);
  }

  /**
   * Get room pricing by room ID.
   *
   * @param roomId ID of the room.
   * @return List of RoomWebsitePricing for the given room.
   */
  public List<RoomWebsitePricing> getRoomPricingByRoomId(int roomId) {
    return roomWebsitePricingRepository.findByRoomId(roomId);
  }

  /**
   * Get room pricing within a specified price range.
   *
   * @param minPrice Minimum price.
   * @param maxPrice Maximum price.
   * @return List of RoomWebsitePricing in the given price range.
   */
  public List<RoomWebsitePricing> getRoomPricingByPriceRange(double minPrice, double maxPrice) {
    return roomWebsitePricingRepository.findByPriceBetween(minPrice, maxPrice);
  }

  /**
   * Get room pricing by currency.
   *
   * @param currency Currency type.
   * @return List of RoomWebsitePricing with the specified currency.
   */
  public List<RoomWebsitePricing> getRoomPricingByCurrency(String currency) {
    return roomWebsitePricingRepository.findByCurrency(currency);
  }

  /**
   * Save a new room pricing record.
   *
   * @param roomWebsitePricing RoomWebsitePricing entity to save.
   * @return The saved RoomWebsitePricing.
   */
  public RoomWebsitePricing saveRoomPricing(RoomWebsitePricing roomWebsitePricing) {
    return roomWebsitePricingRepository.save(roomWebsitePricing);
  }

  /**
   * Delete a room pricing record by ID.
   *
   * @param id ID of the RoomWebsitePricing to delete.
   */
  public void deleteRoomPricing(int id) {
    roomWebsitePricingRepository.deleteById(id);
  }
}
