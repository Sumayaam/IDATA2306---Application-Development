package edu.ntnu.group8.stayfinder.repository;

import edu.ntnu.group8.stayfinder.entity.Currency;
import edu.ntnu.group8.stayfinder.entity.RoomWebsitePricing;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RoomWebsitePricingRepository extends JpaRepository<RoomWebsitePricing, Integer> {

  /**
   * Find RoomWebsitePricing by website.
   *
   * @param websiteId ID of the website to search for.
   * @return List of RoomWebsitePricing for the specified website.
   */
  List<RoomWebsitePricing> findById(int websiteId);

  /**
   * Find RoomWebsitePricing by room.
   *
   * @param roomId ID of the room to search for.
   * @return List of RoomWebsitePricing for the specified room.
   */
  List<RoomWebsitePricing> findByRoomId(int roomId);

  /**
   * Find RoomWebsitePricing by price range.
   *
   * @param minPrice Minimum price to search for.
   * @param maxPrice Maximum price to search for.
   * @return List of RoomWebsitePricing with price within the given range.
   */
  List<RoomWebsitePricing> findByPriceBetween(double minPrice, double maxPrice);

  /**
   * Find RoomWebsitePricing by currency.
   *
   * @param currency Currency to search for.
   * @return List of RoomWebsitePricing for the specified currency.
   */
  List<RoomWebsitePricing> findByCurrency(Currency currency);

  public List<RoomWebsitePricing> findByCurrencyCurrencyCode(String currencyCode);

  @Query("""
    SELECT rp
    FROM RoomWebsitePricing rp
    JOIN rp.room r
    WHERE r.hotel.id = :hotelId AND rp.price = (SELECT MIN(rp2.price) FROM RoomWebsitePricing rp2 JOIN rp2.room r2 WHERE r2.hotel.id = :hotelId)
  """)
  RoomWebsitePricing findRoomWithMinPriceByHotel(@Param("hotelId") int hotelId);

  @Query("""
    SELECT rp
    FROM RoomWebsitePricing rp
    JOIN rp.room r
    WHERE r.hotel.id = :hotelId AND rp.price = (SELECT MAX(rp2.price) FROM RoomWebsitePricing rp2 JOIN rp2.room r2 WHERE r2.hotel.id = :hotelId)
  """)
  RoomWebsitePricing findRoomWithMaxPriceByHotel(@Param("hotelId") int hotelId);
}

