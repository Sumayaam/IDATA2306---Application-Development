package edu.ntnu.group8.stayfinder.service;

import edu.ntnu.group8.stayfinder.entity.RoomWebsitePricing;
import edu.ntnu.group8.stayfinder.repository.RoomWebsitePricingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoomWebsitePricingService {
  private final RoomWebsitePricingRepository roomWebsitePricingRepository;

  /**
   * Constructor for RoomWebsitePricingService.
   *
   * @param roomWebsitePricingRepository The repository for RoomWebsitePricing.
   */
  @Autowired
  public RoomWebsitePricingService(RoomWebsitePricingRepository roomWebsitePricingRepository) {
    this.roomWebsitePricingRepository = roomWebsitePricingRepository;
  }

  /**
   * Returns all room prices sorted by ascending price (lowest first)
   */
  public List<RoomWebsitePricing> getHotelsSortedByPriceAsc() {
    return roomWebsitePricingRepository.findAll(Sort.by(Sort.Direction.ASC, "price"));
  }

  /**
   * Returns all room prices sorted by descending price (highest first)
   */
  public List<RoomWebsitePricing> getHotelsSortedByPriceDesc() {
    return roomWebsitePricingRepository.findAll(Sort.by(Sort.Direction.DESC, "price"));
  }

  /**
   * Placeholder for sorting by hotel rating (implement if ratings are available)
   */
  public List<RoomWebsitePricing> getHotelsSortedByRating() {
    throw new UnsupportedOperationException("Sorting by rating is not implemented yet.");
  }
}
