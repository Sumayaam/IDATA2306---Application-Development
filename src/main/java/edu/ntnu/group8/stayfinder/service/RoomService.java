package edu.ntnu.group8.stayfinder.service;

import edu.ntnu.group8.stayfinder.entity.Hotel;
import edu.ntnu.group8.stayfinder.entity.Room;
import edu.ntnu.group8.stayfinder.entity.RoomType;
import edu.ntnu.group8.stayfinder.repository.RoomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RoomService {

  @Autowired
  private RoomRepository roomRepository;

  /**
   * Get all rooms.
   *
   * @return List of all rooms
   */
  public List<Room> getAllRooms() {
    return roomRepository.findAll();
  }

  /**
   * Get a room by its ID.
   *
   * @param id Room ID
   * @return Optional containing the room if found
   */
  public Optional<Room> getRoomById(int id) {
    return roomRepository.findById(id);
  }

  /**
   * Get all rooms in a specific hotel.
   *
   * @param hotel Hotel object
   * @return List of rooms in the given hotel
   */
  public List<Room> getRoomsByHotel(Hotel hotel) {
    return roomRepository.findByHotel(hotel);
  }

  /**
   * Get rooms by room type.
   *
   * @param roomType RoomType object
   * @return List of rooms with the specified room type
   */
  public List<Room> getRoomsByRoomType(RoomType roomType) {
    return roomRepository.findByRoomType(roomType);
  }

  /**
   * Find a room by its room number and hotel.
   *
   * @param roomNumber Room number to search for
   * @param hotel Hotel where the room belongs
   * @return Optional containing the room if found, otherwise empty
   */
  public Optional<Room> getRoomByRoomNumberAndHotel(int roomNumber, Hotel hotel) {
    return Optional.ofNullable(roomRepository.findByRoomNumberAndHotel(roomNumber, hotel));
  }

  /**
   * Get available rooms.
   *
   * @return List of available rooms
   */
  public List<Room> getAvailableRooms() {
    return roomRepository.findByAvailabilityStatus(true);
  }

  /**
   * Save or update a room.
   *
   * @param room Room object to save
   * @return Saved room object
   */
  public Room saveRoom(Room room) {
    return roomRepository.save(room);
  }

  /**
   * Delete a room by its ID.
   *
   * @param id Room ID to delete
   */
  public void deleteRoom(int id) {
    roomRepository.deleteById(id);
  }

  /**
   * Find available rooms in a specific hotel.
   *
   * @param hotel Hotel object
   * @return List of available rooms in the hotel
   */
  public List<Room> getAvailableRoomsByHotel(Hotel hotel) {
    return roomRepository.findByHotelAndAvailabilityStatus(hotel, true);
  }
}
