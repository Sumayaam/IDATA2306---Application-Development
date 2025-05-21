package edu.ntnu.group8.stayfinder.service;

import edu.ntnu.group8.stayfinder.dto.BookingResponse;
import edu.ntnu.group8.stayfinder.dto.RoomInfo;
import edu.ntnu.group8.stayfinder.entity.BookedRoom;
import edu.ntnu.group8.stayfinder.entity.Room;
import edu.ntnu.group8.stayfinder.entity.User;
import edu.ntnu.group8.stayfinder.repository.BookedRoomRepository;
import edu.ntnu.group8.stayfinder.repository.RoomRepository;
import edu.ntnu.group8.stayfinder.repository.UserRepository;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class BookingService {

  private final BookedRoomRepository bookedRoomRepository;
  private final RoomRepository roomRepository;
  private final UserRepository userRepository;
  private static final Logger logger = LoggerFactory.getLogger(BookingService.class);

  public BookingService(BookedRoomRepository bookedRoomRepository, RoomRepository roomRepository,
                        UserRepository userRepository) {
    this.bookedRoomRepository = bookedRoomRepository;
    this.roomRepository = roomRepository;
    this.userRepository = userRepository;
  }

  /**
   * Create a new booking.
   *
   * @param userId the ID of the user making the booking
   * @param roomIds the list of room IDs to be booked
   * @param fromDate the start date of the booking
   * @param toDate the end date of the booking
   *
   * @return the booking number
   */
  public int createBooking(int userId, List<Integer> roomIds, LocalDate fromDate, LocalDate toDate) {

    // Generate a booking number
    int bookingNumber = generateBookingNumber();

    // Check if rooms are available
    for (int roomId : roomIds) {
      if (!isRoomAvailable(roomId, fromDate, toDate)) {
        throw new IllegalStateException("Room " + roomId + " is not available for the selected dates.");
      }
    }

    // Create bookings for each room
    for (int roomId : roomIds) {
      Room room = roomRepository.findById(roomId)
        .orElseThrow(() -> new IllegalArgumentException("Room not found: " + roomId));
      User user = userRepository.findById(userId)
        .orElseThrow(() -> new IllegalArgumentException("User not found: " + userId));

      BookedRoom bookedRoom = new BookedRoom();
      bookedRoom.setUser(user);
      bookedRoom.setRoom(room);
      bookedRoom.setBookedFrom(fromDate);
      bookedRoom.setBookedTo(toDate);
      bookedRoom.setBookingNumber(bookingNumber);

      bookedRoomRepository.save(bookedRoom);
    }
    return bookingNumber;  // Return the generated booking number
  }

  /**
   * Check if a room is available for the given date range.
   *
   * @param roomId the ID of the room to check
   * @param fromDate the start date of the booking
   * @param toDate the end date of the booking
   *
   * @return true if the room is available, false otherwise
   */
  public boolean isRoomAvailable(int roomId, LocalDate fromDate, LocalDate toDate) {
    List<BookedRoom> bookedRooms = bookedRoomRepository.findByRoomId(roomId);
    for (BookedRoom bookedRoom : bookedRooms) {
      if ((fromDate.isBefore(bookedRoom.getBookedTo()) && toDate.isAfter(bookedRoom.getBookedFrom()))) {
        logger.debug("Room {} is not available from {} to {}", roomId, fromDate, toDate);
        return false;  // Room is not available if there's an overlap
      }
    }
    logger.debug("Room {} is available from {} to {}", roomId, fromDate, toDate);
    return true;  // Room is available if no overlaps
  }

  /**
   * Generates a random booking number that is unique within the booked_rooms table.
   *
   * @return a unique random booking number.
   */
  private synchronized int generateBookingNumber() {
    int bookingNumber;
    SecureRandom random = new SecureRandom();

    // Try generating a unique number until it doesn't already exist in the database
    do {
      bookingNumber = 10000 + random.nextInt(90000);// 5-digit random number
    } while (bookingNumberExists(bookingNumber));

    logger.debug("Generated booking number: {}", bookingNumber);
    return bookingNumber;
  }

  /**
   * Checks if the booking number already exists in the booked_rooms table.
   *
   * @param bookingNumber the booking number to check
   * @return true if the booking number exists, false otherwise
   */
  private boolean bookingNumberExists(int bookingNumber) {
    return bookedRoomRepository.existsByBookingNumber(bookingNumber);
  }

  /**
   * Get all bookings for a specific user.
   *
   * @param userId the ID of the user
   *
   * @return a list of booked rooms for the user
   */
  public List<BookingResponse> getBookingsForUser(int userId) {
    List<BookedRoom> bookedRooms = bookedRoomRepository.findByUserId(userId);

    // Group by booking number
    Map<Integer, List<BookedRoom>> grouped = bookedRooms.stream()
      .collect(Collectors.groupingBy(BookedRoom::getBookingNumber));

    List<BookingResponse> responses = new ArrayList<>();

    for (Map.Entry<Integer, List<BookedRoom>> entry : grouped.entrySet()) {
      int bookingNumber = entry.getKey();
      List<BookedRoom> roomsInBooking = entry.getValue();

      LocalDate bookedFrom = roomsInBooking.get(0).getBookedFrom();
      LocalDate bookedTo = roomsInBooking.get(0).getBookedTo();

      List<RoomInfo> roomInfos = roomsInBooking.stream()
        .map(bookedRoom -> {
          Room room = bookedRoom.getRoom();
          return new RoomInfo(
            room.getId(),
            room.getHotel().getId(),
            room.getRoomNumber()
          );
        })
        .collect(Collectors.toList());

      responses.add(new BookingResponse(bookingNumber, bookedFrom, bookedTo, roomInfos));
    }

    return responses;
  }


}
