package edu.ntnu.group8.stayfinder.controller;

import edu.ntnu.group8.stayfinder.entity.RoomWebsitePricing;
import edu.ntnu.group8.stayfinder.service.RoomWebsitePricingService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/room-pricing")
public class RoomWebsitePricingController {

  private final RoomWebsitePricingService pricingService;

  public RoomWebsitePricingController(RoomWebsitePricingService pricingService) {
    this.pricingService = pricingService;
  }

  /**
   * Get all room pricing records.
   */
  @GetMapping
  public ResponseEntity<List<RoomWebsitePricing>> getAllRoomPricing() {
    return new ResponseEntity<>(pricingService.getAllRoomPricing(), HttpStatus.OK);
  }

  /**
   * Get room pricing by ID.
   */
  @GetMapping("/{id}")
  public ResponseEntity<RoomWebsitePricing> getRoomPricingById(@PathVariable int id) {
    Optional<RoomWebsitePricing> pricing = pricingService.getRoomPricingById(id);
    return pricing.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
        .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
  }

  /**
   * Get room pricing by website ID.
   */
  @GetMapping("/website/{websiteId}")
  public ResponseEntity<List<RoomWebsitePricing>> getRoomPricingByWebsiteId(@PathVariable int websiteId) {
    return new ResponseEntity<>(pricingService.getRoomPricingByWebsiteId(websiteId), HttpStatus.OK);
  }

  /**
   * Get room pricing by room ID.
   */
  @GetMapping("/room/{roomId}")
  public ResponseEntity<List<RoomWebsitePricing>> getRoomPricingByRoomId(@PathVariable int roomId) {
    return new ResponseEntity<>(pricingService.getRoomPricingByRoomId(roomId), HttpStatus.OK);
  }

  /**
   * Get room pricing by price range.
   */
  @GetMapping("/price-range")
  public ResponseEntity<List<RoomWebsitePricing>> getRoomPricingByPriceRange(
      @RequestParam double minPrice, @RequestParam double maxPrice) {
    return new ResponseEntity<>(pricingService.getRoomPricingByPriceRange(minPrice, maxPrice), HttpStatus.OK);
  }

  /**
   * Get room pricing by currency.
   */
  @GetMapping("/currency/{currency}")
  public ResponseEntity<List<RoomWebsitePricing>> getRoomPricingByCurrency(@PathVariable String currency) {
    return new ResponseEntity<>(pricingService.getRoomPricingByCurrency(currency), HttpStatus.OK);
  }

  /**
   * Create new room pricing record.
   */
  @PostMapping
  public ResponseEntity<RoomWebsitePricing> createRoomPricing(@RequestBody RoomWebsitePricing roomWebsitePricing) {
    RoomWebsitePricing savedPricing = pricingService.saveRoomPricing(roomWebsitePricing);
    return new ResponseEntity<>(savedPricing, HttpStatus.CREATED);
  }

  /**
   * Delete room pricing by ID.
   */
  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteRoomPricing(@PathVariable int id) {
    pricingService.deleteRoomPricing(id);
    return new ResponseEntity<>(HttpStatus.NO_CONTENT);
  }
}
