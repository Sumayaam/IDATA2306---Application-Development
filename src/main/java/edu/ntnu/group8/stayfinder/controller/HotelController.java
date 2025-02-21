package edu.ntnu.group8.stayfinder.controller;

import edu.ntnu.group8.stayfinder.entity.Hotel;
import edu.ntnu.group8.stayfinder.service.HotelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/hotels")
public class HotelController {

  @Autowired
  private HotelService hotelService;

  // GET all hotels
  @GetMapping
  public ResponseEntity<List<Hotel>> getAllHotels() {
    List<Hotel> hotels = hotelService.getAllHotels();
    return new ResponseEntity<>(hotels, HttpStatus.OK);
  }

  // GET hotels by name
  @GetMapping("/search")
  public ResponseEntity<List<Hotel>> getHotelsByName(@RequestParam String name) {
    List<Hotel> hotels = hotelService.getHotelsByName(name);
    return new ResponseEntity<>(hotels, HttpStatus.OK);
  }
}
