package edu.ntnu.group8.stayfinder.repository;

import edu.ntnu.group8.stayfinder.entity.Hotel;
import edu.ntnu.group8.stayfinder.entity.ViewedHotel;
import java.util.List;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Repository interface for managing ViewedHotel entities.
 */
@Repository
public interface ViewedHotelRepository extends JpaRepository<ViewedHotel, Integer> {

  /**
   * Retrieves a list of the most viewed hotels, ordered by descending view count.
   *
   * @param pageable the pagination information (e.g., how many results to return)
   * @return a list of the most viewed {@link Hotel} entities
   */
  @Query("""
        SELECT v.hotel 
        FROM ViewedHotel v 
        WHERE v.hotel.visible = true
        GROUP BY v.hotel.id 
        ORDER BY COUNT(v) DESC
      """)
  List<Hotel> findMostViewedHotels(Pageable pageable);

  /**
   * Retrieves a list of hotels recently viewed by a specific user, ordered by most recent.
   *
   * @param userId   the ID of the user
   * @param pageable the pagination information (e.g., how many results to return)
   * @return a list of recently viewed {@link Hotel} entities for the given user
   */
  @Query("""
        SELECT v.hotel
        FROM ViewedHotel v
        WHERE v.user.id = :userId
          AND v.hotel.visible = true
          AND v.viewedAt = (
            SELECT MAX(vh.viewedAt)
            FROM ViewedHotel vh
            WHERE vh.user.id = :userId
              AND vh.hotel.id = v.hotel.id
          )
        ORDER BY v.viewedAt DESC
      """)
  List<Hotel> findRecentHotelsForUser(@Param("userId") int userId, Pageable pageable);


}
