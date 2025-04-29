package edu.ntnu.group8.stayfinder.controller;

import edu.ntnu.group8.stayfinder.entity.RoomWebsitePricing;
import edu.ntnu.group8.stayfinder.service.RoomWebsitePricingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/room-pricing")
@CrossOrigin(origins = "http://localhost:63342")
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

  @GetMapping("/sorted-hotels")
  public ResponseEntity<List<RoomWebsitePricing>> getSortedHotels(@RequestParam String sort) {
    List<RoomWebsitePricing> sortedHotels;

    switch (sort) {
      case "price_low_to_high":
        sortedHotels = pricingService.getHotelsSortedByPriceAsc();
        break;
      case "price_high_to_low":
        sortedHotels = pricingService.getHotelsSortedByPriceDesc();
        break;
      case "rating":
        sortedHotels = pricingService.getHotelsSortedByRating(); // Optional – implement if you store ratings
        break;
      default:
        return ResponseEntity.badRequest().build();
    }

    return ResponseEntity.ok(sortedHotels);
  }
}
