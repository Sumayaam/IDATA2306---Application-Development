package edu.ntnu.group8.stayfinder.controller;

import edu.ntnu.group8.stayfinder.entity.RoomWebsitePricing;
import edu.ntnu.group8.stayfinder.service.RoomWebsitePricingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/room-pricing")
public class RoomWebsitePricingController {

  private final RoomWebsitePricingService pricingService;

  /**
   * Constructor for the RoomWebsitePricingController
   *
   * @param pricingService the service class for managing RoomWebsitePricing entities
   */
  @Autowired
  public RoomWebsitePricingController(RoomWebsitePricingService pricingService) {
    this.pricingService = pricingService;
  }


}
