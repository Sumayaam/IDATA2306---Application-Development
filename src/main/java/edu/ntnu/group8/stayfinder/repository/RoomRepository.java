package edu.ntnu.group8.stayfinder.repository;

import edu.ntnu.group8.stayfinder.entity.Room;
import edu.ntnu.group8.stayfinder.entity.RoomType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RoomRepository extends JpaRepository<Room, Integer> {
  List<Room> findByHotelId(int hotelId);
  List<Room> findByRoomType(RoomType roomType);
  List<Room> findByHotelIdAndRoomType(int hotelId, RoomType roomType);
}