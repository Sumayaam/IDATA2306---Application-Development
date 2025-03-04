package edu.ntnu.group8.stayfinder.repository;

import edu.ntnu.group8.stayfinder.entity.RoomAmenity;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoomAmenityRepository extends JpaRepository<RoomAmenity, Integer> {

  List<RoomAmenity>findByRoomId(int roomId);

  List<RoomAmenity> findByAmenityId(int amenityId);
}
