package edu.ntnu.group8.stayfinder.service;

import edu.ntnu.group8.stayfinder.entity.BookedRoom;
import edu.ntnu.group8.stayfinder.entity.Room;
import edu.ntnu.group8.stayfinder.entity.User;
import edu.ntnu.group8.stayfinder.repository.BookedRoomRepository;
import edu.ntnu.group8.stayfinder.repository.RoomRepository;
import edu.ntnu.group8.stayfinder.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class BookingService {

  private final BookedRoomRepository bookedRoomRepository;
  private final RoomRepository roomRepository;
  private final UserRepository userRepository;

  @Autowired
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
  private boolean isRoomAvailable(int roomId, LocalDate fromDate, LocalDate toDate) {
    List<BookedRoom> bookedRooms = bookedRoomRepository.findByRoomId(roomId);
    for (BookedRoom bookedRoom : bookedRooms) {
      if ((fromDate.isBefore(bookedRoom.getBookedTo()) && toDate.isAfter(bookedRoom.getBookedFrom()))) {
        return false;  // Room is not available if there's an overlap
      }
    }
    return true;  // Room is available if no overlaps
  }

  /**
   * Generates a random booking number.
   *
   * @return a random booking number.
   */
  private int generateBookingNumber() { //TODO: Improve to avoid duplicates
    return (int) (Math.random() * 100000);  // Random number generation
  }

  /**
   * Get all bookings for a specific user.
   *
   * @param userId the ID of the user
   *
   * @return a list of booked rooms for the user
   */
  public List<BookedRoom> getBookingsForUser(int userId) {
    return bookedRoomRepository.findByUserId(userId);
  }
}
