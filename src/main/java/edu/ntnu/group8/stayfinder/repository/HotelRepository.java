package edu.ntnu.group8.stayfinder.repository;

import edu.ntnu.group8.stayfinder.entity.Hotel;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface HotelRepository extends JpaRepository<Hotel, Integer> {

  // TODO: Add custom queries here

  @Query("SELECT h.id, h.name, AVG(rwp.price) FROM Hotel h " +
    "JOIN Room r ON h.id = r.hotel.id " +  // Join hotel with room using hotel_id
    "JOIN Room_Website_Pricing rwp ON r.id = rwp.room.id " +  // Join room with room_website_price using room_id
    "GROUP BY h.id, h.name")
  List<Object[]> findAveragePricePerHotel();
}
