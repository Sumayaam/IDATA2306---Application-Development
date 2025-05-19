package edu.ntnu.group8.stayfinder.service;

import edu.ntnu.group8.stayfinder.dto.RoomPricing;
import edu.ntnu.group8.stayfinder.entity.RoomWebsitePricing;
import edu.ntnu.group8.stayfinder.repository.RoomWebsitePricingRepository;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoomWebsitePricingService {
  private final RoomWebsitePricingRepository roomWebsitePricingRepository;
  private static final Logger logger = LoggerFactory.getLogger(RoomWebsitePricingService.class);

  /**
   * Constructor for RoomWebsitePricingService.
   *
   * @param roomWebsitePricingRepository The repository for RoomWebsitePricing.
   */
  @Autowired
  public RoomWebsitePricingService(RoomWebsitePricingRepository roomWebsitePricingRepository) {
    this.roomWebsitePricingRepository = roomWebsitePricingRepository;
  }
  public RoomPricing getRoomWithMinPriceByHotel(int hotelId) {
    Page<RoomWebsitePricing>
      result = roomWebsitePricingRepository.findRoomsByHotelOrderByPriceAsc(hotelId, PageRequest.of(0, 1));
    if (result.hasContent()) {
      return mapToDto(result.getContent().get(0));
    }
    return null;
  }

  /**
   * Get the room with the maximum price for a given hotel.
   * @param hotelId
   * @return
   */
  public RoomPricing getRoomWithMaxPriceByHotel(int hotelId) {
    Page<RoomWebsitePricing> result = roomWebsitePricingRepository.findRoomsByHotelOrderByPriceDesc(hotelId, PageRequest.of(0, 1));
    if (result.hasContent()) {
      return mapToDto(result.getContent().get(0));
    }
    return null;
  }

  /**
   * Get the average price of rooms for a given hotel.
   * @param hotelId
   * @return
   */

  public Map<String, Object> getAveragePriceByHotel(int hotelId) {
    Double averagePrice = roomWebsitePricingRepository.findAveragePriceByHotel(hotelId);
    List<String> currencyCodes = roomWebsitePricingRepository.findCurrencyCodeByHotelId(hotelId);
    String currencyCode = (currencyCodes != null && !currencyCodes.isEmpty()) ? currencyCodes.get(0) : "N/A";

    Map<String, Object> result = new HashMap<>();
    result.put("averagePrice", averagePrice != null ? averagePrice : 0.0);
    result.put("currencyCode", currencyCode);
    //logger.debug("Average price for hotel {}: {} {}", hotelId, averagePrice, currencyCode);
    return result;
  }

  /**
   * Get all room prices for a specific hotel.
   * @param hotelId
   * @return
   */

  public List<RoomPricing> getAllRoomPricesByHotel(int hotelId) {
    List<RoomWebsitePricing> pricings = roomWebsitePricingRepository.findAllRoomPricesByHotel(hotelId);
    return pricings.stream().map(this::mapToDto).collect(Collectors.toList());
  }

  public List<RoomPricing> getAvailableRoomPricesByHotel(int hotelId, LocalDate checkIn, LocalDate checkOut) {
    List<RoomWebsitePricing> pricings = roomWebsitePricingRepository.findAvailableRoomPricesByHotel(hotelId, checkIn, checkOut);
    return pricings.stream().map(this::mapToDto).collect(Collectors.toList());
  }

  /**
   * Get room prices for a specific hotel filtered by room type.
   * @param hotelId
   * @param roomTypeId
   * @return
   */
  public List<RoomPricing> getRoomPricesByHotelAndRoomType(int hotelId, int roomTypeId) {
    List<RoomWebsitePricing> pricings = roomWebsitePricingRepository.findRoomPricesByHotelAndRoomType(hotelId, roomTypeId);
    return pricings.stream().map(this::mapToDto).collect(Collectors.toList());
  }

  /**
   * Maps a RoomWebsitePricing entity to a RoomPricing DTO.
   * @param rwp
   * @return
   */
  private RoomPricing mapToDto(RoomWebsitePricing rwp) {
    if (rwp == null) return null;

    return new RoomPricing(
      rwp.getRoom().getId(),
      String.valueOf(rwp.getRoom().getRoomNumber()),
      rwp.getRoom().getRoomType().getName(),
      rwp.getWebsite().getId(),
      rwp.getWebsite().getName(),
      rwp.getPrice(),
      rwp.getCurrency().getCurrencyCode(),
      rwp.getRoom().getHotel().getName()
    );
  }
}

