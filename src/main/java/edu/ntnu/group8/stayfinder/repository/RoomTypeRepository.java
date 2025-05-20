package edu.ntnu.group8.stayfinder.repository;

import edu.ntnu.group8.stayfinder.entity.RoomType;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository interface for managing RoomType entities.
 */
@Repository
public interface RoomTypeRepository extends JpaRepository<RoomType, Integer> {

  /**
   * Find a room type by its name.
   *
   * @param name Room type name to search for
   * @return Optional containing the room type if found
   */
  List<RoomType> findByName(String name);

  /**
   * Check if a room type exists by its name.
   *
   * @param name Room type name to check
   * @return true if the room type exists, false otherwise
   */
  boolean existsByName(String name);
}
