package edu.ntnu.group8.stayfinder.service;

import edu.ntnu.group8.stayfinder.entity.RoomWebsitePricing;
import edu.ntnu.group8.stayfinder.repository.RoomWebsitePricingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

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



}
