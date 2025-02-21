package edu.ntnu.group8.stayfinder.repository;

import edu.ntnu.group8.stayfinder.entity.Hotel;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HotelRepository extends JpaRepository<Hotel, Integer> {

  /**
   * Find hotels by city.
   *
   * @param city City to search for
   * @return List of hotels in the given city
   */
  List<Hotel> findByCity(String city);

  /**
   * Find hotel established after a certain year.
   *
   * @param year Year to search for
   * @return List of hotels established after the given year
   */
  List<Hotel> findByEstablishedYearGreaterThan(int year);

  /**
   * Find hotels whose name contains a substring.
   *
   * @param name Substring to search for
   * @return List of hotels whose name contains the given substring
   */
  List<Hotel> findByNameContaining(String name);


  // TODO: Add more query methods here
}
