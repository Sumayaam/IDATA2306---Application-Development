package edu.ntnu.group8.stayfinder.controller;

import edu.ntnu.group8.stayfinder.dto.AveragePriceResponse;
import edu.ntnu.group8.stayfinder.dto.RoomPricing;
import edu.ntnu.group8.stayfinder.entity.RoomWebsitePricing;
import edu.ntnu.group8.stayfinder.service.CurrencyConverterService;
import edu.ntnu.group8.stayfinder.service.RoomService;
import edu.ntnu.group8.stayfinder.service.RoomWebsitePricingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

/**
 * Controller for handling all pricing-related operations.
 * This centralizes pricing functionality that was previously split across multiple controllers.
 */
@RestController
@RequestMapping("/api/pricing")
@CrossOrigin(origins = "http://localhost:63342")
 public class RoomWebsitePricingController {

  private final RoomService roomService;
  private final RoomWebsitePricingService pricingService;
  private final CurrencyConverterService currencyService;
  private static final Logger logger = LoggerFactory.getLogger(RoomWebsitePricingController.class);

  /**
   * Constructor for PricingController.
   *
   * @param roomService the service for room operations
   * @param pricingService the service for room pricing operations
   * @param currencyService the service for currency conversion operations
   */
  @Autowired
  public RoomWebsitePricingController(RoomService roomService,
                           RoomWebsitePricingService pricingService,
                           CurrencyConverterService currencyService) {
    this.roomService = roomService;
    this.pricingService = pricingService;
    this.currencyService = currencyService;
  }


  /**
   * Get the room with the minimum price for a specific hotel.
   *
   * @param hotelId the ID of the hotel
   * @return the room with the minimum price
   */
  @Operation(summary = "Get room with the minimum price for a specific hotel")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Room with minimum price found",
      content = @Content(schema = @Schema(implementation = RoomWebsitePricing.class))),
    @ApiResponse(responseCode = "404", description = "Room not found")
  })
  @GetMapping("/hotel/{hotelId}/min")
  public ResponseEntity<RoomPricing> getRoomWithMinPriceByHotel(@PathVariable int hotelId) {
    logger.info("Getting room with minimum price for hotel: {}", hotelId);
    RoomPricing result = roomService.getRoomWithMinPriceByHotel(hotelId);
    if (result == null) {
      logger.warn("No rooms with pricing found for hotel: {}", hotelId);
      return ResponseEntity.notFound().build();
    }
    return ResponseEntity.ok(result);
  }

  /**
   * Get the room with the maximum price for a specific hotel.
   *
   * @param hotelId the ID of the hotel
   * @return the room with the maximum price
   */
  @Operation(summary = "Get room with the maximum price for a specific hotel")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Room with maximum price found",
      content = @Content(schema = @Schema(implementation = RoomWebsitePricing.class))),
    @ApiResponse(responseCode = "404", description = "Room not found")
  })
  @GetMapping("/hotel/{hotelId}/max")
  public ResponseEntity<RoomPricing> getRoomWithMaxPriceByHotel(@PathVariable int hotelId) {
    logger.info("Getting room with maximum price for hotel: {}", hotelId);
    RoomPricing result = roomService.getRoomWithMaxPriceByHotel(hotelId);
    if (result == null) {
      logger.warn("No rooms with pricing found for hotel: {}", hotelId);
      return ResponseEntity.notFound().build();
    }
    return ResponseEntity.ok(result);
  }

  /**
   * Get the average price of all rooms in a specific hotel.
   *
   * @param hotelId the ID of the hotel
   * @return the average price
   */
  @Operation(summary = "Get average price of all rooms in a specific hotel")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Average price found",
      content = @Content(schema = @Schema(implementation = AveragePriceResponse.class))),
    @ApiResponse(responseCode = "404", description = "Hotel not found")
  })
  @GetMapping("/hotel/{hotelId}/avg")
  public ResponseEntity<AveragePriceResponse> getAveragePriceByHotel(@PathVariable int hotelId) {
    logger.info("Getting average price for hotel: {}", hotelId);
    Map<String, Object> result = roomService.getAveragePriceByHotel(hotelId);

    if (result == null || result.isEmpty() || !result.containsKey("averagePrice")) {
      logger.warn("No average price data found for hotel: {}", hotelId);
      return ResponseEntity.notFound().build();
    }

    Double averagePrice = (Double) result.get("averagePrice");
    String currencyCode = (String) result.get("currencyCode");

    AveragePriceResponse response = new AveragePriceResponse(averagePrice, currencyCode);
    return ResponseEntity.ok(response);
  }

  /**
   * Get all room prices for a specific hotel.
   *
   * @param hotelId the ID of the hotel
   * @return a list of room prices
   */
  @Operation(summary = "Get all room prices for a specific hotel")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "List of room prices found",
      content = @Content(schema = @Schema(implementation = RoomPricing.class))),
    @ApiResponse(responseCode = "404", description = "Hotel not found")
  })
  @GetMapping("/hotel/{hotelId}")
  public ResponseEntity<List<RoomPricing>> getAllRoomPricesByHotel(@PathVariable int hotelId) {
    logger.info("Getting all room prices for hotel: {}", hotelId);
    List<RoomPricing> results = roomService.getAllRoomPricesByHotel(hotelId);
    return ResponseEntity.ok(results);
  }

  /**
   * Get room prices for a specific hotel filtered by room type.
   *
   * @param hotelId the ID of the hotel
   * @param roomTypeId the ID of the room type
   * @return a list of room prices filtered by room type
   */
  @Operation(summary = "Get room prices for a specific hotel filtered by room type")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "List of room prices found",
      content = @Content(schema = @Schema(implementation = RoomPricing.class))),
    @ApiResponse(responseCode = "404", description = "Hotel or room type not found")
  })
  @GetMapping("/hotel/{hotelId}/type/{roomTypeId}")
  public ResponseEntity<List<RoomPricing>> getRoomPricesByHotelAndRoomType(
    @PathVariable int hotelId,
    @PathVariable int roomTypeId) {
    logger.info("Getting room prices for hotel: {} and room type: {}", hotelId, roomTypeId);
    List<RoomPricing> results = roomService.getRoomPricesByHotelAndRoomType(hotelId, roomTypeId);
    return ResponseEntity.ok(results);
  }

  /**
   * Get summarized room pricing for a specific hotel.
   *
   * @param hotelId the ID of the hotel
   * @return a list of summarized room prices
   */
  @Operation(summary = "Get summarized room pricing for a specific hotel")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "List of summarized room prices found"),
    @ApiResponse(responseCode = "404", description = "Hotel not found")
  })
  @GetMapping("/hotel/{hotelId}/summary")
  public ResponseEntity<List<RoomPricing>> getPricingSummary(@PathVariable int hotelId) {
    logger.info("Getting pricing summary for hotel: {}", hotelId);
    List<RoomPricing> summaries = roomService.getRoomPricingSummary(hotelId);
    return ResponseEntity.ok(summaries);
  }

  /**
   * Get hotels sorted by different criteria.
   *
   * @param sort the sorting criterion (price_low_to_high, price_high_to_low, or rating)
   * @return a list of room website pricings sorted according to the criterion
   */
  @Operation(summary = "Get hotels sorted by price or rating")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Hotels sorted successfully"),
    @ApiResponse(responseCode = "400", description = "Invalid sorting criterion")
  })
  @GetMapping("/sorted")
  public ResponseEntity<List<RoomWebsitePricing>> getSortedHotels(@RequestParam String sort) {
    logger.info("Getting hotels sorted by: {}", sort);
    List<RoomWebsitePricing> sortedHotels;

    switch (sort) {
      case "price_low_to_high":
        sortedHotels = pricingService.getHotelsSortedByPriceAsc();
        break;
      case "price_high_to_low":
        sortedHotels = pricingService.getHotelsSortedByPriceDesc();
        break;
      case "rating":
        sortedHotels = pricingService.getHotelsSortedByRating();
        break;
      default:
        logger.warn("Invalid sorting criterion: {}", sort);
        return ResponseEntity.badRequest().build();
    }

    return ResponseEntity.ok(sortedHotels);
  }

  /**
   * Get hotel pricing with converted currency.
   *
   * @param hotelId the ID of the hotel
   * @param targetCurrency the currency to convert prices to
   * @return list of room pricing with converted prices
   */
  @Operation(summary = "Get hotel pricing with converted currency")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Pricing with converted currency"),
    @ApiResponse(responseCode = "404", description = "Hotel not found"),
    @ApiResponse(responseCode = "400", description = "Invalid currency or conversion error")
  })
  @GetMapping("/hotel/{hotelId}/currency/{targetCurrency}")
  public ResponseEntity<?> getHotelPricingInCurrency(
    @PathVariable int hotelId,
    @PathVariable String targetCurrency) {

    try {
      logger.info("Getting hotel pricing in currency: {} for hotel: {}", targetCurrency, hotelId);
      // Get all pricing for the hotel
      List<RoomPricing> pricings = roomService.getAllRoomPricesByHotel(hotelId);

      if (pricings.isEmpty()) {
        logger.warn("No pricing found for hotel: {}", hotelId);
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
          .body("No pricing found for hotel with ID: " + hotelId);
      }

      // Convert each price to the target currency
      List<Map<String, Object>> convertedPricings = new java.util.ArrayList<>();

      for (RoomPricing pricing : pricings) {
        String originalCurrency = pricing.getCurrency();
        double originalPrice = pricing.getPrice();

        Optional<Double> converted = currencyService.convert(
          originalPrice, originalCurrency, targetCurrency);

        if (converted.isPresent()) {
          Map<String, Object> item = new HashMap<>();
          item.put("roomId", pricing.getRoomId());
          item.put("roomNumber", pricing.getRoomNumber());
          item.put("website", pricing.getWebsiteName());
          item.put("originalPrice", originalPrice);
          item.put("originalCurrency", originalCurrency);
          item.put("convertedPrice", converted.get());
          item.put("targetCurrency", targetCurrency.toUpperCase());

          convertedPricings.add(item);
        }
      }

      if (convertedPricings.isEmpty()) {
        logger.warn("Could not convert prices to currency: {}", targetCurrency);
        return ResponseEntity.badRequest()
          .body("Could not convert prices to " + targetCurrency);
      }

      return ResponseEntity.ok(convertedPricings);

    } catch (Exception e) {
      logger.error("Error getting hotel pricing in currency {}: {}", targetCurrency, e.getMessage());
      return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
        .body("Error processing request: " + e.getMessage());
    }
  }
  /**
   * Convert an amount from one currency to another.
   *
   * @param amount the amount to convert
   * @param from the source currency code
   * @param to the target currency code
   * @return a map containing the conversion details
   */
  @Operation(summary = "Convert amount between currencies")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Currency converted successfully"),
    @ApiResponse(responseCode = "400", description = "Invalid currency codes or conversion error")
  })
  @GetMapping("/convert")
  public ResponseEntity<?> convertCurrency(
    @RequestParam double amount,
    @RequestParam String from,
    @RequestParam String to
  ) {
    logger.info("Converting {} {} to {}", amount, from, to);
    Optional<Double> result = currencyService.convert(amount, from, to);

    return result
      .<ResponseEntity<?>>map(converted -> ResponseEntity.ok(Map.of(
        "from", from.toUpperCase(),
        "to", to.toUpperCase(),
        "amount", amount,
        "converted", converted
      )))
      .orElseGet(() -> {
        logger.warn("Failed to convert {} {} to {}", amount, from, to);
        return ResponseEntity.badRequest().body("Unsupported currency or conversion error");
      });
  }

  /**
   * Get all supported currency codes.
   *
   * @return a list of all supported currency codes
   */
  @Operation(summary = "Get all supported currency codes")
  @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "List of supported currency codes")
  })
  @GetMapping("/currencies")
  public ResponseEntity<List<String>> getSupportedCurrencies() {
    logger.info("Getting all supported currency codes");
    List<String> currencies = currencyService.getSupportedCurrencyCodes();
    return ResponseEntity.ok(currencies);
  }
}