package edu.ntnu.group8.stayfinder.service;

import edu.ntnu.group8.stayfinder.entity.Hotel;
import edu.ntnu.group8.stayfinder.entity.User;
import edu.ntnu.group8.stayfinder.entity.ViewedHotel;
import edu.ntnu.group8.stayfinder.repository.HotelRepository;
import edu.ntnu.group8.stayfinder.repository.UserRepository;
import edu.ntnu.group8.stayfinder.repository.ViewedHotelRepository;
import java.time.LocalDateTime;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.*;

@Service
public class ViewedHotelService {
  private static final Logger logger = LoggerFactory.getLogger(ViewedHotelService.class);
  private ViewedHotelRepository viewedHotelRepository;
  private UserRepository userRepository;
  private HotelRepository hotelRepository;

  /**
   * Constructor for the ViewedHotelService.
   */
  public ViewedHotelService(ViewedHotelRepository viewedHotelRepository, UserRepository userRepository,
      HotelRepository hotelRepository) {
    this.viewedHotelRepository = viewedHotelRepository;
    this.userRepository = userRepository;
    this.hotelRepository = hotelRepository;
  }

  /**
   * Tracks a hotel view by a user.
   *
   * @param userId The ID of the user who viewed the hotel. Can be NULL if not logged in.
   * @param hotelId The ID of the hotel that was viewed
   */
  public void trackHotelView(Integer userId, Integer hotelId) {
    if (hotelId == null || hotelId <= 0) {
      throw new IllegalArgumentException("Invalid hotel ID");
    }

    Hotel hotel = hotelRepository.findById(hotelId).orElseThrow(() -> new IllegalArgumentException("Hotel not found"));

    if (userId != null) {
      User user = userRepository.findById(userId).orElseThrow(() -> new IllegalArgumentException("User not found"));
      ViewedHotel view = new ViewedHotel(user, hotel, LocalDateTime.now());
      viewedHotelRepository.save(view);
    } else {
      // Handle anonymous user case (userId is null)
      logger.info("Recording view for anonymous user, hotelId={}", hotelId);
      ViewedHotel view = new ViewedHotel(null, hotel, LocalDateTime.now());
      viewedHotelRepository.save(view);
    }
  }


  /**
   * Retrieves the most viewed hotels.
   *
   * @param limit The maximum number of hotels to retrieve
   *
   * @return A list of the most viewed hotels
   */
  public List<Hotel> getMostViewedHotels(int limit) {
    Pageable pageable = PageRequest.of(0, limit);
    return viewedHotelRepository.findMostViewedHotels(pageable);
  }

  /**
   * Retrieves the most recent hotels viewed by a user.
   *
   * @param userId The ID of the user
   * @param limit The maximum number of hotels to retrieve
   *
   * @return A list of the most recent hotels viewed by the user
   */
  public List<Hotel> getRecentHotelsForUser(int userId, int limit) {
    return viewedHotelRepository.findRecentHotelsForUser(userId, PageRequest.of(0, limit));
  }


}
