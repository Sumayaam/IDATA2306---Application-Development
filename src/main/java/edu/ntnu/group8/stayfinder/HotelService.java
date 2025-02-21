package edu.ntnu.group8.stayfinder;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class HotelService {
  @Autowired
  private HotelRepository hotelRepository;

  // Method to get all hotels
  public List<Hotel> getAllHotels() {
    return hotelRepository.findAll();
  }

  // Method to find hotels by city
  public List<Hotel> getHotelsByCity(String city) {
    return hotelRepository.findByCity(city);
  }

  // Method to find hotels established after a certain year
  public List<Hotel> getHotelsEstablishedAfter(int year) {
    return hotelRepository.findByEstablishedYearGreaterThan(year);
  }

  // Method to find hotels by name
  public List<Hotel> getHotelsByName(String name) {
    return hotelRepository.findByNameContaining(name);
  }

  //TODO: Add more methods here
}
