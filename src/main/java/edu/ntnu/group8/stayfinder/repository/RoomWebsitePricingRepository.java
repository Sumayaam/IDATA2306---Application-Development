package edu.ntnu.group8.stayfinder.repository;

import edu.ntnu.group8.stayfinder.entity.Currencies;
import edu.ntnu.group8.stayfinder.entity.RoomWebsitePricing;
import java.time.LocalDate;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RoomWebsitePricingRepository extends JpaRepository<RoomWebsitePricing, Integer> {

  // Find room with minimum price for a specific hotel
  @Query("SELECT rwp FROM RoomWebsitePricing rwp JOIN rwp.room r WHERE r.hotel.id = :hotelId ORDER BY rwp.price ASC")
  Page<RoomWebsitePricing> findRoomsByHotelOrderByPriceAsc(@Param("hotelId") int hotelId, Pageable pageable);

  // Find room with maximum price for a specific hotel
  @Query("SELECT rwp FROM RoomWebsitePricing rwp JOIN rwp.room r WHERE r.hotel.id = :hotelId ORDER BY rwp.price DESC")
  Page<RoomWebsitePricing> findRoomsByHotelOrderByPriceDesc(@Param("hotelId") int hotelId, Pageable pageable);

  // Calculate average price for all rooms in a specific hotel
  @Query("SELECT AVG(rwp.price) FROM RoomWebsitePricing rwp JOIN rwp.room r WHERE r.hotel.id = :hotelId")
  Double findAveragePriceByHotel(@Param("hotelId") int hotelId);

  @Query("SELECT DISTINCT c.currencyCode " +
    "FROM RoomWebsitePricing rwp " +
    "JOIN rwp.room r " +
    "JOIN rwp.currency c " +
    "WHERE r.hotel.id = :hotelId")
  List<String> findCurrencyCodeByHotelId(@Param("hotelId") int hotelId);
  // Find all room prices for a specific hotel
  @Query("SELECT rwp FROM RoomWebsitePricing rwp JOIN rwp.room r WHERE r.hotel.id = :hotelId")
  List<RoomWebsitePricing> findAllRoomPricesByHotel(@Param("hotelId") int hotelId);

  @Query("""
    SELECT rwp FROM RoomWebsitePricing rwp
    JOIN rwp.room r
    WHERE r.hotel.id = :hotelId
    AND r.id NOT IN (
        SELECT br.room.id FROM BookedRoom br
        WHERE br.room.hotel.id = :hotelId
        AND NOT (br.bookedTo <= :checkIn OR br.bookedFrom >= :checkOut)
    )
""")
  List<RoomWebsitePricing> findAvailableRoomPricesByHotel(@Param("hotelId") int hotelId,
                                                          @Param("checkIn") LocalDate checkIn,
                                                          @Param("checkOut") LocalDate checkOut);



  // Find room prices for a specific hotel filtered by room type
  @Query("SELECT rwp FROM RoomWebsitePricing rwp JOIN rwp.room r WHERE r.hotel.id = :hotelId AND r.roomType.id = :roomTypeId")
  List<RoomWebsitePricing> findRoomPricesByHotelAndRoomType(@Param("hotelId") int hotelId, @Param("roomTypeId") int roomTypeId);
}

