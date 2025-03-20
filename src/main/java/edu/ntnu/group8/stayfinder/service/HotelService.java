package edu.ntnu.group8.stayfinder.service;

import edu.ntnu.group8.stayfinder.entity.Hotel;
import edu.ntnu.group8.stayfinder.repository.HotelRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HotelService {

  private HotelRepository hotelRepository;

  /**
   * Constructor for HotelService.
   *
   * @param hotelRepository The repository for hotels.
   */
  @Autowired
  public HotelService(HotelRepository hotelRepository) {
    this.hotelRepository = hotelRepository;
  }

  /**
   * Get all hotels.
   *
   * @return List of all hotels.
   */
  public List<Hotel> getAllHotels() {
    return hotelRepository.findAll();
  }

  //TODO: Add more methods here
}
